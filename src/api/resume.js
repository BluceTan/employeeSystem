//导入request.js请求工具
import request from '../utils/request.js'

//提供调用注册接口的函数
export const ResumeInsertService = (form)=>{
    const params = new URLSearchParams();
    for(let key in form){
        params.append(key,form[key])
    }
    //借助于UrlSearchParams完成传递
    return request.post('/resume/insert',params);
}

export const ResumeUpdateService = (form)=>{
    const params = new URLSearchParams();
    for(let key in form){
        params.append(key,form[key])
    }
    //借助于UrlSearchParams完成传递
    return request.post('/resume/update',params);
}

export const ResumeSelectService = (id)=>{
    //借助于UrlSearchParams完成传递
    const params = new URLSearchParams();
    params.append('sId', id);
    return request.post('/resume/find',params);
}