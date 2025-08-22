//导入request.js请求工具
import request from '../utils/request.js'

//提供调用注册接口的函数
export const EmpBrInsertService = (form)=>{

    //借助于UrlSearchParams完成传递
    return request.post('/empBr/insert',form
        ,{headers:{
        "Content-Type":'application/json'
        }});
}

export const EmpBrUpdateService = (form)=>{
    return request.post('/empBr/update',form
        ,{headers:{
                "Content-Type":'application/json'
            }});
}

export const EmpBrSelectService = ()=>{
    //借助于UrlSearchParams完成传递
    return request.post('/empBr/find');
}

export const EmpBrFindIdService = (eid)=>{
    const params = new URLSearchParams();
    params.append('eId', eid);
    //借助于UrlSearchParams完成传递
    return request.post('/empBr/findId',params);
}

export const EmpBrFindClassService = (id)=>{
    const params = new URLSearchParams();
    params.append('classification', id);
    //借助于UrlSearchParams完成传递
    return request.post('/empBr/findClass',params);
}

export const EmpBrFindNameService = (name)=>{
    const params = new URLSearchParams();
    params.append('name', name);
    //借助于UrlSearchParams完成传递
    return request.post('/empBr/findName',params);
}

export const deleteEmpBrNameService = (name)=>{
    const params = new URLSearchParams();
    params.append('name', name);
    //借助于UrlSearchParams完成传递
    return request.post('/empBr/deleteName',params);
}