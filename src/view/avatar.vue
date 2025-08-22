<template>
  <el-upload
      class="avatar-uploader"
      action="http://localhost:8080/upload/uploadFile"
      list-type="picture-card"
      @preview="handlePictureCardPreview"
      :on-change="justselect"
      :before-upload="beforeAvatarUpload"
      :auto-upload="false"
      :on-success="handleSuccess"
      ref="upload"
  >
    <el-icon><Plus /></el-icon>
  </el-upload>
  <el-dialog v-model="dialogVisible">
    <img w-full :src="imageUrl" alt="Preview Image" />
  </el-dialog>
  <el-button class="ml-3" type="success" @click="submitUpload">
    上传
  </el-button>

  <div v-if="imageSrc">
    <img :src="imageSrc" alt="Uploaded Image">
  </div>
</template>

<script lang="ts" setup>
import { ref} from 'vue'
import {ElMessage, ElMessageBox, genFileId, UploadFile, UploadInstance, UploadRawFile} from 'element-plus'
import { Plus } from '@element-plus/icons-vue'

import type { UploadProps } from 'element-plus'

const imageUrl = ref('')
const dialogVisible = ref(false)
const justselect=(uploadFile:UploadFile) => {
  imageUrl.value = URL.createObjectURL(uploadFile.raw!)
}
//上传前检查图片格式与大小
const beforeAvatarUpload: UploadProps['beforeUpload'] = (rawFile) => {
  if (rawFile.type !== 'image/jpeg') {
    ElMessage.error('Avatar picture must be JPG format!')
    return false
  } else if (rawFile.size / 1024 / 1024 > 2) {
    ElMessage.error('Avatar picture size can not exceed 2MB!')
    return false
  }
  return true
}

const imageSrc = ref()

// 上传成功后的处理函数
const handleSuccess = (response: any) => {
  // 假设服务器返回的是一个JSON对象
  if (response.code === 200) {
    ElMessage.success(response.message)

    const file=response.data
    imageSrc.value = getImageUrl(file)
    console.log(imageSrc.value)
  } else {
    ElMessage.error(response.message || '上传失败')
  }
}

const upload = ref<UploadInstance>()

const submitUpload =async () => {
 await upload.value!.submit();
}

function getImageUrl(id: string) {
  // 这里构建你的图片URL，根据你的后端API进行调整
  // 假设你的后端API是 http://localhost:8080/images/{fileId}
  return `http://localhost:8080/img/${id}`
}

const handlePictureCardPreview: UploadProps['onPreview'] = (uploadFile) => {
  if (uploadFile.url) {
    imageUrl.value = uploadFile.url;
    dialogVisible.value = true;
  } else {
    // 处理 uploadFile.url 不存在的情况
    console.error('uploadFile.url is not available');
  }
}
</script>

<style scoped>
.avatar-uploader .avatar {
  width: 178px;
  height: 178px;
  display: block;
}
</style>

<style>
.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.el-icon.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 178px;
  height: 178px;
  text-align: center;
}
</style>
