<script lang="ts" setup>
import { reactive, ref } from 'vue'
import type { FormInstance, FormRules } from 'element-plus'

const ruleFormRef = ref<FormInstance>()
import {useTabbarStore} from '../store/TabbarStore.js'
const store = useTabbarStore();

import { userRegisterService} from '../api/user.js'
import {ElMessage} from "element-plus";
import router from "../router";


const jump = ()=>{
  store.Tabbarchange(true)
}
const validatePass = (rule: any, value: any, callback: any) => {
  if (value === '') {
    callback(new Error('Please input the password'))
  } else {
    if (ruleForm.checkPassword !== '') {
      if (!ruleFormRef.value) return
      ruleFormRef.value.validateField('checkPass', () => null)
    }
    callback()
  }
}
const validatePass2 = (rule: any, value: any, callback: any) => {
  if (value === '') {
    callback(new Error('Please input the password again'))
  } else if (value !== ruleForm.password) {
    callback(new Error("Two inputs don't match!"))
  } else {
    callback()
  }
}

const ruleForm = reactive({
  account:"",
  table:"student",
  Name:"",
  password: '',
  checkPassword: ''
})

const register = async () => {
  try {
    const result = await userRegisterService(ruleForm);
    if('code' in result)
    if (result.code === 200) { // 根据您的API响应调整这里的代码
      ElMessage.success('注册成功'); // 如果msg存在，则显示msg，否则显示“注册成功”
      // 根据需要，您可以导航到另一个页面或留在当前页面
      router.push('/Login');
      store.Tabbarchange(true)
    } else {
      // 如果操作失败，显示错误信息
      ElMessage.error( '注册失败');
    }
  } catch (error) {
    // 捕获任何异步错误，并显示错误信息
    console.error('注册过程中发生错误:', error);
    ElMessage.error('注册失败，请重试');
  } finally {
    // 如果需要在无论成功还是失败后都执行某些操作（如清理资源），可以在这里添加
    // 但是，通常不建议在这里进行页面导航，因为它会覆盖掉try和catch块中的导航逻辑
  }

  // 如果确实需要在所有情况下都跳转到登录页面，请在finally块中执行，但这通常不是最佳实践

};

const rules = reactive<FormRules<typeof ruleForm>>({
  password: [{ validator: validatePass, trigger: 'blur' }],
  checkPassword: [{ validator: validatePass2, trigger: 'blur' }]
})

const resetForm = (formEl: FormInstance | undefined) => {
  if (!formEl) return
  formEl.resetFields()
}
</script>

<template>
  <div id="poster">
    <el-form
        ref="ruleFormRef"
        :model="ruleForm"
        :rules="rules"
        label-width="auto"
        class="ruleForm"
    >
      <div class="register-title">
        <h3>
          大学生兼职系统注册
        </h3>
        <el-radio-group v-model="ruleForm.table">
          <el-radio-button value="student">学生</el-radio-button>
          <el-radio-button value="employer">招聘者</el-radio-button>
        </el-radio-group>
      </div>
      <el-form-item  prop="account">
        <el-input v-model="ruleForm.account" type="text" placeholder="账号"  />
      </el-form-item>
      <el-form-item  prop="name">
        <el-input v-model="ruleForm.Name" type="text" placeholder="实名" />
      </el-form-item>
      <el-form-item prop="pass">
        <el-input v-model="ruleForm.password" placeholder="密码" type="password" autocomplete="off" />
      </el-form-item>
      <el-form-item  prop="checkPass">
        <el-input
            v-model="ruleForm.checkPassword"
            type="password"
            autocomplete="off"
            placeholder="确认密码"
        />
      </el-form-item>

      <el-form-item class="bt">
        <el-button type="primary" @click="register">
          注册
        </el-button>
        <el-button @click="resetForm(ruleFormRef)">重置</el-button>
      </el-form-item>
      <router-link to="/Login" @click="jump" >点击登录</router-link>
    </el-form>
  </div>
</template>


<style lang="less" scoped>
#poster{
  background-position: center;
  height: 100%;
  width: 100%;
  background-size: cover;
  position: fixed;
  background-image: url("../assets/down.jpeg");
}
.ruleForm{
  border-radius: 15px;
  background-clip: padding-box;
  margin: 200px 840px;
  width: 350px;
  padding: 35px 35px 15px 35px;
  background: #eaeaea;
  border:1px solid #eaeaea;
  .register-title{
    margin: 0px auto 20px auto;
    text-align: center;
    color:#535bf2;
  }
  .bt{
    display: block;
    margin-left: auto;
    margin-right: auto;
    width: 150px;
  }
}

</style>