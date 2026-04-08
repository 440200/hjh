<template>
  <!-- 登录页面最外层根容器：全屏覆盖整个页面 -->
  <div class="login">
    <!-- 登录卡片容器：包含logo、表单、版权信息，水平居中显示 -->
    <div class="login-box">
      <!-- 顶部区域：存放系统logo -->
      <div class="top">
        <!-- 系统logo图片 -->
        <div class="logo">
          <img
            src="~@/assets/img/login-logo.png"
            alt=""
          >
        </div>
      </div>

      <!-- 中间区域：登录表单核心部分 -->
      <div class="mid">
        <!-- Element Plus 表单组件
          ref：获取表单实例，用于手动校验
          model：绑定表单数据对象
          rules：绑定表单校验规则
          status-icon：输入框显示校验状态图标
          @keyup.enter：回车触发登录提交
        -->
        <el-form
          ref="dataFormRef"
          :model="dataForm"
          :rules="dataRule"
          status-icon
          @keyup.enter="dataFormSubmit()"
        >
          <!-- 账号输入框表单项：prop绑定校验规则 -->
          <el-form-item prop="userName">
            <el-input
              v-model="dataForm.userName"
              class="info"
              placeholder="帐号"
            />
          </el-form-item>

          <!-- 密码输入框表单项 -->
          <el-form-item prop="password">
            <el-input
              v-model="dataForm.password"
              class="info"
              type="password"
              placeholder="密码"
            />
          </el-form-item>

          <!-- 登录按钮 -->
          <el-form-item>
            <div class="item-btn">
              <input
                type="button"
                value="登录"
                @click="dataFormSubmit()"
              >
            </div>
          </el-form-item>
        </el-form>
      </div>

      <!-- 底部版权信息 -->
      <div class="bottom">
        Copyright © 2025 版权
      </div>
    </div>

    <!-- 滑块验证码组件：默认隐藏，登录时弹出
      ref：获取组件实例，控制显示隐藏
      captcha-type：验证类型为滑块拼图
      img-size：验证码图片尺寸
      @success：滑块验证成功后，执行真正的登录请求
    -->
    <Verify
      ref="verifyRef"
      :captcha-type="'blockPuzzle'"
      :img-size="{width:'400px',height:'200px'}"
      @success="login"
    />
  </div>
</template>

<script setup>
// 密码加密工具函数
import { encrypt } from '@/utils/crypto'
// 生成唯一UUID工具函数
import { getUUID } from '@/utils'
// 自定义滑块验证码组件
import Verify from '@/components/verifition/Verify.vue'
// cookie操作库：存储token
import cookie from 'vue-cookies'

// 表单绑定的数据对象：账号、密码、验证码唯一标识、验证码值
const dataForm = ref({
  userName: '',
  password: '',
  uuid: '',
  captcha: ''
})

// 表单校验规则：账号、密码、验证码 非空校验
const dataRule = {
  userName: [
    { required: true, message: '帐号不能为空', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '密码不能为空', trigger: 'blur' }
  ],
  captcha: [
    { required: true, message: '验证码不能为空', trigger: 'blur' }
  ]
}

// 页面销毁前：移除全局回车监听，防止内存泄漏
onBeforeUnmount(() => {
  document.removeEventListener('keyup', handerKeyup)
})

// 页面挂载完成：初始化验证码UUID + 监听全局回车事件
onMounted(() => {
  getCaptcha()
  document.addEventListener('keyup', handerKeyup)
})

// 全局键盘监听事件：按回车触发登录提交
const handerKeyup = (e) => {
  const keycode = document.all ? event.keyCode : e.which
  if (keycode === 13) {
    // 修复：Vue3 setup 无this，直接调用方法
    dataFormSubmit()
  }
}

// 滑块验证码组件实例引用
const verifyRef = ref(null)
// 表单实例引用
const dataFormRef = ref(null)
// 防重复提交标记
let isSubmit = false

/**
 * 提交表单：第一步：表单校验
 * 校验通过 → 弹出滑块验证码
 */
const dataFormSubmit = () => {
  dataFormRef.value?.validate((valid) => {
    if (valid) {
      // 校验通过，显示滑块验证码
      verifyRef.value?.show()
    }
  })
}

// 路由实例：登录成功跳转到首页
const router = useRouter()

/**
 * 第二步：滑块验证成功后，执行真正的登录接口请求
 * @param {Object} verifyResult 验证码校验成功返回结果
 */
const login = (verifyResult) => {
  // 防止重复提交
  if (isSubmit) {
    return
  }
  isSubmit = true

  // 发送登录请求
  http({
    url: http.adornUrl('/adminLogin'),
    method: 'post',
    data: http.adornData({
      userName: dataForm.value.userName, // 账号
      passWord: encrypt(dataForm.value.password), // 密码加密传输
      captchaVerification: verifyResult.captchaVerification // 验证码校验结果
    })
  }).then(({ data }) => {
    // 登录成功：存储token到cookie
    cookie.set('Authorization', data.accessToken)
    // 跳转到首页
    router.replace({ name: 'home' })
  }).catch(() => {
    // 请求失败：重置防重复提交状态
    isSubmit = false
  })
}

/**
 * 初始化验证码：生成唯一UUID，用于标识当前验证码会话
 */
const getCaptcha = () => {
  dataForm.value.uuid = getUUID()
}
</script>

<style lang="scss" scoped>
// 登录页面最外层样式：全屏背景图+固定定位
.login {
  width: 100%;
  height: 100%;
  background: url('../../../assets/img/login-bg.png') no-repeat;
  background-size: cover;
  position: fixed;

  // 登录卡片：水平居中
  .login-box {
    position: absolute;
    left: 50%;
    transform: translateX(-50%);
    height: 100%;
    padding-top: 10%;

    // 顶部logo区域样式
    .top {
      margin-bottom: 30px;
      text-align: center;
      .logo {
        font-size: 0;
        max-width: 50%;
        margin: 0 auto;
      }
      &:deep(.company) {
        font-size: 16px;
        margin-top: 10px;
      }
    }

    // 表单区域样式
    .mid {
      font-size: 14px;
      .item-btn {
        width: 410px;
        margin-top: 20px;
        input {
          border: 0;
          width: 100%;
          height: 40px;
          background: #1f87e8;
          color: #fff;
          border-radius: 3px;
        }
      }
    }

    // 底部版权样式
    .bottom {
      position: absolute;
      bottom: 10%;
      width: 100%;
      color: #999;
      font-size: 12px;
      text-align: center;
    }
  }
}

// 输入框统一宽度
.info {
  width: 410px;
}

// 深度修改验证码组件样式
:deep(.login-captcha) {
  height: 40px;
}
</style>
