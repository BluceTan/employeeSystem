import {defineStore} from 'pinia'

export const useResumeStore = defineStore('resume', {
    state: () => ({
        resume: {
            sId: '',
            name: '',
            sex: '',
            education: '',
            experience: ''
        }
    }),
    actions: {
        setResume(newResume) {
            // 返回一个包含更新后 resume 的新状态
            this.resume = { ...this.resume, ...newResume };
        },
        setSId(newSId) {
            // 直接更新 resume 的 sId 属性
            this.resume.sId = newSId;
        }
    },
    // ... 其他选项，如 persist
    persist: true
});