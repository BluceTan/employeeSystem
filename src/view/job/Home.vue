<template>
  <div>
      <div class="search-container">
        <input type="text" v-model="contentData.findName" @keydown.enter="search">
        <button @click="search">搜索</button>
      </div>
    <div class="content">
      <div class="content-left">
        <div class="left-search-item">
          <h4>岗位分类</h4>
          <el-tree
              :data="contentData.cData"
              :props="contentData.defaultProps"
              node-key="cId"
              @nodeClick="getRecommend"
              style="min-height: 220px;">
          </el-tree>
        </div>
        <div class="left-search-item"><h4>热门标签</h4>
          <div class="tag-view tag-flex-view">
            <span class="tag" :class="{'tag-select': contentData.selectTagId===item.id}"
                  v-for="item in contentData.tagData" :key="item.id"
                  @click="clickTag(item.name)">{{ item.name}}</span>
          </div>
        </div>
      </div>
      <div class="content-right">
        <div class="top-select-view flex-view">
          <div class="order-view">
            <span class="title"></span>
            <span class="tab"
                  :class="contentData.selectTabIndex===index? 'tab-select':''"
                  v-for="(item,index) in contentData.tabData"
                  :key="index"
                  @click="selectTab(index)">
            {{ item }}
          </span>
            <span :style="{left: contentData.tabUnderLeft + 'px'}" class="tab-underline"></span>
          </div>
        </div>
        <div v-loading="contentData.loading" element-loading-text="加载中" element-loading-spinner="el-icon-loading" element-loading-background="rgba(0, 0, 0, 0.7)" style="min-height: 200px;">
          <div class="pc-thing-list flex-view">
            <div class="sub-li" v-for="item in contentData.pageData" @click="handleDetail(item)">
              <a class="job-info" target="_blank">
                <div class="sub-li-top">
                  <div class="sub-li-info">
                    <div class="name">{{item.profession}}</div>
                  </div>
                  <p class="salary">{{item.money}}</p>
                </div>
                <p class="job-text">
                  <span>地点：{{item.zone}}</span>
                  <span>人数：{{item.people}}</span>
                </p>
              </a>
            </div>
            <div v-if="contentData.pageData.length <= 0 && !contentData.loading" class="no-data" style="">暂无数据</div>
          </div>
        <div class="page-view" style="">
<!--          <a-pagination v-model="contentData.page" size="small" @change="changePage" :hideOnSinglePage="true"-->
<!--                        :defaultPageSize="contentData.pageSize" :total="contentData.total" :showSizeChanger="false"/>-->
        </div>
      </div>
    </div>
  </div>
  </div>
</template>


<script setup>
import {onMounted, reactive} from "vue";

import {jobTypeSelectService} from "@/api/jobType.js";
import {EmpBrFindClassService, EmpBrFindNameService, EmpBrSelectService} from "@/api/empBr.js";
import router from "@/router/index.js";
const contentData = reactive({
  findName:[],
  selectTagId: -1,
  cData: [],
  selectedKeys: [],
  tagData: [
    { id: 1, name: "java" },
    { id: 2, name: "python" },
    { id: 3, name: "保洁" },
    { id: 4, name:"工程师"}
  ]  ,
  loading: false,
  jobTypesLoaded:false,
  defaultProps: {
    children: 'children',
    label: 'cName'
  },

  tabData: ['最新', '最热', '推荐'],
  selectTabIndex: 0,
  tabUnderLeft: 12,

  thingData: [],
  pageData: [],

  page: 1,
  total: 0,
  pageSize: 12,
})

onMounted(()=>{
  initSider()
  fetchData()
  console.log(contentData.pageData)
})

const search= ()=>{
  contentData.pageData=[]
  EmpBrFindNameService(contentData.findName).then(res => {
    res.data.forEach(item => {
      contentData.pageData.push(item);
    });
  })
}
const clickTag = (name)=>{
  contentData.pageData=[]
  EmpBrFindNameService(name).then(res => {
    res.data.forEach(item => {
      contentData.pageData.push(item);
    });
  })
}
const getRecommend = (data)=> {
  contentData.pageData=[]
  if(data.cId<0){
    fetchData()
  }else {
    EmpBrFindClassService(data.cId).then(res => {
      res.data.forEach(item => {
        contentData.pageData.push(item);
      });
    })
  }
}
const initSider = () => {
  // 假设你的原始数据使用cId作为唯一标识
  contentData.cData.push({  cId: '-1', cName: '全部'}); // 添加一个带有cId的'全部'项

  jobTypeSelectService().then(res => {
    res.data.forEach(item => {
      contentData.cData.push(item);
    });

    // 在所有数据都加载完成后，再添加'其他'项
    contentData.cData.push({cId: '13',cName: '其他'}); // 添加一个带有cId的'其他'项
  });
}

