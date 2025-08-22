<template>
  <div>
    <Tabbar v-show="store.isTabbarShow"/>
    <Home/>
  </div>
</template>
<script setup>
import Tabbar from "./user/Tabbar.vue";
import Home from '../view/job/Home.vue'
import {useTabbarStore} from '../store/TabbarStore.js'
const store = useTabbarStore();

</script>