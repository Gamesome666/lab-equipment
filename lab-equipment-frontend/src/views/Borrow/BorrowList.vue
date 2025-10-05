<template>
  <div class="borrow-list">
    <el-tabs v-model="activeTab" class="tg-tabs">
      <el-tab-pane label="我的借用" name="my">
        <div class="card-container">
          <div class="table-operations">
            <el-button type="primary" @click="handleBorrow">
              <el-icon><Plus /></el-icon>
              借用申请
            </el-button>
          </div>
          
          <el-table :data="myBorrows" v-loading="loading">
            <el-table-column type="index" label="#" width="60" />
            <el-table-column prop="equipmentName" label="设备名称" />
            <el-table-column prop="borrowDate" label="借用日期" width="120" />
            <el-table-column prop="returnDate" label="归还日期" width="120" />
            <el-table-column prop="status" label="状态" width="100">
              <template #default="{ row }">
                <span :class="['tg-badge', getStatusClass(row.status)]">
                  {{ row.status }}
                </span>
              </template>
            </el-table-column>
            <el-table-column label="操作" width="150">
              <template #default="{ row }">
                <el-button link type="primary" @click="handleViewDetail(row)">详情</el-button>
                <el-button
                  v-if="row.status === '已借出'"
                  link
                  type="success"
                  @click="handleReturn(row)"
                >
                  归还
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-tab-pane>

      <el-tab-pane v-if="userStore.isAdmin()" label="审批管理" name="approve">
        <div class="card-container">
          <el-table :data="approveList" v-loading="loading">
            <el-table-column type="index" label="#" width="60" />
            <el-table-column prop="borrower" label="借用人" width="100" />
            <el-table-column prop="equipmentName" label="设备名称" />
            <el-table-column prop="reason" label="借用原因" show-overflow-tooltip />
            <el-table-column prop="duration" label="借用天数" width="100" />
            <el-table-column prop="status" label="状态" width="100">
              <template #default="{ row }">
                <span :class="['tg-badge', getStatusClass(row.status)]">
                  {{ row.status }}
                </span>
              </template>
            </el-table-column>
            <el-table-column label="操作" width="180">
              <template #default="{ row }">
                <el-button
                  v-if="row.status === '待审批'"
                  link
                  type="success"
                  @click="handleApprove(row, 'approve')"
                >
                  通过
                </el-button>
                <el-button
                  v-if="row.status === '待审批'"
                  link
                  type="danger"
                  @click="handleApprove(row, 'reject')"
                >
                  拒绝
                </el-button>
                <el-button link type="primary" @click="handleViewDetail(row)">
                  详情
                </el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-tab-pane>
    </el-tabs>

    <!-- 借用申请对话框 -->
    <el-dialog v-model="borrowVisible" title="借用申请" width="500px">
      <el-form :model="borrowForm" label-width="100px">
        <el-form-item label="选择设备">
          <el-select v-model="borrowForm.equipmentId" placeholder="请选择设备" style="width: 100%">
            <el-option label="示波器 DS1054Z" :value="1" />
            <el-option label="笔记本电脑 ThinkPad X1" :value="2" />
            <el-option label="投影仪 EB-C760X" :value="3" />
          </el-select>
        </el-form-item>
        <el-form-item label="借用天数">
          <el-input-number v-model="borrowForm.duration" :min="1" :max="30" />
        </el-form-item>
        <el-form-item label="借用原因">
          <el-input v-model="borrowForm.reason" type="textarea" :rows="3" placeholder="请输入借用原因" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="borrowVisible = false">取消</el-button>
        <el-button type="primary" @click="submitBorrow">提交</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useUserStore } from '@/stores/user'

const userStore = useUserStore()
const activeTab = ref('my')
const loading = ref(false)
const borrowVisible = ref(false)

const borrowForm = reactive({
  equipmentId: null,
  duration: 7,
  reason: ''
})

const myBorrows = ref([
  { id: 1, equipmentName: '示波器 DS1054Z', borrowDate: '2025-10-01', returnDate: '2025-10-08', status: '已借出' },
  { id: 2, equipmentName: '投影仪 EB-C760X', borrowDate: '2025-09-20', returnDate: '2025-09-27', status: '已归还' }
])

const approveList = ref([
  { id: 1, borrower: '张三', equipmentName: '笔记本电脑', reason: '课程设计需要', duration: 7, status: '待审批' },
  { id: 2, borrower: '李四', equipmentName: '示波器', reason: '实验项目', duration: 3, status: '已批准' }
])

const getStatusClass = (status) => {
  const map = {
    '待审批': 'warning',
    '已批准': 'success',
    '已拒绝': 'danger',
    '已借出': 'primary',
    '已归还': 'success'
  }
  return map[status] || 'primary'
}

const handleBorrow = () => {
  borrowVisible.value = true
}

const submitBorrow = () => {
  ElMessage.success('借用申请提交成功，请等待审批')
  borrowVisible.value = false
}

const handleReturn = async (row) => {
  await ElMessageBox.confirm('确认归还此设备吗？', '提示')
  ElMessage.success('归还成功')
}

const handleApprove = async (row, action) => {
  const text = action === 'approve' ? '通过' : '拒绝'
  await ElMessageBox.confirm(`确认${text}此借用申请吗？`, '提示')
  ElMessage.success(`${text}成功`)
}

const handleViewDetail = (row) => {
  ElMessage.info('详情功能开发中...')
}

onMounted(() => {
  loading.value = true
  setTimeout(() => {
    loading.value = false
  }, 300)
})
</script>

<style scoped lang="scss">
.borrow-list {
  :deep(.el-tabs__nav-wrap) {
    background: var(--tg-card-bg);
    padding: 0 20px;
    border-radius: var(--tg-radius) var(--tg-radius) 0 0;
  }
}
</style>
