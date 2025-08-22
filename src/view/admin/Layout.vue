<template>
  <el-container class="layout-container">
    <el-aside width="200px">
      <div class="el-aside__logo"></div>
      <el-menu active-text-color="#ffd04b" background-color="#232323" text-color="#fff" router>
        <el-menu-item index="/admin/manage">
          <span>学生管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/company">
          <span>企业管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/empBr">
          <span>招聘管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/complain">
          <span>投诉管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/comment">
          <span>评论管理</span>
        </el-menu-item>
        <el-menu-item index="/admin/classification">
          <span>标签管理</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
      <el-container>
        <el-header>
          <div>用户：<strong>admin</strong></div>
          <span class="el-dropdown__box">
            <img :src="AvatarIcon" class="mine-img">
          </span>
          </el-header>

        <el-main>
          <router-view></router-view>
        </el-main>
      </el-container>
  </el-container>
</template>

<script setup>
// ...
import AvatarIcon from "@/assets/avatar.jpg";
</script>

<style lang="less" scoped>
.layout-container {
  height: 100vh;
  display: flex;
  flex-direction: row;

  .el-aside {
    background-color: #232323;

    &__logo {
      height: 120px;
      background: url('@/assets/logo.png') no-repeat center / 120px auto;
    }

    .el-menu {
      border-right: none;
    }
  }
  .el-header{
    background-color: #fff;
    display: flex;
    align-items: center;
    justify-content: space-between;
  }
  .mine-img {
    -webkit-box-flex: 0;
    -ms-flex: 0 0 40px;
    flex: 0 0 40px;
    margin-right: 12px;
    border-radius: 50%;
    width: 40px;
    height: 40px;
  }
}

.el-main{
  background-color: #666;
}
</style>