const fetchData = () => {
  // 更新页面数据
  EmpBrSelectService().then(res => {
    res.data.forEach(item => {
      contentData.pageData.push(item);
    });
  })
}
const getSelectedKey = () => {
  return contentData.selectedKeys.length > 0 ? contentData.selectedKeys.value[0] : -1;
};

// 选项卡点击处理
const selectTab = (index) => {
  contentData.selectTabIndex = index
  contentData.tabUnderLeft = 12 + 50 * index
  console.log(contentData.selectTabIndex)
  let sort = (index === 0 ? 'recent' : index === 1 ? 'hot' : 'recommend')
  const data = {sort: sort}
  if (contentData.selectTagId !== -1) {
    data['tag'] = contentData.selectTagId
  } else {
    data['c'] = getSelectedKey()
  }
};

// 获取排序类型
// 最新|最热|推荐
const handleDetail = (item) => {
  // 跳转新页面
  let text = router.resolve({name: 'Detail', query: {id: item.eId}})
  window.open(text.href, '_blank')
}

</script>

<style lang="less" scoped>
.search-container{
  display: flex;
  width:1100px ;
  height: 50px;
  line-height: 50px;
  margin-top: 20px;
  input{
    flex: 1;
    height: 50px;
    line-height: 50px;
    box-sizing: border-box;
    outline: none;
    margin-left: 40%;
    border-top-left-radius: 25px;
    border-bottom-left-radius: 25px;
    padding: 0 20px;
    transition: all .3s;
  }
  button{
    height: 50px;
    line-height: 50px;
    padding:0 30px;
    border: none;
    background-color: #4c4cc9;
    font-size:24px ;
    color: #fff;
    border-top-right-radius: 25px;
    border-bottom-right-radius: 25px;
  }
  input:focus{
    box-shadow: 0 0 5px #eee;
  }
}

.content {
  display: flex;
  flex-direction: row;
  width: 1100px;
  margin: 0 auto;
}

.content-left {
  width: 220px;
  margin-right: 20px;
}

.left-search-item {
  overflow: hidden;
  border-bottom: 1px solid #cedce4;
  margin-top: 24px;
  padding-bottom: 24px;
}

h4 {
  color: #4d4d4d;
  font-weight: 600;
  font-size: 16px;
  line-height: 24px;
  height: 24px;
}

.category-item {
  cursor: pointer;
  color: #333;
  margin: 12px 0 0;
  padding-left: 16px;
}

ul {
  margin: 0;
  padding: 0;
}

ul {
  list-style-type: none;
}

li {
  margin: 4px 0 0;
  display: list-item;
  text-align: -webkit-match-parent;
}

.child {
  color: #333;
  padding-left: 16px;
}

.child:hover {
  color: #4684e2;
}

.select {
  color: #4684e2;
}

.flex-view {
  -webkit-box-pack: justify;
  -ms-flex-pack: justify;
  //justify-content: space-between;
  display: flex;
}

.name {
  font-size: 14px;
}

.name:hover {
  color: #4684e2;
}

.count {
  font-size: 14px;
  color: #999;
}

.check-item {
  font-size: 0;
  height: 18px;
  line-height: 12px;
  margin: 12px 0 0;
  color: #333;
  cursor: pointer;
  -webkit-box-align: center;
  -ms-flex-align: center;
  align-items: center;
}

.check-item input {
  cursor: pointer;
}

.check-item label {
  font-size: 14px;
  margin-left: 12px;
  cursor: pointer;
  -webkit-box-flex: 1;
  -ms-flex: 1;
  flex: 1;
}

.tag-view {
  -ms-flex-wrap: wrap;
  flex-wrap: wrap;
  margin-top: 4px;
}

.tag-flex-view {
  display: -webkit-box;
  display: -ms-flexbox;
  display: flex;
}

.tag {
  background: #fff;
  border: 1px solid #a1adc6;
  -webkit-box-sizing: border-box;
  box-sizing: border-box;
  border-radius: 16px;
  height: 20px;
  line-height: 18px;
  padding: 0 8px;
  margin: 8px 8px 0 0;
  cursor: pointer;
  font-size: 12px;
  color: #152833;
}

.tag:hover {
  background: #4684e3;
  color: #fff;
  border: 1px solid #4684e3;
}

.tag-select {
  background: #4684e3;
  color: #fff;
  border: 1px solid #4684e3;
}

