//导入request.js请求工具
import request from '../utils/request.js'

//提供调用注册接口的函数
export const jobTypeInsertService = (form)=>{

    //借助于UrlSearchParams完成传递
    return request.post('/jobType/insert',form
        ,{headers:{
        "Content-Type":'application/json'
        }});
}

export const jobTypeSelectService = ()=>{
    //借助于UrlSearchParams完成传递
    return request.post('/jobType/find');
}

export const ClassificationDeleteService = (id)=>{
    const params = new URLSearchParams();
    params.append('id', id);
    //借助于UrlSearchParams完成传递
    return request.post('/jobType/delete',params);
}