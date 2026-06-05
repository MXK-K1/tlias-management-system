<script setup>
import { onMounted, ref } from 'vue'
import { getDeptListApi, addDeptApi, updateDeptApi,deleteDeptApi , queryByIdApi} from '@/api/dept'
import { ElMessage, ElMessageBox } from 'element-plus'

const dialogTitle = ref('')
const tableData = ref([])
const deptFormRef = ref()
const dept = ref({
  name: '',
})
const dialogFormVisible = ref(false)
// 表单校验
const rules = ref({
  name: [
    { required: true, message: '请输入部门名称', trigger: 'blur' },
    { min: 2, max: 10, message: '部门名称长度必须在 2 到 10 个字符', trigger: 'blur' },
  ],

})

const search = async () => {
  const res = await getDeptListApi()
  if (res.code) {
    tableData.value = res.data
  }
}

const save = async () => {
  if (!deptFormRef.value) return
  deptFormRef.value.validate(async (valid, fields) => {
    if (valid) {
      let res 
      if(dept.value.id){
        res = await updateDeptApi(dept.value)
      } else {
        res = await addDeptApi(dept.value)
      }
      if (res.code) {
        ElMessage.success(res.msg)
        search()
        dialogFormVisible.value = false
      }
      else {
        ElMessage.error(res.msg)
      }
    } else {
      ElMessage.error(fields.name[0].message)
    }
  })
}

const addDept = () => {
  dialogTitle.value = '新增部门'
  dept.value = {name: '',}
  // 重置表单的提示信息
  if (deptFormRef.value) {
    deptFormRef.value.resetFields()
  }
  dialogFormVisible.value = true
}

const edit = async (id) => {
  dialogFormVisible.value = true
  dialogTitle.value = '编辑部门'
  if (deptFormRef.value) {
    deptFormRef.value.resetFields()
  }
  const res = await queryByIdApi(id)
  if (res.code) {
    dept.value = res.data
  }
}

const openDeleteConfirmBox = (id) => {
  ElMessageBox.confirm('此操作将永久删除该部门, 是否继续?', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(() => {
    deleteDept(id)
  }).catch(() => {
    ElMessage({
      type: 'info',
      message: '已取消删除',
    })
  })
}
const deleteDept = async (id) => {
  const res = await deleteDeptApi(id)
  if (res.code) {
    ElMessage.success(res.msg)
    search()
  } else {
    ElMessage.error(res.msg)
  }
}

onMounted(() => {
  search()
})
</script>

<template>

  <h1>部门管理</h1>


  <el-button type="primary" class="add-btn" @click="addDept()">添加部门</el-button>

  <el-table :data="tableData" border style="width: 100%">
    <el-table-column label="序号" type="index" width="100" />
    <el-table-column label="部门名称" prop="name" />
    <el-table-column label="最后操作时间" prop="createTime" />
    <el-table-column label="操作">
      <template #default="scope">
        <el-button type="primary" size="small" @click="edit(scope.row.id)">
          <el-icon>
            <EditPen />
          </el-icon>编辑
        </el-button>
        <el-button type="danger" size="small" @click="openDeleteConfirmBox(scope.row.id)">
          <el-icon>
            <Delete />
          </el-icon>删除
        </el-button>
      </template>
    </el-table-column>
  </el-table>

  <!-- 对话框 -->
  <el-dialog v-model="dialogFormVisible" :title="dialogTitle" width="500">
    <!-- 表单 -->
    <el-form :model="dept" :rules="rules" ref="deptFormRef">
      <el-form-item label="部门名称" width="140px" prop="name">
        <el-input v-model="dept.name" />
      </el-form-item>
    </el-form>

    <template #footer>
      <div class="dialog-footer">
        <el-button @click="dialogFormVisible = false">取消</el-button>
        <el-button type="primary" @click="save">
          确认
        </el-button>
      </div>
    </template>

  </el-dialog>

</template>

<style scoped>
.add-btn {
  margin-top: 10px;
  margin-bottom: 10px;
}
</style>
