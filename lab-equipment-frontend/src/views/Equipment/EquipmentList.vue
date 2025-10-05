<template>
  <div class="equipment-list">
    <!-- 搜索和操作栏 -->
    <div class="card-container">
      <div class="table-operations">
        <div class="left-actions">
          <el-input
            v-model="searchForm.keyword"
            placeholder="搜索设备名称或编号..."
            clearable
            style="width: 300px"
            @keyup.enter="handleSearch"
          >
            <template #prefix>
              <el-icon><Search /></el-icon>
            </template>
          </el-input>
          <el-select
            v-model="searchForm.status"
            placeholder="设备状态"
            clearable
            style="width: 150px"
          >
            <el-option label="在库" :value="1" />
            <el-option label="借出" :value="2" />
            <el-option label="维修中" :value="3" />
            <el-option label="已报废" :value="4" />
          </el-select>
          <el-button type="primary" @click="handleSearch">
            <el-icon><Search /></el-icon>
            搜索
          </el-button>
        </div>
        <div class="right-actions">
          <el-button
            v-if="userStore.isAdmin()"
            type="primary"
            @click="handleAdd"
          >
            <el-icon><Plus /></el-icon>
            添加设备
          </el-button>
          <el-button @click="handleRefresh">
            <el-icon><Refresh /></el-icon>
            刷新
          </el-button>
        </div>
      </div>

      <!-- 设备列表 -->
      <el-table
        :data="tableData"
        style="width: 100%"
        v-loading="loading"
        class="tg-table"
      >
        <el-table-column type="index" label="#" width="60" />
        <el-table-column prop="equipmentCode" label="设备编号" width="140" />
        <el-table-column prop="equipmentName" label="设备名称" min-width="150" />
        <el-table-column prop="model" label="型号" width="140" />
        <el-table-column prop="brand" label="品牌" width="120" />
        <el-table-column prop="position" label="存放位置" width="140" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <span :class="['tg-badge', getStatusClass(row.status)]">
              {{ getStatusText(row.status) }}
            </span>
          </template>
        </el-table-column>
        <el-table-column prop="price" label="价格" width="100">
          <template #default="{ row }">
            ¥{{ row.price }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <el-button link type="primary" @click="handleView(row)">
              <el-icon><View /></el-icon>
              详情
            </el-button>
            <el-button
              v-if="userStore.isAdmin()"
              link
              type="primary"
              @click="handleEdit(row)"
            >
              <el-icon><Edit /></el-icon>
              编辑
            </el-button>
            <el-button
              v-if="userStore.isAdmin()"
              link
              type="danger"
              @click="handleDelete(row)"
            >
              <el-icon><Delete /></el-icon>
              删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-container">
        <el-pagination
          v-model:current-page="pagination.page"
          v-model:page-size="pagination.size"
          :page-sizes="[10, 20, 50, 100]"
          :total="pagination.total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handlePageChange"
        />
      </div>
    </div>

    <!-- 添加/编辑对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogTitle"
      width="600px"
      :close-on-click-modal="false"
    >
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="100px"
      >
        <el-form-item label="设备编号" prop="equipmentCode">
          <el-input v-model="form.equipmentCode" placeholder="请输入设备编号" :disabled="isEdit" />
        </el-form-item>
        <el-form-item label="设备名称" prop="equipmentName">
          <el-input v-model="form.equipmentName" placeholder="请输入设备名称" />
        </el-form-item>
        <el-form-item label="型号" prop="model">
          <el-input v-model="form.model" placeholder="请输入型号" />
        </el-form-item>
        <el-form-item label="品牌" prop="brand">
          <el-input v-model="form.brand" placeholder="请输入品牌" />
        </el-form-item>
        <el-form-item label="规格" prop="specification">
          <el-input v-model="form.specification" placeholder="请输入规格" />
        </el-form-item>
        <el-form-item label="价格" prop="price">
          <el-input
            v-model.number="form.price"
            type="number"
            placeholder="请输入价格"
          >
            <template #append>元</template>
          </el-input>
        </el-form-item>
        <el-form-item label="存放位置" prop="position">
          <el-input v-model="form.position" placeholder="请输入存放位置" />
        </el-form-item>
        <el-form-item label="分类ID" prop="categoryId">
          <el-input v-model.number="form.categoryId" type="number" placeholder="请输入分类ID" />
        </el-form-item>
        <el-form-item label="实验室ID" prop="laboratoryId">
          <el-input v-model.number="form.laboratoryId" type="number" placeholder="请输入实验室ID" />
        </el-form-item>
        <el-form-item label="备注" prop="description">
          <el-input
            v-model="form.description"
            type="textarea"
            :rows="3"
            placeholder="请输入备注信息"
          />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>

    <!-- 详情对话框 -->
    <el-dialog v-model="detailVisible" title="设备详情" width="600px">
      <el-descriptions :column="2" border>
        <el-descriptions-item label="设备编号">
          {{ currentRow.equipmentCode }}
        </el-descriptions-item>
        <el-descriptions-item label="设备名称">
          {{ currentRow.equipmentName }}
        </el-descriptions-item>
        <el-descriptions-item label="型号">
          {{ currentRow.model }}
        </el-descriptions-item>
        <el-descriptions-item label="品牌">
          {{ currentRow.brand }}
        </el-descriptions-item>
        <el-descriptions-item label="规格" :span="2">
          {{ currentRow.specification }}
        </el-descriptions-item>
        <el-descriptions-item label="价格">
          ¥{{ currentRow.price }}
        </el-descriptions-item>
        <el-descriptions-item label="状态">
          <span :class="['tg-badge', getStatusClass(currentRow.status)]">
            {{ getStatusText(currentRow.status) }}
          </span>
        </el-descriptions-item>
        <el-descriptions-item label="存放位置" :span="2">
          {{ currentRow.position }}
        </el-descriptions-item>
        <el-descriptions-item label="购买日期">
          {{ currentRow.purchaseDate || '未设置' }}
        </el-descriptions-item>
        <el-descriptions-item label="保修期">
          {{ currentRow.warrantyPeriod ? currentRow.warrantyPeriod + '个月' : '未设置' }}
        </el-descriptions-item>
        <el-descriptions-item label="备注" :span="2">
          {{ currentRow.description || '无' }}
        </el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useUserStore } from '@/stores/user'
