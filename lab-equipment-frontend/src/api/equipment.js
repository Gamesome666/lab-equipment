import request from '@/utils/request'

/**
 * 获取设备列表（分页）
 */
export function getEquipmentList(params) {
  return request({
    url: '/equipment/list',
    method: 'get',
    params
  })
}

/**
 * 获取设备详情
 */
export function getEquipmentById(id) {
  return request({
    url: `/equipment/${id}`,
    method: 'get'
  })
}

/**
 * 根据设备编号获取设备详情
 */
export function getEquipmentByCode(code) {
  return request({
    url: `/equipment/code/${code}`,
    method: 'get'
  })
}

/**
 * 添加设备
 */
export function addEquipment(data) {
  return request({
    url: '/equipment/add',
    method: 'post',
    data
  })
}

/**
 * 更新设备信息
 */
export function updateEquipment(data) {
  return request({
    url: '/equipment/update',
    method: 'put',
    data
  })
}

/**
 * 删除设备
 */
export function deleteEquipment(id) {
  return request({
    url: `/equipment/delete/${id}`,
    method: 'delete'
  })
}

/**
 * 更新设备状态
 */
export function updateEquipmentStatus(id, status) {
  return request({
    url: `/equipment/updateStatus/${id}/${status}`,
    method: 'put'
  })
}

