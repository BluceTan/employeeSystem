<script setup>
import {useTabbarStore} from '../../store/TabbarStore.js'
import {reactive, ref} from 'vue'
import router from "../../router/index.js";
import {ElMessage, ElMessageBox} from "element-plus";
const store = useTabbarStore();
import WeiboShareIcon from '@/assets/wb-share.svg';
import MessageIcon from '@/assets/message-icon.svg';
const dialogFormVisible = ref(false)
import {userLoginService} from "../../api/user.js";
import {useUserStore} from "@/store/user.js";
import {EmpBrFindIdService} from "@/api/empBr.js";
import {ComplainFindName} from "@/api/complain.js";


const userStore = useUserStore()
const form = reactive({
  table:"student",
  account:"",
  password:""
})
const msgData=ref()
let msgVisible = ref(false)
const jump = ()=>{
  store.Tabbarchange(false)
}

const msgclick = () =>{
  ComplainFindName(userStore.eName).then(res => {
    msgData.value = res.data
    console.log(msgData.value)
    msgVisible.value=true
  }).catch(err => {
    message.error('获取详情失败')
  })
}
const login =async ()=>{
  //调用接口,完成登录
  let result =  await userLoginService(form);
  /* if(result.code===0){
   alert(result.msg? result.msg : '登录成功')
  }else{
   alert('登录失败')
  } */
  //alert(result.msg? result.msg : '登录成功')
  ElMessage.success(result.msg ? result.msg : '登录成功')
  localStorage.setItem("user", JSON.stringify(result.data));
  userStore.setStu(result)
  userStore.setEn(result)
  console.log(userStore.sId)
  //把得到的token存储到pinia中
  // tokenStore.setToken(result.data)
  //跳转到首页 路由完成跳转
  dialogFormVisible.value = false
}

const handleCommand = (command)=>{
  //判断指令
  if(command === 'reset'){
    //退出登录
    ElMessageBox.confirm(
        '您确认要退出吗?',
        '温馨提示',
        {
          confirmButtonText: '确认',
          cancelButtonText: '取消',
          type: 'warning',
        }
    )
        .then(async () => {
          //退出登录
          //1.清空pinia中存储的token以及个人信息
          // tokenStore.removeToken()
          // userInfoStore.removeInfo()

          //2.跳转到登录页面
          dialogFormVisible.value = false
          ElMessage({
            type: 'success',
            message: '退出登录成功',
          })

        })
        .catch(() => {
          ElMessage({
            // type: 'info',
            message: '用户取消了退出登录',
          })
        })
  }else{
    //路由
    router.push('/user/'+command)
  }
}

const activeIndex = ref('/')

</script>

<template>
  <div class="header" STYLE="">
    <div class="logo"></div>
    <el-menu
        :default-active="$route.path"
        class="el-menu-demo"
        mode="horizontal"
        background-color="black"
        text-color="#fff"
        active-text-color="aqua"
        router
    >
<!--      <div style="width: 50px;height: 50px; border-radius:25px;border: 2px solid #288dda; font-size: 35px ;text-align: center;color: #288dda">聘</div>-->
      <el-menu-item index="/">首页</el-menu-item>
<!--      <el-menu-item index="2">社区</el-menu-item>-->
<!--      <el-sub-menu index="4">-->
<!--        <template #title>我的工作台</template>-->
<!--        <el-menu-item index="4-1">item one</el-menu-item>-->
<!--        <el-menu-item index="4-2">item two</el-menu-item>-->
<!--        <el-menu-item index="4-3">item three</el-menu-item>-->
<!--        <el-sub-menu index="4-4">-->
<!--          <template #title>item four</template>-->
<!--          <el-menu-item index="4-4-1">item one</el-menu-item>-->
<!--          <el-menu-item index="4-4-2">item two</el-menu-item>-->
<!--          <el-menu-item index="4-4-3">item three</el-menu-item>-->
<!--        </el-sub-menu>-->
<!--      </el-sub-menu>-->
    </el-menu>
    <div class="header-right">
      <el-button type="text" @click="dialogFormVisible = true">登录</el-button>
      <el-dialog class="center" v-model="dialogFormVisible"  width="500">
        <el-form style="max-width: 350px"
                 label-width="auto">
          <div class="login-title">
            <h3>
              大学生兼职系统登录
            </h3>
            <el-radio-group v-model="form.table">
              <el-radio-button value="student">学生</el-radio-button>
              <el-radio-button value="admin">管理员</el-radio-button>
              <el-radio-button value="employer">招聘者</el-radio-button>
            </el-radio-group>
          </div>
          <el-form-item label="用户名" >
            <el-input v-model="form.account" type="text" autocomplete="off" />
          </el-form-item>
          <el-form-item label="密码">
            <el-input v-model="form.password" type="password" autocomplete="off" />
          </el-form-item>
          <el-form-item style="width: 100% ">
            <el-button type="primary" class="bt" @click="login">登录</el-button>
            <router-link to="/Register" @click="jump" >点击注册</router-link>
          </el-form-item>
        </el-form>
      </el-dialog>
      <el-dropdown placement="bottom-end" @command="handleCommand">
        <span class="el-dropdown__box">
          <el-avatar><img :src="WeiboShareIcon"/></el-avatar>
        </span>
        <template #dropdown>
          <el-dropdown-menu>
            <el-dropdown-item v-if="false" command="resume" >个人简历</el-dropdown-item>
            <el-dropdown-item v-else command="emp" >招聘简章</el-dropdown-item>
            <el-dropdown-item command="avatar" >更换头像</el-dropdown-item>
            <el-dropdown-item command="video" >上传视频</el-dropdown-item>
            <el-dropdown-item command="videoselect" >查看视频</el-dropdown-item>
            <el-dropdown-item command="resumeManage" >简历管理</el-dropdown-item>
            <el-dropdown-item command="reset">退出登录</el-dropdown-item>
          </el-dropdown-menu>
        </template>
      </el-dropdown>
    </div>
    <div class="right-icon" @click="msgclick">
      <img :src="MessageIcon">
      <span class="msg-point" style=""></span>
    </div>
    <div>
      <el-drawer
          title="我的消息"
          placement="right"
          :maskClosable="true"
          v-model="msgVisible"
      >
          <div class="list-content">
            <div class="notification-view">
              <div class="list">
                <div class="notification-item flex-view" v-for="item in msgData">
                  <!---->
                  <div class="content-box">
                    <div class="header">
                      <span class="title-txt">{{item.id}}</span>
                      <br>
                      <span class="time">{{ item.time }}</span>
                    </div>
                    <div class="head-text">
                    </div>
                    <div class="content">
                      <p>{{ item.content }}</p>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
      </el-drawer>
    </div>
  </div>
