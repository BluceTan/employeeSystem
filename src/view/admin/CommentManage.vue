<script setup>
import {onMounted, ref} from "vue";
import {Delete} from "@element-plus/icons-vue";
import {ElMessage} from "element-plus";
import {CommentInsertService, CommentSelectService, deleteCom} from "@/api/comment.js";
import {useUserStore} from "@/store/user.js";
const userStore = useUserStore()
let Comment = ref([])
let visible = ref(false)
const form = ref({
  Id:'',
  content: '',
  likeCount: 0,
  uId: '',
  account: '',
  eId:'',
});

onMounted(()=>{
  fetchData();
})
const fetchData = () => {
  // 更新页面数据
  CommentSelectService().then(res => {
    res.data.forEach(item => {
      Comment.value.push(item);
    });
  })
}

const Submit = async (form)=>{

  form.uId=userStore.sId
  form.account=userStore.eName
  let result = await CommentInsertService(form)

  ElMessage.success(result.msg? result.msg : '修改成功');
  visible.value = false

}

const deleteComment = async (id)=>{
  let result = await deleteCom(id);
  ElMessage.success(result.msg? result.msg : '修改成功');
}
</script>
<template>
  <el-card class="page-container">
    <template #header>
      <div class="header">
        <span>评论管理</span>
        <div class="extra">
          <el-button type="primary" @click="visible = true">添加评论</el-button>
        </div>
      </div>
    </template>

    <!-- 文章列表 -->
    <el-table :data="Comment" style="width: 100%">
      <el-table-column label="Id" prop="id"></el-table-column>
      <el-table-column label="内容" prop="content"></el-table-column>
      <el-table-column label="点赞数" prop="likeCount"> </el-table-column>
      <el-table-column label="用户Id" prop="uId"> </el-table-column>
      <el-table-column label="用户名" prop="account"> </el-table-column>
      <el-table-column label="评论时间" prop="commentTime"> </el-table-column>
      <el-table-column label="简历Id" prop="eId"> </el-table-column>
      <el-table-column label="操作" width="100">
        <template #default="{ row }">
          <el-button :icon="Delete" circle plain type="danger" @click="deleteComment(row.id)"></el-button>
        </template>
      </el-table-column>
      <template #empty>
        <el-empty description="没有数据" />
      </template>
    </el-table>
    <el-dialog
        v-model="visible"
        width="500"
        title="投诉"
    ><div>
      <span style="font-size: 16px;margin-left: 10%">评论内容:</span>
      <el-input style="width: 200px;margin-left: 5px;" v-model="form.content"/>
    </div>
      <div>
      <p style="font-size: 16px;margin-left: 10%;line-height: 20px">简历Id:
        <el-input style="width: 200px;margin-left: 20px;" v-model="form.eId"/>
      </p>

      </div>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="visible = false">否</el-button>
          <el-button type="primary" @click="Submit(form)">
            确定评论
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