<script setup>
import {onMounted, ref} from "vue";
import {Delete, Edit} from "@element-plus/icons-vue";
import {ElMessage} from "element-plus";
import {ClassificationDeleteService, jobTypeInsertService, jobTypeSelectService} from "@/api/jobType.js";

let jobType = ref([])
let visible = ref(false)
const form = ref({
  cName:''
});

onMounted(()=>{
  fetchData();
})
const fetchData = () => {
  // 更新页面数据
  jobTypeSelectService().then(res => {
    res.data.forEach(item => {
      jobType.value.push(item);
    });
  })
}

const Submit = async (form)=>{

  let result = await jobTypeInsertService(form)

  ElMessage.success(result.msg? result.msg : '修改成功');
  visible.value = false

}

const deleteTag = async (id)=>{
  let result = await ClassificationDeleteService(id);
  ElMessage.success(result.msg? result.msg : '修改成功');
}
</script>
<template>
  <el-card class="page-container">
    <template #header>
      <div class="header">
        <span>分类管理</span>
        <div class="extra">
          <el-button type="primary" @click="visible = true">添加标签</el-button>
        </div>
      </div>
    </template>

    <!-- 文章列表 -->
    <el-table :data="jobType" style="width: 100%">
      <el-table-column label="Id" prop="cId"></el-table-column>
      <el-table-column label="分类标签" prop="cName"></el-table-column>
      <el-table-column label="操作" width="100">
        <template #default="{ row }">
          <el-button :icon="Delete" circle plain type="danger" @click="deleteTag(row.cId)"></el-button>
        </template>
      </el-table-column>
      <template #empty>
        <el-empty description="没有数据" />
      </template>
    </el-table>
    <el-dialog
        v-model="visible"
        width="500"
        title="添加分类"
    ><div>
      <span style="font-size: 16px;margin-left: 10%">标签名:</span>
      <el-input style="width: 200px;margin-left: 5px;" v-model="form.cName"/>
    </div>
      <div>
      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="visible = false">否</el-button>
          <el-button type="primary" @click="Submit(form)">
            是
          </el-button>
        </div>
      </template>
    </el-dialog>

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