</template>

<style lang="less" scoped>
.header{
  display: flex;
  background: #3d3434;
  color: #fff;
  .logo{
    padding: 0 30px;
    line-height: 40px;
    background-image: url("../../assets/logo.png");
    background-size: contain;
  }
  .header-right{
    padding: 0 30px;
    line-height: 40px;
    .router-link{
      color: #fff;
      text-decoration: none;
    }
    .router-link-active{
      font-weight: 700;
      color: aqua;
    }
  }
  .el-menu-demo{
    flex: 1;
    font-size: 16px;
    font-weight: 700;
    background: #3d3434;
    .el-menu-item{
      height: 40px;
      line-height: 40px;
    }
  }
  /deep/ .el-menu--horizontal>.el-sub-menu .el-sub-menu__title{
    height: 40px !important;
    line-height: 40px;
  }
  .el-menu.el-menu--horizontal{
    border-bottom: none;
  }

  .center{
    background: #ffff;
    border-radius: 5px;
    padding-top: 15px;
    padding-left: 30px;
    padding-bottom: 15px;
    width: 390px;
    height: 260px;
    position: fixed;
    margin: auto;
    top: 0;
    left: 0;
    right: 0;
    bottom: 0;
    .bt{
      display: block;
      margin-left: auto;
      margin-right: auto;
      width: 150px;
    }
    .login-title{
      margin: 0 auto 20px auto;
      text-align: center;
      color:#535bf2;
    }

  }
  .right-icon {
    opacity: 0.5;
    position: relative;
    width: 24px;
    margin: 4px 20px 0 -30px;
    cursor: pointer;
    display: inline-block;
    font-size: 0;
    span {
      position: absolute;
      right: -15px;
      top: -3px;
      font-size: 12px;
      color: #fff;
      background: #4684e2;
      border-radius: 8px;
      padding: 0 4px;
      height: 16px;
      line-height: 16px;
      font-weight: 600;
      min-width: 20px;
      text-align: center;
    }
    .msg-point {
      position: absolute;
      right: -4px;
      top: 0;
      min-width: 8px;
      width: 8px;
      height: 8px;
      background: #4684e2;
      border-radius: 50%;
    }
  }

  .self-img {
    width: 32px;
    height: 32px;
    border-radius: 50%;
    vertical-align: middle;
    cursor: pointer;
  }
  .btn {
    background: #4684e2;
    font-size: 14px;
    color: #fff;
    border-radius: 32px;
    text-align: center;
    width: 66px;
    height: 32px;
    line-height: 32px;
    vertical-align: middle;
    margin-left: 32px;
  }
}

.content-list {
  flex: 1;

  .list-title {
    color: #152844;
    font-weight: 600;
    font-size: 18px;
    //line-height: 24px;
    height: 48px;
    margin-bottom: 4px;
    border-bottom: 1px solid #cedce4;
  }
}


.notification-item {
  padding-top: 16px;

  .avatar {
    width: 32px;
    height: 32px;
    border-radius: 50%;
    margin-right: 8px;
  }

  .content-box {
    flex: 1;
    border-bottom: 1px dashed #e9e9e9;
    padding: 4px 0 16px;
  }

  .header {
    margin-bottom: 12px;
    background-color: #e9e9e9;

  }

  .title-txt {
    color: #315c9e;
    font-weight: 500;
    font-size: 14px;
  }

  .time {
    margin-top: 20px;
    color: #a1adc5;
    font-size: 14px;

  }

  .head-text {
    color: #152844;
    font-weight: 500;
    font-size: 14px;
    line-height: 22px;
  }

  .head-text .name {
    margin-right: 8px;
  }

  .content {
    margin-top: 4px;
    color: #484848;
    font-size: 14px;
    line-height: 22px;
  }


}
</style>