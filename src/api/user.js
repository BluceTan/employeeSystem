//导入request.js请求工具
import request from '../utils/request.js'

//提供调用注册接口的函数
export const userRegisterService = (form)=>{
    //借助于UrlSearchParams完成传递
    const params = new URLSearchParams()
    for(let key in form){
        params.append(key,form[key]);
    }
    return request.post('/user/register',params);
}

//提供调用登录接口的函数
export const userLoginService = (form)=>{
    const params = new URLSearchParams();
    for(let key in form){
        params.append(key,form[key])
    }
    console.log(params)
    return request.post('/user/login',params)
}

export const studentAll = () =>{
    return request.get('/user/findStudent')
}

export const employerAll = () =>{
    return request.get('/user/findEmployer')
}

export const deleteStu = (id)=>{
    const params = new URLSearchParams();
    params.append('id', id);
    //借助于UrlSearchParams完成传递
    return request.post('/user/deleteStudent',params);
}

export const deleteEmp = (name)=>{
    const params = new URLSearchParams();
    params.append('name', name);
    //借助于UrlSearchParams完成传递
    return request.post('/user/deleteEmployer',params);
}

//获取用户详细信息
export const userInfoService = ()=>{
    return request.get('/user/userInfo')
}

//修改个人信息
export const userInfoUpdateService = (userInfoData)=>{
   return request.put('/user/update',userInfoData)
}

//修改头像
export const userAvatarUpdateService = (avatarUrl)=>{
    const params = new URLSearchParams();
    params.append('avatarUrl',avatarUrl)
    return request.patch('/user/updateAvatar',params)
}