.content-right {
  -webkit-box-flex: 1;
  -ms-flex: 1;
  flex: 1;
  padding-top: 12px;

  .pc-search-view {
    margin: 0 0 24px;
    -webkit-box-align: center;
    -ms-flex-align: center;
    align-items: center;

    .search-icon {
      width: 20px;
      height: 20px;
      -webkit-box-flex: 0;
      -ms-flex: 0 0 20px;
      flex: 0 0 20px;
      margin-right: 16px;
    }

    input {
      outline: none;
      border: 0px;
      -webkit-box-flex: 1;
      -ms-flex: 1;
      flex: 1;
      border-bottom: 1px solid #cedce4;
      color: #152844;
      font-size: 14px;
      height: 22px;
      line-height: 22px;
      -ms-flex-item-align: end;
      align-self: flex-end;
      padding-bottom: 8px;
    }

    .clear-search-icon {
      position: relative;
      left: -20px;
      cursor: pointer;
    }

    button {
      outline: none;
      border: none;
      font-size: 14px;
      color: #fff;
      background: #288dda;
      border-radius: 32px;
      width: 88px;
      height: 32px;
      line-height: 32px;
      margin-left: 2px;
      cursor: pointer;
    }

    .float-count {
      color: #999;
      margin-left: 24px;
    }
  }

  .flex-view {
    display: flex;
  }

  .top-select-view {
    -webkit-box-pack: justify;
    -ms-flex-pack: justify;
    justify-content: space-between;
    -webkit-box-align: center;
    -ms-flex-align: center;
    align-items: center;
    height: 40px;
    line-height: 40px;

    .type-view {
      position: relative;
      font-weight: 400;
      font-size: 18px;
      color: #5f77a6;

      .type-tab {
        margin-right: 32px;
        cursor: pointer;
      }

      .type-tab-select {
        color: #152844;
        font-weight: 600;
        font-size: 20px;
      }

      .tab-underline {
        position: absolute;
        bottom: 0;
        //left: 22px;
        width: 16px;
        height: 4px;
        background: #4684e2;
        -webkit-transition: left .3s;
        transition: left .3s;
      }
    }

    .order-view {
      position: relative;
      color: #6c6c6c;
      font-size: 14px;

      .title {
        margin-right: 8px;
      }

      .tab {
        color: #999;
        margin-right: 20px;
        cursor: pointer;
      }

      .tab-select {
        color: #152844;
      }

      .tab-underline {
        position: absolute;
        bottom: 0;
        left: 84px;
        width: 16px;
        height: 4px;
        background: #4684e2;
        -webkit-transition: left .3s;
        transition: left .3s;
      }
    }

  }

  .pc-thing-list {
    -ms-flex-wrap: wrap;
    flex-wrap: wrap;
    gap: 24px;
    margin-top: 24px;

    .sub-li {
      background-color: #f6fbfb;
      height: 120px;
      overflow: hidden;
      transition: all .2s linear;
      display: block;
      width: 260px;
      font-size: 0;
      padding: 16px 20px;
      box-sizing: border-box;
      .job-info {
        padding: 16px 20px;
        box-sizing: border-box;
      }
      .sub-li-top {
        margin-bottom: 12px;
        display: flex;
        width: 100%;
        align-items: center;
        .name {
          color: #222;
          font-size: 16px;
          font-weight: 500;
          line-height: 22px;
          transition: all .2s linear;
          position: relative;
          max-width: 200px;
          margin-right: 8px;
          overflow: hidden;
          text-overflow: ellipsis;
          white-space: nowrap;
        }
        .salary {
          font-size: 16px;
          font-weight: 500;
          color: #fe574a;
          line-height: 22px;
          flex: none;
        }
      }
      .sub-li-info {
        display: flex;
        align-items: center;
        flex-wrap: wrap;
        height: 22px;
        overflow: hidden;
        flex: 1;
      }
      .job-text {
        white-space: normal;
        padding-right: 0;
        height: 22px;
        line-height: 22px;
        overflow: hidden;
        word-break: break-all;
        max-width: none;
        span {
          display: inline-block;
          height: 18px;
          font-size: 13px;
          font-weight: 400;
          color: #666;
          line-height: 18px;
          padding-right: 20px;
          border-radius: 4px;
          background: #f8f8f8;
        }
      }
    }


    .no-data {
      height: 200px;
      line-height: 200px;
      text-align: center;
      width: 100%;
      font-size: 16px;
      color: #152844;
    }
  }

  .page-view {
    width: 100%;
    text-align: center;
    margin-top: 48px;
  }
}

.a-price-symbol {
  top: -0.5em;
  font-size: 12px;
}

.a-price {
  color: #0F1111;
  font-size: 21px;
}

</style>