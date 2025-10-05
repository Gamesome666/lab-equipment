import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/',
    component: () => import('@/layout/MainLayout.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/Dashboard.vue'),
        meta: { title: '首页', requiresAuth: true }
      },
      {
        path: 'equipment',
        name: 'Equipment',
        component: () => import('@/views/Equipment/EquipmentList.vue'),
        meta: { title: '设备管理', requiresAuth: true }
      },
      {
        path: 'borrow',
        name: 'Borrow',
        component: () => import('@/views/Borrow/BorrowList.vue'),
        meta: { title: '借用管理', requiresAuth: true }
      },
      {
        path: 'missing',
        name: 'Missing',
        component: () => import('@/views/Missing/MissingList.vue'),
        meta: { title: '缺失物品', requiresAuth: true }
      },
      {
        path: 'user',
        name: 'User',
        component: () => import('@/views/User/UserList.vue'),
        meta: { title: '用户管理', requiresAuth: true, requiresAdmin: true }
      },
      {
        path: 'profile',
        name: 'Profile',
        component: () => import('@/views/Profile.vue'),
        meta: { title: '个人中心', requiresAuth: true }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫
router.beforeEach((to, from, next) => {
  const userStore = useUserStore()
  
  // 设置页面标题
  document.title = to.meta.title ? `${to.meta.title} - 实验室设备管理系统` : '实验室设备管理系统'
  
  // 需要登录的页面
  if (to.meta.requiresAuth && !userStore.token) {
    next('/login')
    return
  }
  
  // 需要管理员权限的页面
  if (to.meta.requiresAdmin && !userStore.isAdmin()) {
    next('/')
    return
  }
  
  // 已登录用户访问登录页，跳转到首页
  if (to.path === '/login' && userStore.token) {
    next('/')
    return
  }
  
  next()
})

export default router

