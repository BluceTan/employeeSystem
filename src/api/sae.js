import request from "@/utils/request.js";

export const SAEService = (form)=>{
    const params = new URLSearchParams();
    for(let key in form){
        params.append(key,form[key])
    }
    //借助于UrlSearchParams完成传递
    return request.post('/sae/insert',params);
}

export const SAEfind = (id)=>{
    //借助于UrlSearchParams完成传递
    const params = new URLSearchParams();
    params.append('id', id);
    return request.post('/sae/find',params);
}

export const SAEupdate = (id)=>{
    //借助于UrlSearchParams完成传递
    const params = new URLSearchParams();
    params.append('id', id);
    return request.post('/sae/update',params);
}

export const SAEdelete = (id)=>{
    //借助于UrlSearchParams完成传递
    const params = new URLSearchParams();
    params.append('id', id);
    return request.post('/sae/delete',params);
}