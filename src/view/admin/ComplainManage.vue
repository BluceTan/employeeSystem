<script setup>
import {onMounted, ref} from "vue";
import {Delete} from "@element-plus/icons-vue";
import {ElMessage} from "element-plus";
import {ComplainDeleteService, ComplainSelectService} from "@/api/complain.js";

let complain = ref([])

onMounted(()=>{
  fetchData();
})
const fetchData = () => {
  // 更新页面数据
  ComplainSelectService().then(res => {
    res.data.forEach(item => {
      complain.value.push(item);
    });
  })
}


const deleteComplain = async (id)=>{
  let result = await ComplainDeleteService(id);
  ElMessage.success(result.msg? result.msg : '修改成功');
}
</script>
<template>
  <el-card class="page-container">
    <template #header>
      <div class="header">
        <span>投诉管理</span>
      </div>
    </template>

    <!-- 文章列表 -->
    <el-table :data="complain" style="width: 100%">
      <el-table-column label="Id" prop="id"></el-table-column>
      <el-table-column label="公司名" prop="company"></el-table-column>
      <el-table-column label="内容" prop="content"> </el-table-column>
      <el-table-column label="时间" prop="time"> </el-table-column>
      <el-table-column label="举报人Id" prop="uId"> </el-table-column>
      <el-table-column label="操作" width="100">
        <template #default="{ row }">
          <el-button :icon="Delete" circle plain type="danger" @click="deleteComplain(row.id)"></el-button>
        </template>
      </el-table-column>
      <template #empty>
        <el-empty description="没有数据" />
      </template>
    </el-table>

  </el-card>
</template>
<style lang="less" scoped>
.page-container {
  min-height: 100%;
  box-sizing: border-box;

  .header {
    display: flex;
    align-items: center;
    justify-content: space-between;
  }
}

/* 抽屉样式 */
.avatar-uploader {
  /deep/
    .avatar {
      width: 178px;
      height: 178px;
      display: block;
    }

    .el-upload {
      border: 1px dashed var(--el-border-color);
      border-radius: 6px;
      cursor: pointer;
      position: relative;
      overflow: hidden;
      transition: var(--el-transition-duration-fast);
    }

    .el-upload:hover {
      border-color: var(--el-color-primary);
    }

    .el-icon.avatar-uploader-icon {
      font-size: 28px;
      color: #8c939d;
      width: 178px;
      height: 178px;
      text-align: center;
    }
  }


.editor {
  width: 100%;

  :deep(.ql-editor) {
    min-height: 200px;
  }
}
</style>