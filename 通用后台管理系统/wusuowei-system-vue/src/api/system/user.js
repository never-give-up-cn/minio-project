import request from '@/utils/request'
import qs from "qs";
let BASE_URL = 'system'

// 新增或更新用户
export function saveUser(data) {
    return request({
        url: `${BASE_URL}/user`,
        method: 'post',
        data
    })
};

// 获取菜单分页
export function getUsersPage(data) {
    return request({
        url: `${BASE_URL}/user/page?`+qs.stringify(data),
        method: 'get',
    })
};

// 根据用户id删除用户
export function delUserById(data){
    return request({
        url: `${BASE_URL}/user/`+data,
        method: 'delete',
    })
}

// 批量删除用户
export function delUsersByIds(data){
    return request({
        url: `${BASE_URL}/user/del/batch`,
        method: 'delete',
        data
    })
}
// 根据用户名返回用户
export function getUserByName(data){
    return request({
        url: `${BASE_URL}/user/username/${data}`,
        method: 'get',
    })
}

// 修改密码
export function editPassword(data){
    return request({
        url: `${BASE_URL}/user/password/`,
        method: 'post',
        data
    })
}
