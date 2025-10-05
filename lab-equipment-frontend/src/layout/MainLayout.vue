<template>
  <div class="main-layout">
    <el-container>
      <!-- 侧边栏 -->
      <el-aside width="200px" class="sidebar">
        <div class="logo">
          <el-icon :size="24"><School /></el-icon>
          <span>设备管理系统</span>
        </div>
        <el-menu
          :default-active="activeMenu"
          router
          background-color="#304156"
          text-color="#bfcbd9"
          active-text-color="#409eff"
        >
          <el-menu-item index="/dashboard">
            <el-icon><DataAnalysis /></el-icon>
            <span>首页</span>
          </el-menu-item>
          <el-menu-item index="/equipment">
            <el-icon><Box /></el-icon>
            <span>设备管理</span>
          </el-menu-item>
          <el-menu-item index="/borrow">
            <el-icon><DocumentCopy /></el-icon>
            <span>借用管理</span>
          </el-menu-item>
          <el-menu-item index="/missing">
            <el-icon><Warning /></el-icon>
            <span>缺失物品</span>
          </el-menu-item>
          <el-menu-item v-if="userStore.isAdmin()" index="/user">
            <el-icon><User /></el-icon>
            <span>用户管理</span>
          </el-menu-item>
        </el-menu>
      </el-aside>

      <!-- 主体内容 -->
      <el-container>
        <!-- 顶部导航栏 -->
        <el-header class="header">
          <div class="header-left">
            <el-breadcrumb separator="/">
              <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
              <el-breadcrumb-item>{{ currentTitle }}</el-breadcrumb-item>
            </el-breadcrumb>
          </div>
          <div class="header-right">
            <el-dropdown @command="handleCommand">
              <span class="user-info">
                <el-avatar :size="32" :src="userStore.userInfo.avatar">
                  {{ userStore.userInfo.realName?.charAt(0) }}
                </el-avatar>
                <span class="username">{{ userStore.userInfo.realName }}</span>
              </span>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item command="profile">
                    <el-icon><User /></el-icon>
                    个人中心
                  </el-dropdown-item>
                  <el-dropdown-item divided command="logout">
                    <el-icon><SwitchButton /></el-icon>
                    退出登录
                  </el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>
        </el-header>

        <!-- 页面内容 -->
        <el-main class="main-content">
          <router-view />
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { ElMessage, ElMessageBox } from 'element-plus'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

// 当前激活的菜单
const activeMenu = computed(() => route.path)

// 当前页面标题
const currentTitle = computed(() => route.meta.title || '')

// 下拉菜单命令处理
const handleCommand = async (command) => {
  if (command === 'profile') {
    router.push('/profile')
  } else if (command === 'logout') {
    try {
      await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
      await userStore.userLogout()
      ElMessage.success('退出登录成功')
      router.push('/login')
    } catch (error) {
      // 取消退出
    }
  }
}
</script>

<style scoped lang="scss">
.main-layout {
  width: 100%;
  height: 100%;

  .el-container {
    height: 100%;
  }

  .sidebar {
    background: linear-gradient(180deg, #0088cc 0%, #006699 100%);
    height: 100%;
    box-shadow: 2px 0 8px rgba(0, 0, 0, 0.1);

    .logo {
      display: flex;
      align-items: center;
      justify-content: center;
      gap: 10px;
      height: 64px;
      color: #fff;
      font-size: 18px;
      font-weight: 600;
      border-bottom: 1px solid rgba(255, 255, 255, 0.1);
      letter-spacing: 0.5px;
    }

    :deep(.el-menu) {
      border-right: none;
      background-color: transparent;

      .el-menu-item {
        color: rgba(255, 255, 255, 0.85);
        transition: all 0.3s ease;
        margin: 4px 8px;
        border-radius: 8px;

        &:hover {
          background-color: rgba(255, 255, 255, 0.15) !important;
          color: #fff;
        }

        &.is-active {
          background-color: rgba(255, 255, 255, 0.2) !important;
          color: #fff;
          font-weight: 600;
        }

        .el-icon {
          font-size: 18px;
        }
      }
    }
  }

  .header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    background-color: #fff;
    box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
    z-index: 10;

    .header-left {
      flex: 1;
    }

    .header-right {
      .user-info {
        display: flex;
        align-items: center;
        gap: 10px;
        cursor: pointer;
        padding: 8px 16px;
        border-radius: 20px;
        transition: all 0.3s ease;

        &:hover {
          background-color: var(--tg-primary-light);
        }

        .username {
          font-size: 14px;
          color: var(--tg-text);
          font-weight: 500;
        }
      }
    }
  }

  .main-content {
    background-color: var(--tg-bg);
    padding: 24px;
    overflow-y: auto;
  }
}

/* Telegram 风格面包屑 */
:deep(.el-breadcrumb) {
  .el-breadcrumb__item {
    .el-breadcrumb__inner {
      color: var(--tg-text-light);
      font-weight: 500;
      transition: color 0.3s ease;

      &:hover {
        color: var(--tg-primary);
      }
    }

    &:last-child .el-breadcrumb__inner {
      color: var(--tg-text);
      font-weight: 600;
    }
  }
}
</style>

