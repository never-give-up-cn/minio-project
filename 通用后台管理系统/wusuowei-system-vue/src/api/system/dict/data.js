import request from '@/utils/request'

const BASE_URL = 'system/dict/data'

// 查询字典数据列表
export function listData(query) {
  return request({
    url: `${BASE_URL}/list`,
    method: 'get',
    params: query
  })
}

// 查询字典数据详细
export function getData(dictCode) {
  return request({
    url: `${BASE_URL}/` + dictCode,
    method: 'get'
  })
}

// 根据字典类型查询字典数据信息
export function getDicts(dictType) {
  return request({
    url: `${BASE_URL}/type/` + dictType,
    method: 'get'
  })
}

// 新增字典数据
export function addData(data) {
  return request({
    url: `${BASE_URL}`,
    method: 'post',
    data: data
  })
}

// 修改字典数据
export function updateData(data) {
  return request({
    url: `${BASE_URL}`,
    method: 'put',
    data: data
  })
}

// 删除字典数据
export function delData(dictCode) {
  return request({
    url: `${BASE_URL}/` + dictCode,
    method: 'delete'
  })
}
