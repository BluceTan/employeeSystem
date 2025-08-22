<script setup>
import {onMounted, ref} from "vue";
import {deleteEmp, deleteStu, employerAll, studentAll} from "@/api/user.js";
import {Delete} from "@element-plus/icons-vue";
import {ElMessage} from "element-plus";

let Employer = ref([])

onMounted(()=>{
  getEmployer();
})
const getEmployer=()=>{
  employerAll().then(res=>{
    Employer.value=res.data
  }).catch(err => {
    message.error('获取详情失败')
  })
}

const deleteEmployer = async (name)=>{
  let result = await deleteEmp(name);
  ElMessage.success(result.msg? result.msg : '修改成功');
}
</script>
<template>
  <el-card class="page-container">
    <template #header>
      <div class="header">
        <span>企业管理</span>
      </div>
    </template>

    <!-- 文章列表 -->
    <el-table :data="Employer" style="width: 100%">
      <el-table-column label="企业Id" width="400" prop="id"></el-table-column>
      <el-table-column label="企业名" prop="name"></el-table-column>
      <el-table-column label="用户名" prop="account"> </el-table-column>
      <el-table-column label="操作" width="100">
        <template #default="{ row }">
          <el-button :icon="Delete" circle plain type="danger" @click="deleteEmployer(row.name)"></el-button>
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