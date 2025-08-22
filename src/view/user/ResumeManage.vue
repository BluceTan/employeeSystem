<script setup>
import {onMounted, ref} from "vue";
import {Delete} from "@element-plus/icons-vue";
import {ElMessage} from "element-plus";
import {SAEdelete, SAEfind, SAEupdate} from "@/api/sae.js";

let resume = ref([])

onMounted(()=>{
  fetchData();
})
const fetchData = () => {
  // 更新页面数据
  SAEfind(1).then(res => {
    res.data.forEach(item => {
      resume.value.push(item);
    });
  })
}

const editSAE=async (id)=>{
  let result = await SAEupdate(id);
  ElMessage.success(result.msg? result.msg : '修改成功');
}

const deleteSAE = async (id)=>{
  let result = await SAEdelete(id);
  ElMessage.success(result.msg? result.msg : '修改成功');
}
</script>
<template>
  <el-card class="page-container">
    <template #header>
      <div class="header">
        <span>简历管理</span>
      </div>
    </template>

    <!-- 文章列表 -->
    <el-table :data="resume" style="width: 100%">
      <el-table-column label="Id" prop="sId"></el-table-column>
      <el-table-column label="姓名" prop="name"></el-table-column>
      <el-table-column label="性别" prop="sex"> </el-table-column>
      <el-table-column label="教育背景" prop="education"> </el-table-column>
      <el-table-column label="经历" prop="experience"> </el-table-column>
      <el-table-column label="操作" width="100">
        <template #default="{ row }">
          <el-button circle plain type="primary" @click="editSAE(row.sId)">通过</el-button>
          <el-button :icon="Delete" circle plain type="danger" @click="deleteSAE(row.sId)"></el-button>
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