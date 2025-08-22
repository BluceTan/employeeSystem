import {defineStore} from "pinia";
import {ref} from 'vue'
export const useTabbarStore = defineStore("tabbar",()=>{
    //ref包装定义就是 state
    const isTabbarShow = ref(true)
    const isLoginShow =ref(false)
    const Tabbarchange = (value)=>{
        isTabbarShow.value=value
    }
    const Loginchange = (value)=>{
        isLoginShow.value=value
    }
    return{
        isTabbarShow,isLoginShow,Loginchange,Tabbarchange
    }
})
