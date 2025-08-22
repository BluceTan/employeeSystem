import {createRouter, createWebHistory} from 'vue-router'
import Register from '../view/register.vue'
import Home from '../view/job/Home.vue'
import addResume from "@/view/user/resume.vue"
import empBrochure from "@/view/user/empBrochure.vue";
import Index from '@/view/index.vue'
import Detail from "@/view/job/Detail.vue";
import Layout from "@/view/admin/Layout.vue";
import StudentManage from "@/view/admin/StudentManage.vue";
import EmpManage from "@/view/admin/EmpManage.vue";
import EmpBrManage from "@/view/admin/EmpBrManage.vue";
import ComplainManage from "@/view/admin/ComplainManage.vue";
import CommentManage from "@/view/admin/CommentManage.vue";
import ClassificationManage from "@/view/admin/ClassificationManage.vue";
import resumeManage from "@/view/user/ResumeManage.vue";
import avatar from "@/view/avatar.vue";
import video from "@/view/video.vue";
import videoselect from "@/view/videoselect.vue";
import start from "@/view/sassDemo/start.vue"
import music from "@/view/musicDemo/music.vue"
//原项目首页是Index startDemo是start
const routes = [{
    path:'/',
    component: music
    },
    {
        path:'/Home',
        component:Home
    },
    {
        path:'/Detail',
        name:'Detail',
        component:Detail
    },
    {
    path:'/Register',
    component:Register
    },
    {
        path:'/user/resume',
        component:addResume
    },
    {
        path:'/user/emp',
        component:empBrochure
    },
    {
        path:'/user/resumeManage',
        component:resumeManage
    },
    {
        path:'/user/avatar',
        component:avatar
    },
    {
        path:'/user/video',
        component:video
    },
    {
        path:'/user/videoselect',
        component:videoselect
    }
    , {
        path: '/admin', component: Layout,redirect:'/admin/manage', children: [
            { path: '/admin/manage', component:StudentManage},
            { path: '/admin/company', component:EmpManage},
            { path: '/admin/empBr', component:EmpBrManage},
            { path: '/admin/complain', component:ComplainManage},
            { path: '/admin/comment', component:CommentManage},
            { path: '/admin/classification', component:ClassificationManage}
        ]
    }
    ]

const router=createRouter({
    // 4. 内部提供了 history 模式的实现。为了简单起见，我们在这里使用 hash 模式。
    // history: createWebHashHistory(),  //hash #/film #/center
    //history /film /center
    history: createWebHistory(),
    routes, // `routes: routes` 的缩写
})

export default router