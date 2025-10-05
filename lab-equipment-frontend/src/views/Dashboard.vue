<template>
  <div class="dashboard">
    <!-- 欢迎卡片 -->
    <div class="welcome-card tg-card">
      <div class="welcome-content">
        <div class="welcome-text">
          <h2>欢迎回来，{{ userStore.userInfo.realName }} 👋</h2>
          <p>今天是 {{ currentDate }}，{{ greeting }}</p>
        </div>
        <div class="welcome-icon">
          <el-icon :size="80" color="#0088cc"><TrendCharts /></el-icon>
        </div>
      </div>
    </div>

    <!-- 统计卡片 -->
    <el-row :gutter="20" class="stats-row">
      <el-col :xs="24" :sm="12" :md="6">
        <div class="stat-card">
          <el-icon :size="32"><Box /></el-icon>
          <div class="stat-value">{{ stats.totalEquipment }}</div>
          <div class="stat-label">设备总数</div>
        </div>
      </el-col>
      <el-col :xs="24" :sm="12" :md="6">
        <div class="stat-card" style="background: linear-gradient(135deg, #4caf50 0%, #66bb6a 100%)">
          <el-icon :size="32"><CircleCheck /></el-icon>
          <div class="stat-value">{{ stats.availableEquipment }}</div>
          <div class="stat-label">可用设备</div>
        </div>
      </el-col>
      <el-col :xs="24" :sm="12" :md="6">
        <div class="stat-card" style="background: linear-gradient(135deg, #ff9800 0%, #ffa726 100%)">
          <el-icon :size="32"><DocumentCopy /></el-icon>
          <div class="stat-value">{{ stats.borrowing }}</div>
          <div class="stat-label">借用中</div>
        </div>
      </el-col>
      <el-col :xs="24" :sm="12" :md="6">
        <div class="stat-card" style="background: linear-gradient(135deg, #f44336 0%, #e57373 100%)">
          <el-icon :size="32"><Warning /></el-icon>
          <div class="stat-value">{{ stats.missing }}</div>
          <div class="stat-label">缺失物品</div>
        </div>
      </el-col>
    </el-row>

    <!-- 快捷操作 -->
    <div class="card-container">
      <h3><el-icon><Lightning /></el-icon> 快捷操作</h3>
      <el-row :gutter="16">
        <el-col :xs="12" :sm="8" :md="6" v-for="action in quickActions" :key="action.name">
          <div class="action-card" @click="handleAction(action.path)">
            <el-icon :size="32" :color="action.color">
              <component :is="action.icon" />
            </el-icon>
            <div class="action-name">{{ action.name }}</div>
          </div>
        </el-col>
      </el-row>
    </div>

    <!-- 最近动态 -->
    <el-row :gutter="20">
      <el-col :xs="24" :md="12">
        <div class="card-container">
          <h3><el-icon><Clock /></el-icon> 最近借用</h3>
          <el-timeline>
            <el-timeline-item
              v-for="item in recentBorrows"
              :key="item.id"
              :timestamp="item.time"
              placement="top"
              :color="item.color"
            >
              <div class="timeline-content">
                <strong>{{ item.user }}</strong> {{ item.action }}
                <span class="timeline-equipment">{{ item.equipment }}</span>
              </div>
            </el-timeline-item>
          </el-timeline>
          <div v-if="recentBorrows.length === 0" class="empty-state">
            <el-icon class="empty-icon"><DocumentCopy /></el-icon>
            <p class="empty-text">暂无借用记录</p>
          </div>
        </div>
      </el-col>

      <el-col :xs="24" :md="12">
        <div class="card-container">
          <h3><el-icon><Notification /></el-icon> 系统通知</h3>
          <div class="notice-list">
            <div v-for="notice in notices" :key="notice.id" class="notice-item">
              <el-icon :color="notice.color"><InfoFilled /></el-icon>
              <div class="notice-content">
                <div class="notice-title">{{ notice.title }}</div>
                <div class="notice-time">{{ notice.time }}</div>
              </div>
            </div>
          </div>
          <div v-if="notices.length === 0" class="empty-state">
            <el-icon class="empty-icon"><Bell /></el-icon>
            <p class="empty-text">暂无新通知</p>
          </div>
        </div>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'

