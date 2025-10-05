import request from '@/utils/request'

/**
 * 获取借用记录列表（分页）
 */
export function getBorrowList(params) {
  return request({
    url: '/borrow/list',
    method: 'get',
    params
  })
}

/**
 * 获取借用记录详情
 */
export function getBorrowById(id) {
  return request({
    url: `/borrow/${id}`,
    method: 'get'
  })
}

/**
 * 创建借用申请
 */
export function createBorrowRequest(data) {
  return request({
    url: '/borrow/create',
    method: 'post',
    data
  })
}

/**
 * 审批借用申请
 */
export function approveBorrowRequest(data) {
  return request({
    url: '/borrow/approve',
    method: 'put',
    data
  })
}

/**
 * 设备归还
 */
export function returnEquipment(data) {
  return request({
    url: '/borrow/return',
    method: 'put',
    data
  })
}

/**
 * 删除借用记录
 */
export function deleteBorrowRecord(id) {
  return request({
    url: `/borrow/delete/${id}`,
    method: 'delete'
  })
}

