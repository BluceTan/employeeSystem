
<script setup>
import {onMounted} from 'vue'
import {ResumeInsertService, ResumeSelectService, ResumeUpdateService} from '@/api/resume.js'
import {useResumeStore} from '@/store/resume.js'
import {ElMessage} from "element-plus";
import {useUserStore} from "@/store/user.js";
import Tabbar from "@/view/user/Tabbar.vue";
const stuStore = useUserStore()

const Resumestore = useResumeStore()

onMounted(async()=>{
  let result = await ResumeSelectService(stuStore.sId);
  console.log(result)
  ElMessage.success(result.msg? result.msg : '查询成功');
  Resumestore.setSId(stuStore.sId)
  Resumestore.setResume(result.data)
})


const submitResume = async ()=>{
  console.log(Resumestore.resume)
  //调用接口
  let result = awaiResumeInsertService(Resumestore.resume);


  ElMessage.success(result.msg? result.msg : '修改成功');

  //修改pinia中的个人信息
  Resumestore.setResume(result)
}

const updateResume = async ()=>{
  //调用接口
  let result = await ResumeUpdateService(Resumestore.resume);
  ElMessage.success(result.msg? result.msg : '修改成功');

  //修改pinia中的个人信息
  Resumestore.setResume(result)
}
</script>


<template>
  <Tabbar/>
  <el-form class="center" :model="Resumestore.resume" label-width="auto" style="max-width: 600px">
    <div class="register-title">
      <h3>
        简历
      </h3>
    </div>
    <el-form-item>
        姓名
      <el-input v-model="Resumestore.resume.name" />
    </el-form-item>
    <el-form-item>
        性别
      <el-select v-model="Resumestore.resume.sex" placeholder="请选择">
        <el-option label="男" value="男" />
        <el-option label="女" value="女" />
      </el-select>
    </el-form-item>
    <el-form-item prop="education">
      大学
      <el-input v-model="Resumestore.resume.education" />
    </el-form-item>
    <el-form-item prop="experience">
      经历
      <el-input v-model="Resumestore.resume.experience" type="textarea" />
    </el-form-item>
    <el-form-item>
      <el-button type="primary" @click="submitResume">上传</el-button>
      <el-button type="primary" @click="updateResume">更新</el-button>
    </el-form-item>
  </el-form>
</template>


<style lang="less" scoped>
.center{
  border-radius: 15px;
  background-clip: padding-box;
  margin: 20px auto;
  width: 450px;
  padding: 35px 35px 15px 35px;
  background: white;
  border:1px solid #eaeaea;
  font-weight: bolder;
  .register-title{
    margin: 0 auto 20px auto;
    text-align: center;
    color:#535bf2;
  }
}
</style>
