//导入request.js请求工具
import request from '../utils/request.js'

//提供调用注册接口的函数
export const CommentInsertService = (form)=>{

    //借助于UrlSearchParams完成传递
    return request.post('/comment/insert',form
        ,{headers:{
        "Content-Type":'application/json'
        }});
}

export const CommentUpdateService = (id)=>{
    const params = new URLSearchParams();
    params.append('Id', id);
    return request.post('/comment/update',params)
}

export const CommentSelectService = ()=>{
    //借助于UrlSearchParams完成传递
    return request.get('/comment/findAll');
}

export const CommentFindIdService = (eid)=>{
    const params = new URLSearchParams();
    params.append('eId', eid);
    //借助于UrlSearchParams完成传递
    return request.post('/comment/find',params);
}

export const deleteCom = (id)=>{
    const params = new URLSearchParams();
    params.append('id', id);
    //借助于UrlSearchParams完成传递
    return request.post('/comment/delete',params);
}