import request from '@/utils/request'
import qs from "qs";
const BASE_URL = 'auth/user'

// 新增或更新用户
export function saveUser(data) {
    return request({
        url: `${BASE_URL}`,
        method: 'post',
        data
    })
};

// 获取用户分页
export function getUsersPage(data) {
    return request({
        url: `${BASE_URL}/page?`+qs.stringify(data),
        method: 'get',
    })
};

// 根据用户id删除用户
export function delUserById(data){
    return request({
        url: `${BASE_URL}/`+data,
        method: 'delete',
    })
}

// 批量删除用户
export function delUsersByIds(data){
    return request({
        url: `${BASE_URL}/del/batch`,
        method: 'delete',
        data
    })
}
// 根据用户名返回用户
export function getUserByName(data){
    return request({
        url: `${BASE_URL}/username/${data}`,
        method: 'get',
    })
}

// 修改密码
export function editPassword(data){
    return request({
        url: `${BASE_URL}/password/`,
        method: 'post',
        data
    })
}
