<template>
  <div class="missing-list">
    <div class="card-container">
      <div class="table-operations">
        <el-button type="primary" @click="handleAdd">
          <el-icon><Plus /></el-icon>
          登记缺失物品
        </el-button>
        <el-select v-model="statusFilter" placeholder="状态筛选" clearable style="width: 150px" @change="loadData">
          <el-option label="待处理" value="待处理" />
          <el-option label="已采购" value="已采购" />
          <el-option label="已驳回" value="已驳回" />
        </el-select>
      </div>

      <el-table :data="tableData" v-loading="loading">
        <el-table-column type="index" label="#" width="60" />
        <el-table-column prop="itemName" label="物品名称" />
        <el-table-column prop="specifications" label="规格型号" />
        <el-table-column prop="purpose" label="用途说明" show-overflow-tooltip />
        <el-table-column prop="registerDate" label="登记日期" width="120" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <span :class="['tg-badge', getStatusClass(row.status)]">
              {{ row.status }}
            </span>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button link type="primary" @click="handleView(row)">
              详情
            </el-button>
            <el-button
              v-if="userStore.isAdmin() && row.status === '待处理'"
              link
              type="success"
              @click="handleProcess(row)"
            >
              处理
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination-container">
        <el-pagination
          v-model:current-page="pagination.page"
          :page-size="pagination.size"
          :total="pagination.total"
          layout="total, prev, pager, next"
        />
      </div>
    </div>

    <!-- 登记对话框 -->
    <el-dialog v-model="dialogVisible" title="登记缺失物品" width="600px">
      <el-form :model="form" label-width="100px">
        <el-form-item label="物品名称">
          <el-input v-model="form.itemName" placeholder="请输入物品名称" />
        </el-form-item>
        <el-form-item label="规格型号">
          <el-input v-model="form.specifications" placeholder="请输入规格型号" />
        </el-form-item>
        <el-form-item label="用途说明">
          <el-input v-model="form.purpose" type="textarea" :rows="3" placeholder="请说明用途" />
        </el-form-item>
        <el-form-item label="缺失原因">
          <el-input v-model="form.reason" type="textarea" :rows="3" placeholder="请说明缺失原因" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">提交</el-button>
      </template>
    </el-dialog>

    <!-- 处理对话框 -->
    <el-dialog v-model="processVisible" title="处理缺失物品" width="500px">
      <el-form :model="processForm" label-width="100px">
        <el-form-item label="处理结果">
          <el-radio-group v-model="processForm.status">
            <el-radio value="已采购">同意采购</el-radio>
            <el-radio value="已驳回">驳回</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="处理说明">
          <el-input v-model="processForm.remark" type="textarea" :rows="3" placeholder="请输入处理说明" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="processVisible = false">取消</el-button>
        <el-button type="primary" @click="submitProcess">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/stores/user'

const userStore = useUserStore()
const loading = ref(false)
const dialogVisible = ref(false)
const processVisible = ref(false)
const statusFilter = ref('')

const form = reactive({
  itemName: '',
  specifications: '',
  purpose: '',
  reason: ''
})

const processForm = reactive({
  status: '已采购',
  remark: ''
})

const tableData = ref([
  { id: 1, itemName: '万用表', specifications: 'UT61E', purpose: '电路测试', registerDate: '2025-10-01', status: '待处理' },
  { id: 2, itemName: '烙铁头', specifications: '900M-T-I', purpose: '焊接实验', registerDate: '2025-09-28', status: '已采购' },
  { id: 3, itemName: '示波器探头', specifications: 'P2220', purpose: '信号测量', registerDate: '2025-09-25', status: '已驳回' }
])

const pagination = reactive({
  page: 1,
  size: 10,
  total: 3
})

const getStatusClass = (status) => {
  const map = {
    '待处理': 'warning',
    '已采购': 'success',
    '已驳回': 'danger'
  }
  return map[status] || 'primary'
}

const handleAdd = () => {
  dialogVisible.value = true
}

const handleSubmit = () => {
  ElMessage.success('登记成功')
  dialogVisible.value = false
  loadData()
}

const handleProcess = (row) => {
  processVisible.value = true
}

const submitProcess = () => {
  ElMessage.success('处理成功')
  processVisible.value = false
  loadData()
}

const handleView = (row) => {
  ElMessage.info('详情功能开发中...')
}

const loadData = () => {
  loading.value = true
  setTimeout(() => {
    loading.value = false
  }, 300)
}

onMounted(() => {
  loadData()
})
</script>
