import request from '@/utils/request'

/**
 * 获取缺失物品列表（分页）
 */
export function getMissingItemList(params) {
  return request({
    url: '/missing/list',
    method: 'get',
    params
  })
}

/**
 * 获取缺失物品详情
 */
export function getMissingItemById(id) {
  return request({
    url: `/missing/${id}`,
    method: 'get'
  })
}

/**
 * 添加缺失物品记录
 */
export function addMissingItem(data) {
  return request({
    url: '/missing/add',
    method: 'post',
    data
  })
}

/**
 * 处理缺失物品
 */
export function handleMissingItem(data) {
  return request({
    url: '/missing/handle',
    method: 'put',
    data
  })
}

/**
 * 删除缺失物品记录
 */
export function deleteMissingItem(id) {
  return request({
    url: `/missing/delete/${id}`,
    method: 'delete'
  })
}

