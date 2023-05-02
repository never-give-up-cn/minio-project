import request from '@/utils/request'
let BASE_URL = 'system'

// 新增或更新菜单
export function saveMenu(data) {
    return request({
        url: `${BASE_URL}/menu`,
        method: 'post',
        data
    })
};

// 获取菜单分页
export function getMenus(data) {
    return request({
        url: `${BASE_URL}/menu`,
        method: 'get',
        params:{
            name:data
        }
    })
};

// 请求图标的数据
export function getMenusIcon() {
    return request({
        url: `${BASE_URL}/menu/icons`,
        method: 'get',
    })
};

export function delMenuById(data){
    return request({
        url: `${BASE_URL}/menu/`+data,
        method: 'delete',
    })
}

// 批量删除菜单
export function delMenusByIds(data){
    return request({
        url: `${BASE_URL}/menu/del/batch`,
        method: 'delete',
        data
    })
}

// 获取全部菜单
export function getAllMenusId() {
    return request({
        url: `${BASE_URL}/menu/ids`,
        method: 'get',
    })
};


