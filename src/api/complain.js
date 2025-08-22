//导入request.js请求工具
import request from '../utils/request.js'

//提供调用注册接口的函数
export const ComplainInsertService = (form)=>{
    const params = new URLSearchParams();
    for(let key in form){
        params.append(key,form[key])
    }
    //借助于UrlSearchParams完成传递
    return request.post('/complain/insert',params);
}

export const ComplainDeleteService = (id)=>{
    const params = new URLSearchParams();
    params.append('id', id);
    //借助于UrlSearchParams完成传递
    return request.post('/complain/delete',params);
}

export const ComplainSelectService = ()=>{
    return request.get('/complain/find');
}

export const ComplainFindName = (name)=>{
    const params = new URLSearchParams();
    params.append('name', name);
    //借助于UrlSearchParams完成传递
    return request.post('/complain/findName',params);
}