<template>
  <!-- 商品选择弹窗：Element Plus Dialog 组件
    v-model：控制弹窗显示隐藏
    title：弹窗标题
    :modal：是否显示遮罩层
    :close-on-click-modal：点击遮罩层是否关闭弹窗
  -->
  <el-dialog
    v-model="visible"
    title="选择商品"
    :modal="false"
    :close-on-click-modal="false"
  >
    <!-- 商品列表表格
      ref：表格实例，用于操作选中项
      v-loading：加载状态
      :data：表格数据
      @selection-change：多选事件
    -->
    <el-table
      ref="prodTableRef"
      v-loading="dataListLoading"
      :data="dataList"
      border
      style="width: 100%;"
      @selection-change="selectChangeHandle"
    >
      <!-- 单选：单选按钮列（根据 isSingle 控制显示） -->
      <el-table-column
        v-if="isSingle"
        width="50"
        header-align="center"
        align="center"
      >
        <template #default="scope">
          <div>
            <el-radio
              v-model="singleSelectProdId"
              :label="scope.row.prodId"
              @change="getSelectProdRow(scope.row)"
            >
              &nbsp;
            </el-radio>
          </div>
        </template>
      </el-table-column>

      <!-- 多选：复选框列 -->
      <el-table-column
        v-if="!isSingle"
        type="selection"
        header-align="center"
        align="center"
        width="50"
      />

      <!-- 商品名称列 -->
      <el-table-column
        prop="prodName"
        header-align="center"
        align="center"
        label="产品名称"
      />

      <!-- 商品图片列 -->
      <el-table-column
        align="center"
        width="140"
        label="产品图片"
      >
        <template #default="scope">
          <img
            alt=""
            :src="scope.row.pic"
            width="100"
            height="100"
          >
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页组件 -->
    <el-pagination
      :current-page="pageIndex"
      :page-sizes="[10, 20, 50, 100]"
      :page-size="pageSize"
      :total="totalPage"
      layout="total, sizes, prev, pager, next, jumper"
      @size-change="sizeChangeHandle"
      @current-change="currentChangeHandle"
    />

    <!-- 弹窗底部按钮：取消 + 确定 -->
    <template #footer>
      <span>
        <el-button @click="visible = false">取消</el-button>
        <el-button
          type="primary"
          @click="submitProds()"
        >确定</el-button>
      </span>
    </template>
  </el-dialog>
</template>

<script setup>
import { ElMessage } from 'element-plus'

// 定义父组件可以监听的事件：向外传递选中的商品列表
const emit = defineEmits(['refreshSelectProds'])

// 接收父组件传参：isSingle=true 表示单选，false 表示多选
const props = defineProps({
  isSingle: {
    default: false,
    type: Boolean
  }
})

// 控制弹窗显示/隐藏
const visible = ref(false)

// 查询表单（可扩展商品名称搜索）
const dataForm = reactive({
  product: ''
})

// 单选时选中的商品ID
const singleSelectProdId = ref(0)

// 接收父组件传入的已选中商品（用于回显）
const selectProds = ref([])

// 商品列表数据
const dataList = ref([])

// 分页相关
const pageIndex = ref(1) // 当前页码
const pageSize = ref(10) // 每页条数
const totalPage = ref(0) // 总条数

// 表格加载状态
const dataListLoading = ref(false)

// 最终选中的商品列表
const dataListSelections = ref([])

// 页面挂载时获取商品列表
onMounted(() => {
  getDataList()
})

/**
 * 初始化方法：父组件调用，打开弹窗并回显已选商品
 * @param selectProdParam 已选中的商品
 */
const init = (selectProdParam) => {
  selectProds.value = selectProdParam
  visible.value = true // 打开弹窗
  dataListLoading.value = true // 开启加载
  dataListSelections.value = [] // 清空选中

  // 回显已选中商品
  if (selectProds.value) {
    selectProds.value?.forEach(row => {
      dataListSelections.value.push(row)
    })
  }
  getDataList() // 获取商品列表
}

// 暴露方法给父组件调用
defineExpose({ init })

// 表格实例引用
const prodTableRef = ref(null)

/**
 * 获取商品列表（接口请求）
 */
const getDataList = () => {
  dataListLoading.value = true
  http({
    url: http.adornUrl('/prod/prod/page'),
    method: 'get',
    params: http.adornParams(
      Object.assign(
        { current: pageIndex.value, size: pageSize.value }, // 分页参数
        { prodName: dataForm.prodName } // 搜索条件
      )
    )
  }).then(({ data }) => {
    dataList.value = data.records // 商品列表
    totalPage.value = data.total // 总条数
    dataListLoading.value = false

    // 数据回显：自动勾选之前选中的商品
    nextTick(() => {
      selectProds.value?.forEach(row => {
        const index = dataList.value?.findIndex(item => item.prodId === row.prodId)
        if (index > -1) {
          prodTableRef.value?.toggleRowSelection(dataList.value[index])
        }
      })
    })
  })
}

/**
 * 每页条数改变
 */
const sizeChangeHandle = (val) => {
  pageSize.value = val
  pageIndex.value = 1
  getDataList()
}

/**
 * 当前页码改变
 */
const currentChangeHandle = (val) => {
  pageIndex.value = val
  getDataList()
}

/**
 * 单选商品：选中时直接赋值选中行
 */
const getSelectProdRow = (row) => {
  dataListSelections.value = [row]
}

/**
 * 表格多选事件：记录用户选中/取消的商品
 */
const selectChangeHandle = (selection) => {
  dataList.value?.forEach(tableItem => {
    // 判断当前行是否被选中
    const isSelected = selection.some(selected => selected.prodId === tableItem.prodId)
    const isExist = dataListSelections.value.some(item => item.prodId === tableItem.prodId)

    if (isSelected && !isExist) {
      dataListSelections.value.push(tableItem)
    } else if (!isSelected && isExist) {
      dataListSelections.value = dataListSelections.value.filter(item => item.prodId !== tableItem.prodId)
    }
  })
}

/**
 * 点击确定按钮：提交选中的商品给父组件
 */
const submitProds = () => {
  // 未选择提示
  if (!dataListSelections.value.length) {
    ElMessage.error('请选择商品')
    return
  }

  // 去重，组装需要的字段
  const prods = []
  dataListSelections.value.forEach(item => {
    const exist = prods.some(p => p.prodId === item.prodId)
    if (!exist) {
      prods.push({
        prodId: item.prodId,
        prodName: item.prodName,
        pic: item.pic
      })
    }
  })

  // 向父组件抛送选中结果
  emit('refreshSelectProds', prods)

  // 重置状态
  dataListSelections.value = []
  visible.value = false // 关闭弹窗
}
</script>