import {
  getEquipmentList,
  addEquipment,
  updateEquipment,
  deleteEquipment
} from '@/api/equipment'

const userStore = useUserStore()

// 搜索表单
const searchForm = reactive({
  keyword: '',
  status: null
})

// 表格数据
const tableData = ref([])
const loading = ref(false)
const submitLoading = ref(false)

// 分页
const pagination = reactive({
  page: 1,
  size: 10,
  total: 0
})

// 对话框
const dialogVisible = ref(false)
const detailVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref(null)
const currentRow = ref({})
const isEdit = ref(false)

// 表单
const form = reactive({
  id: null,
  equipmentCode: '',
  equipmentName: '',
  model: '',
  brand: '',
  specification: '',
  price: null,
  position: '',
  categoryId: 1,
  laboratoryId: 1,
  description: ''
})

// 表单验证规则
const rules = {
  equipmentCode: [
    { required: true, message: '请输入设备编号', trigger: 'blur' }
  ],
  equipmentName: [
    { required: true, message: '请输入设备名称', trigger: 'blur' }
  ],
  position: [
    { required: true, message: '请输入存放位置', trigger: 'blur' }
  ],
  categoryId: [
    { required: true, message: '请输入分类ID', trigger: 'blur' }
  ]
}

// 状态映射
const statusMap = {
  1: '在库',
  2: '借出',
  3: '维修',
  4: '报废'
}

const getStatusText = (status) => {
  return statusMap[status] || '未知'
}

// 获取状态样式
const getStatusClass = (status) => {
  const map = {
    1: 'success',
    2: 'warning',
    3: 'danger',
    4: 'info'
  }
  return map[status] || 'primary'
}

// 搜索
const handleSearch = () => {
  pagination.page = 1
  loadData()
}

// 刷新
const handleRefresh = () => {
  searchForm.keyword = ''
  searchForm.status = null
  pagination.page = 1
  loadData()
}

// 分页
const handleSizeChange = (size) => {
  pagination.size = size
  loadData()
}

const handlePageChange = (page) => {
  pagination.page = page
  loadData()
}

// 加载数据
const loadData = async () => {
  loading.value = true
  try {
    const params = {
      page: pagination.page,
      size: pagination.size,
      keyword: searchForm.keyword || undefined,
      status: searchForm.status || undefined
    }
    
    const res = await getEquipmentList(params)
    if (res.code === 0) {
      tableData.value = res.data.records
      pagination.total = res.data.total
    }
  } catch (error) {
    console.error('加载设备列表失败:', error)
  } finally {
    loading.value = false
  }
}

// 添加
const handleAdd = () => {
  dialogTitle.value = '添加设备'
  isEdit.value = false
  resetForm()
  dialogVisible.value = true
}

// 编辑
const handleEdit = (row) => {
  dialogTitle.value = '编辑设备'
  isEdit.value = true
  Object.assign(form, row)
  dialogVisible.value = true
}

// 查看详情
const handleView = (row) => {
  currentRow.value = row
  detailVisible.value = true
}

// 删除
const handleDelete = async (row) => {
  try {
    await ElMessageBox.confirm(
      `确定要删除设备 "${row.equipmentName}" 吗？`,
      '提示',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }
    )
    
    const res = await deleteEquipment(row.id)
    if (res.code === 0) {
      ElMessage.success('删除成功')
      loadData()
    }
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
    }
  }
}

// 提交表单
const handleSubmit = async () => {
  await formRef.value.validate(async (valid) => {
    if (!valid) return

    submitLoading.value = true
    try {
      const apiFunc = isEdit.value ? updateEquipment : addEquipment
      const res = await apiFunc(form)
      
      if (res.code === 0) {
        ElMessage.success(isEdit.value ? '修改成功' : '添加成功')
        dialogVisible.value = false
        loadData()
      }
    } catch (error) {
      console.error('提交失败:', error)
    } finally {
      submitLoading.value = false
    }
  })
}

// 重置表单
const resetForm = () => {
  Object.keys(form).forEach(key => {
    if (key === 'categoryId' || key === 'laboratoryId') {
      form[key] = 1
    } else {
      form[key] = null
    }
  })
  form.description = ''
  if (formRef.value) {
    formRef.value.resetFields()
  }
}

onMounted(() => {
  loadData()
})
</script>

<style scoped lang="scss">
.equipment-list {
  .left-actions {
    display: flex;
    gap: 12px;
    flex-wrap: wrap;
  }

  .right-actions {
    display: flex;
    gap: 12px;
  }
}
</style>
