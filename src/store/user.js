import {defineStore} from 'pinia'

export const useUserStore = defineStore('stu', {
    state: () => ({
        sId: '', // 初始状态
        eName:''
    }),
    actions: {
        setStu(newUser) {
            // 假设newUser是从API获取的响应对象，我们需要从中提取id
            if (newUser && newUser.data) {
                this.sId = newUser.data.id; // 设置sId为newUser.data.id
            }
        },
        setEn(newUser) {
            // 假设newUser是从API获取的响应对象，我们需要从中提取id
            if (newUser && newUser.data) {
                this.eName = newUser.data.name; // 设置sId为newUser.data.id
            }
        },
    },
});