const router = useRouter()
const userStore = useUserStore()

// 当前日期和问候语
const currentDate = computed(() => {
  const date = new Date()
  return date.toLocaleDateString('zh-CN', {
    year: 'numeric',
    month: 'long',
    day: 'numeric',
    weekday: 'long'
  })
})

const greeting = computed(() => {
  const hour = new Date().getHours()
  if (hour < 12) return '早上好！'
  if (hour < 18) return '下午好！'
  return '晚上好！'
})

// 统计数据
const stats = ref({
  totalEquipment: 156,
  availableEquipment: 123,
  borrowing: 28,
  missing: 5
})

// 快捷操作
const quickActions = [
  { name: '浏览设备', icon: 'Box', color: '#0088cc', path: '/equipment' },
  { name: '借用申请', icon: 'DocumentAdd', color: '#4caf50', path: '/borrow' },
  { name: '缺失登记', icon: 'Warning', color: '#ff9800', path: '/missing' },
  { name: '个人中心', icon: 'User', color: '#9c27b0', path: '/profile' }
]

// 最近借用记录
const recentBorrows = ref([
  {
    id: 1,
    user: '张三',
    action: '借用了',
    equipment: '示波器 DS1054Z',
    time: '2小时前',
    color: '#0088cc'
  },
  {
    id: 2,
    user: '李四',
    action: '归还了',
    equipment: '笔记本电脑 ThinkPad X1',
    time: '5小时前',
    color: '#4caf50'
  },
  {
    id: 3,
    user: '王五',
    action: '借用了',
    equipment: '投影仪 EB-C760X',
    time: '1天前',
    color: '#0088cc'
  }
])

// 系统通知
const notices = ref([
  {
    id: 1,
    title: '新设备已入库：高性能计算机 x5台',
    time: '30分钟前',
    color: '#0088cc'
  },
  {
    id: 2,
    title: '提醒：您有1台设备即将到期，请及时归还',
    time: '2小时前',
    color: '#ff9800'
  },
  {
    id: 3,
    title: '系统维护通知：将于本周日22:00进行系统维护',
    time: '1天前',
    color: '#7f8c8d'
  }
])

// 处理快捷操作
const handleAction = (path) => {
  router.push(path)
}
</script>

<style scoped lang="scss">
.dashboard {
  .welcome-card {
    margin-bottom: 24px;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
    color: #fff;

    .welcome-content {
      display: flex;
      justify-content: space-between;
      align-items: center;

      .welcome-text {
        h2 {
          font-size: 28px;
          font-weight: 700;
          margin-bottom: 12px;
        }

        p {
          font-size: 16px;
          opacity: 0.9;
        }
      }

      .welcome-icon {
        opacity: 0.3;
      }
    }
  }

  .stats-row {
    margin-bottom: 24px;

    .el-col {
      margin-bottom: 16px;
    }
  }

  .action-card {
    background: var(--tg-card-bg);
    border-radius: var(--tg-radius);
    padding: 24px;
    text-align: center;
    cursor: pointer;
    box-shadow: var(--tg-shadow);
    transition: all 0.3s ease;

    &:hover {
      transform: translateY(-4px);
      box-shadow: var(--tg-shadow-hover);
    }

    .el-icon {
      margin-bottom: 12px;
    }

    .action-name {
      font-size: 14px;
      font-weight: 500;
      color: var(--tg-text);
    }
  }

  .timeline-content {
    .timeline-equipment {
      color: var(--tg-primary);
      font-weight: 500;
      margin-left: 8px;
    }
  }

  .notice-list {
    .notice-item {
      display: flex;
      align-items: flex-start;
      gap: 12px;
      padding: 16px;
      border-radius: var(--tg-radius-small);
      margin-bottom: 12px;
      background: var(--tg-bg);
      transition: all 0.3s ease;
      cursor: pointer;

      &:hover {
        background: var(--tg-primary-light);
      }

      .notice-content {
        flex: 1;

        .notice-title {
          font-size: 14px;
          color: var(--tg-text);
          margin-bottom: 4px;
        }

        .notice-time {
          font-size: 12px;
          color: var(--tg-text-light);
        }
      }
    }
  }

  h3 {
    display: flex;
    align-items: center;
    gap: 8px;
  }
}
</style>
