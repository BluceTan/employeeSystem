<script setup>
import {onMounted, reactive, ref, watch} from "vue";
import {EmpBrInsertService} from "@/api/empBr.js";
import {ElMessage} from "element-plus";
import {useUserStore} from "@/store/user.js";
import Tabbar from "@/view/user/Tabbar.vue";
const defaultTime = new Date(2000, 1, 1, 12, 0, 0)

const userStore = useUserStore()

const form = reactive({
  eName:'',
  company:'',
  zone: '',
  startDate:'', // 使用 null 或 undefined 作为初始值
  endDate:'',
  people:'',
  jobDescribe: '',
  money:'',
  profession:'',
  classification:''
})

onMounted(()=>{
  form.eName = userStore.eName
})

const dateTimeRangeRef = ref('');

function setDateTimeRange(dates) {
  if (Array.isArray(dates) && dates.length === 2) {
    form.dateTimeRange.startDate = dates[0].toISOString();
    form.dateTimeRange.endDate = dates[1].toISOString();
  }
}

const onSubmit=async ()=>{
  form.startDate = dateTimeRangeRef.value[0];
  form.endDate = dateTimeRangeRef.value[1];
  console.log(form)
  //调用接口
  let result = await EmpBrInsertService(form);


  ElMessage.success(result.msg? result.msg : '修改成功');
}
</script>
<template>
  <Tabbar/>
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
    <el-form-item label="上班时间">
      <el-date-picker
          v-model="dateTimeRangeRef"
          type="datetimerange"
          start-placeholder="开始时间"
          end-placeholder="结束时间"
          :default-time="defaultTime"
          range-separator="至"
      >
      </el-date-picker>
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
      <el-button type="primary" @click="onSubmit">上传</el-button>
      <el-button>返回</el-button>
    </el-form-item>
  </el-form>
</template>

