<script setup>
import {onMounted, ref} from "vue";
import {Delete, Edit} from "@element-plus/icons-vue";
import {ElMessage} from "element-plus";
import {deleteEmpBrNameService, EmpBrFindIdService, EmpBrSelectService, EmpBrUpdateService} from "@/api/empBr.js";

let empBr = ref([])
let visible = ref(false)
const form = ref({
  eId:'',
  profession: '',
  classification: '',
  company: '',
  zone: '',
  startDate:'',
  endDate:'',
  people: 1,
  jobDescribe: ''
});

onMounted(()=>{
  fetchData();
})
const fetchData = () => {
  // 更新页面数据
  EmpBrSelectService().then(res => {
    res.data.forEach(item => {
      empBr.value.push(item);
    });
  })
}

const editEmpBr= (id)=>{
  EmpBrFindIdService(id).then(res => {
    form.value = res.data
    console.log(form.value)
    visible.value=true
  }).catch(err => {
    message.error('获取详情失败')
  })
}

const updateEmpBr=async (form)=>{
  console.log(form.value)
  let result = await EmpBrUpdateService(form);
  visible.value=false
  ElMessage.success(result.msg? result.msg : '修改成功');
}

const deleteEmpBr = async (name)=>{
  let result = await deleteEmpBrNameService(name);
  ElMessage.success(result.msg? result.msg : '修改成功');
}
</script>
<template>
  <el-card class="page-container">
    <template #header>
      <div class="header">
        <span>招聘管理</span>
      </div>
    </template>

    <!-- 文章列表 -->
    <el-table :data="empBr" style="width: 100%">
      <el-table-column label="Id" prop="eId"></el-table-column>
      <el-table-column label="创建人名字" prop="eName"></el-table-column>
      <el-table-column label="公司名" prop="company"> </el-table-column>
      <el-table-column label="地区" prop="zone"> </el-table-column>
      <el-table-column label="开始时间" prop="startDate"> </el-table-column>
      <el-table-column label="结束时间" prop="endDate"> </el-table-column>
      <el-table-column label="人数" prop="people"> </el-table-column>
      <el-table-column label="工作描述" prop="jobDescribe"> </el-table-column>
      <el-table-column label="工资" prop="money"> </el-table-column>
      <el-table-column label="分类" prop="classification"> </el-table-column>
      <el-table-column label="工作名" prop="profession"> </el-table-column>
      <el-table-column label="操作" width="100">
        <template #default="{ row }">
          <el-button :icon="Edit" circle plain type="primary" @click="editEmpBr(row.eId)"></el-button>
          <el-button :icon="Delete" circle plain type="danger" @click="deleteEmpBr(row.eName)"></el-button>
        </template>
      </el-table-column>
      <template #empty>
        <el-empty description="没有数据" />
      </template>
    </el-table>
    <el-dialog v-model="visible">
      <el-form label-width="auto" style="max-width: 600px">
        <el-form-item label="招聘名称">
          <el-input v-model="form.profession" />
        </el-form-item>
        <el-form-item label="工种" >
          <el-radio-group v-model="form.classification">
            <el-radio label="1">教育培训</el-radio>
            <el-radio label="2">酒店/旅游</el-radio>
            <el-radio label="3">财务/审计/税务I</el-radio>
            <el-radio label="4">电子/电气/通信</el-radio>
            <el-radio label="5">生活服务/零售</el-radio>
            <el-radio label="6">汽车</el-radio>
            <el-radio label="7">房地产/建筑</el-radio>
            <el-radio label="8">医疗健康</el-radio>
            <el-radio label="9">金融</el-radio>
            <el-radio label="10">互联网/AI</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="招聘公司">
          <el-input v-model="form.company" />
        </el-form-item>
        <el-form-item label="工作地区">
          <el-input v-model="form.zone" />
        </el-form-item>
        <el-form-item label="开始时间">
          <el-input v-model="form.startDate" />
        </el-form-item>
        <el-form-item label="结束时间">
          <el-input v-model="form.endDate" />
        </el-form-item>
        <el-form-item label="需要人数">
          <el-input-number v-model="form.people" :min="1" :max="10" />
        </el-form-item>
        <el-form-item label="工作描述">
          <el-input v-model="form.jobDescribe" type="textarea" />
        </el-form-item>
        <el-form-item label="薪资报酬">
          <el-input
              v-model="form.money"
              style="width: 240px"
              placeholder="Please input"
              :formatter="(value) => `$ ${value}`.replace(/\B(?=(\d{3})+(?!\d))/g, ',')"
              :parser="(value) => value.replace(/\$\s?|(,*)/g, '')"
          />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="updateEmpBr(form)">更新</el-button>
          <el-button @click="visible=false">返回</el-button>
        </el-form-item>
      </el-form>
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