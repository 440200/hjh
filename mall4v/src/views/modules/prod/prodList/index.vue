<template>
  <div class="mod-prod">
    <!-- 搜索区域 -->
    <div style="padding:16px;background:#fff;margin-bottom:10px;">
      <el-input
        v-model="queryParams.prodName"
        placeholder="产品名字"
        style="width:200px;margin-right:8px;"
        size="small"
      />

      <el-select
        v-model="queryParams.status"
        placeholder="状态"
        style="width:120px;margin-right:8px;"
        size="small"
        clearable
      >
        <el-option
          label="未上架"
          value="0"
        />
        <el-option
          label="上架"
          value="1"
        />
      </el-select>

      <el-button
        type="primary"
        size="small"
        icon="el-icon-search"
        @click="getDataList()"
      >
        搜索
      </el-button>
      <el-button
        size="small"
        @click="resetQuery()"
      >
        重置
      </el-button>
    </div>

    <!-- 按钮 -->
    <div style="padding:0 16px 10px;background:#fff;">
      <el-button
        v-if="isAuth('shop:pickAddr:save')"
        type="primary"
        icon="el-icon-plus"
        @click.stop="onAddOrUpdate()"
      >
        新增
      </el-button>
      <el-button
        v-if="isAuth('shop:pickAddr:delete')"
        type="danger"
        :disabled="dataListSelections.length <= 0"
        @click="onDelete()"
      >
        批量删除
      </el-button>
    </div>

    <!-- 表格 -->
    <el-table
      v-loading="dataListLoading"
      :data="dataList"
      border
      stripe
      @selection-change="selectionChange"
    >
      <el-table-column
        type="selection"
        width="55"
        align="center"
      />

      <el-table-column
        label="产品名字"
        prop="prodName"
        align="center"
      />

      <el-table-column
        label="商品原价"
        prop="oriPrice"
        align="center"
      />

      <el-table-column
        label="商品现价"
        prop="price"
        align="center"
      />

      <el-table-column
        label="商品库存"
        prop="totalStocks"
        align="center"
      />

      <!-- ✅ 图片：用 pic 字段！！！ -->
      <el-table-column
        label="产品图片"
        align="center"
        width="150"
      >
        <template #default="scope">
          <img
            :src="scope.row.pic"
            alt="商品图片"
            width="100"
            height="100"
          >
        </template>
      </el-table-column>

      <el-table-column
        label="状态"
        align="center"
        width="150"
      >
        <template #default="scope">
          <el-tag v-if="scope.row.status === 1">
            上架
          </el-tag>
          <el-tag v-else>
            未上架
          </el-tag>
        </template>
      </el-table-column>

      <el-table-column
        label="操作"
        align="center"
        width="200"
      >
        <template #default="scope">
          <el-button
            v-if="isAuth('prod:prod:update')"
            type="primary"
            icon="el-icon-edit"
            size="small"
            @click="onAddOrUpdate(scope.row.prodId)"
          >
            修改
          </el-button>
          <el-button
            v-if="isAuth('prod:prod:delete')"
            type="danger"
            icon="el-icon-delete"
            size="small"
            @click="onDelete(scope.row.prodId)"
          >
            删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-pagination
      style="margin-top:15px;text-align:right;padding-right:10px;"
      :current-page="page.currentPage"
      :page-size="page.pageSize"
      :total="page.total"
      layout="total, sizes, prev, pager, next, jumper"
      @size-change="handleSizeChange"
      @current-change="handleCurrentChange"
    />
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { isAuth } from '@/utils'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useRouter } from 'vue-router'

const router = useRouter()

const queryParams = reactive({
  prodName: '',
  status: ''
})

const dataList = ref([])
const dataListLoading = ref(false)
const dataListSelections = ref([])

const page = reactive({
  total: 0,
  currentPage: 1,
  pageSize: 10
})

// 获取列表
const getDataList = () => {
  dataListLoading.value = true
  http({
    url: http.adornUrl('/prod/prod/page'),
    method: 'get',
    params: http.adornParams({
      current: page.currentPage,
      size: page.pageSize,
      prodName: queryParams.prodName,
      status: queryParams.status
    })
  }).then(({ data }) => {
    dataList.value = data.records
    page.total = data.total
    dataListLoading.value = false
  })
}

const handleSizeChange = (val) => {
  page.pageSize = val
  getDataList()
}

const handleCurrentChange = (val) => {
  page.currentPage = val
  getDataList()
}

const resetQuery = () => {
  queryParams.prodName = ''
  queryParams.status = ''
  getDataList()
}

const onAddOrUpdate = (id) => {
  router.push({ path: '/prodInfo', query: { prodId: id } })
}

const onDelete = (id) => {
  const prodIds = getSelectedProdIds()
  if (id) prodIds.push(id)
  ElMessageBox.confirm(`确定进行[${id ? '删除' : '批量删除'}]操作?`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    http({
      url: http.adornUrl('/prod/prod'),
      method: 'delete',
      data: http.adornData(prodIds, false)
    }).then(() => {
      ElMessage.success('操作成功')
      getDataList()
      dataListSelections.value = []
    })
  })
}

const selectionChange = (val) => {
  dataListSelections.value = val
}

const getSelectedProdIds = () => {
  return dataListSelections.value?.map(item => item.prodId) || []
}

getDataList()
</script>
