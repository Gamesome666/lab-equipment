import { defineStore } from 'pinia'
import { ref } from 'vue'
import { login, logout } from '@/api/auth'

export const useUserStore = defineStore('user', () => {
  const token = ref(localStorage.getItem('token') || '')
  const userInfo = ref(JSON.parse(localStorage.getItem('userInfo') || '{}'))

  // 登录
  const userLogin = async (loginForm) => {
    const res = await login(loginForm)
    // 后端返回的是用户对象，使用用户ID作为token
    token.value = res.data.id ? String(res.data.id) : ''
    userInfo.value = res.data
    
    // 保存到localStorage
    localStorage.setItem('token', token.value)
    localStorage.setItem('userInfo', JSON.stringify(userInfo.value))
    
    return res
  }

  // 退出登录
  const userLogout = async () => {
    try {
      await logout()
    } catch (error) {
      console.error('退出登录失败:', error)
    } finally {
      token.value = ''
      userInfo.value = {}
      localStorage.removeItem('token')
      localStorage.removeItem('userInfo')
    }
  }

  // 判断是否为管理员
  const isAdmin = () => {
    // roleId: 1-管理员, 2-借用人
    return userInfo.value?.roleId === 1
  }

  return {
    token,
    userInfo,
    userLogin,
    userLogout,
    isAdmin
  }
})

