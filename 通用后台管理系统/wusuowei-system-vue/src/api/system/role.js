import request from '@/utils/request'
import qs from "qs";

const BASE_URL = 'auth'

// 新增或更新角色
export function saveRole(data) {
    return request({
        url: `${BASE_URL}/role`,
        method: 'post',
        data
    })
};

// 获取角色分页
export function getAllRoles() {
    return request({
        url: `${BASE_URL}/role`,
        method: 'get',
    })
};

// 获取角色分页
export function getRolesPage(data) {
    return request({
        url: `${BASE_URL}/role/page?`+qs.stringify(data),
        method: 'get',
    })
};

export function delRoleById(data) {
    return request({
        url: `${BASE_URL}/role/` + data,
        method: 'delete',
    })
}

// 批量删除角色
export function delRolesByIds(data) {
    return request({
        url: `${BASE_URL}/role/del/batch`,
        method: 'delete',
        data
    })
}


// 绑定角色和菜单关系
export function saveRoleAndMenu(roleId, menusIds) {
    return request({
        url: `${BASE_URL}/role/roleMenu/${roleId}`,
        method: 'post',
        data:menusIds
    })
}

// 根据角色获取菜单
export function getMenusByRoleId(data) {
    return request({
        url: `${BASE_URL}/role/roleMenu/${data}`,
        method: 'get',
    })
}
