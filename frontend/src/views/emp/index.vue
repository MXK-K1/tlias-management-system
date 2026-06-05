<script setup>
import { ref, watch, onMounted } from 'vue'
import { getEmpListApi, addEmpApi, queryByIdApi as queryEmpByIdApi, deleteEmpApi, updateEmpApi } from '@/api/emp'
import { getDeptListApi as getDeptApi } from '@/api/dept'
import { ElMessage, ElMessageBox } from 'element-plus'



//元数据
//职位列表数据
const jobs = ref([{ name: '班主任', value: 1 }, { name: '讲师', value: 2 }, { name: '学工主管', value: 3 }, { name: '教研主管', value: 4 }, { name: '咨询师', value: 5 }, { name: '其他', value: 6 }])
//性别列表数据
const genders = ref([{ name: '男', value: 1 }, { name: '女', value: 2 }])
//部门列表数据
const deptList = ref([])

//用于自定义请求头的token
const token = ref()

// 分页查询参数&表格数据&分页数据
const formSearchEmp = ref({
  name: '',
  gender: '',
  date: '',
  begin: '',
  end: '',
  page: 1,
  pageSize: 10,
})


//侦听表单中date的变化
watch(() => formSearchEmp.value.date,
  (newVal, oldVal) => {
    if (newVal.length == 2) {
      formSearchEmp.value.begin = newVal[0]
      formSearchEmp.value.end = newVal[1]
    }
    else {
      formSearchEmp.value.begin = ''
      formSearchEmp.value.end = ''
    }
  })

//
const empList = ref([
  {
  },
])

//新增/修改表单
const employee = ref({
  username: '',
  name: '',
  gender: '',
  phone: '',
  job: '',
  salary: '',
  deptId: '',
  entryDate: '',
  image: '',
  exprList: [

  ]
})
// watch(
//   () => employee.value.exprList, 
//   (newVal, oldVal) => {
//     if (employee.value.exprList && employee.value.exprList.length > 0) {
//       employee.value.exprList.forEach((expr) => {
//         expr.begin = expr.exprDate[0]
//         expr.end = expr.exprDate[1]
//       })
//     }
//   },
//   { deep: true }
// )
// 侦听工作经历exprList中exprDate的变化并赋值给begin 和end
watch(
  () => employee.value.exprList,
  (newVal, oldVal) => {
    if (newVal && newVal.length > 0) {
      newVal.forEach((item) => {
        if (item.exprDate && item.exprDate.length == 2) {
          item.begin = item.exprDate[0]
          item.end = item.exprDate[1]
        }
      })
    }
  },
  { deep: true }
)
// 分页数据
const currentPage1 = ref(1) // 当前页码
const pageSize1 = ref(100)  // 每页显示的记录数
const background = ref(true)  // 是否显示背景色
const totalPage = ref(0) // 总页数

//表单引用
const empFormRef = ref(null)

//用于保存批量删除的员工id的数组
const deletedIds = ref([])

// 查询方法
const search = async () => {
  const res = await getEmpListApi(formSearchEmp.value)
  if (res.code) {
    empList.value = res.data.rows
    totalPage.value = res.data.total
  }
}
// 重置方法
const clear = () => {
  formSearchEmp.value = {
    name: '',
    gender: '',
    date: '',
    begin: '',
    end: '',
    page: 1,
    pageSize: 10,
  }
  search()
}

// 分页事件
// 每页显示的记录数改变事件
const handleSizeChange = (val) => {
  search()
}
// 当前页码改变事件
const handleCurrentChange = (val) => {
  search()
}

const addEmp = () => {
  employee.value = {
    username: '',
    name: '',
    gender: '',
    phone: '',
    job: '',
    salary: '',
    deptId: '',
    entryDate: '',
    image: '',
    exprList: []
  }
  // 重置表单的提示信息
  if (empFormRef.value) {
    empFormRef.value.resetFields()
  }
  dialogVisible.value = true
  dialogTitle.value = '新增员工'
}

const queryDeptList = async () => {
  const res = await getDeptApi()
  if (res.code) {
    deptList.value = res.data
  }
}

const getToken = () => {
  const loginUser = JSON.parse(localStorage.getItem('loginUser'))
  if (loginUser && loginUser.token) {
    token.value = loginUser.token
  }
}

onMounted(() => {
  search()
  queryDeptList()
  getToken()
})



// 控制弹窗
const dialogVisible = ref(false)
const dialogTitle = ref('新增员工')

//文件上传
// 图片上传成功后触发
const handleAvatarSuccess = (response) => {
  employee.value.image = response.data
}
// 文件上传之前触发
const beforeAvatarUpload = (rawFile) => {
  if (rawFile.type !== 'image/jpeg' && rawFile.type !== 'image/png') {
    ElMessage.error('只支持上传图片')
    return false
  } else if (rawFile.size / 1024 / 1024 > 10) {
    ElMessage.error('只能上传10M以内图片')
    return false
  }
  return true
}

const addExprItem = () => {
  employee.value.exprList.push({
    company: '',
    job: '',
    begin: '',
    end: '',
    exprDate: []
  })
}
// 删除工作经历
const removeExprItem = (index) => {
  employee.value.exprList.splice(index, 1)
}

const save = async () => {
  //empFormRef与表单的绑定是有延迟的，所以需要判断empFormRef.value是否存在
  if (!empFormRef.value) return

  empFormRef.value.validate(async (valid) => {
    if (valid) {

      if (employee.value.id) {
        //如果id存在，说明是修改操作
        const res = await updateEmpApi(employee.value)
        if (res.code) {
          ElMessage.success(res.msg)
          dialogVisible.value = false
          search()
        }
        else {
          ElMessage.error(res.msg)
        }
      }
      else {
        //如果id不存在，说明是新增操作
        const res = await addEmpApi(employee.value)
        if (res.code) {
          ElMessage.success(res.msg)
          dialogVisible.value = false
          search()
        }
        else {
          ElMessage.error(res.msg)
        }
      }
    }
    else {
      ElMessage.error('表单验证失败')
    }
  })

}

//表单校验规则
const rules = ref({
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 2, max: 20, message: '用户名长度应在2到20个字符之间', trigger: 'blur' }
  ],
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' },
    { min: 2, max: 10, message: '姓名长度应在2到10个字符之间', trigger: 'blur' }
  ],
  gender: [
    { required: true, message: '请选择性别', trigger: 'change' }
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '请输入有效的手机号', trigger: 'blur' }
  ]
});

const edit = async (id) => {
  dialogVisible.value = true
  dialogTitle.value = '编辑员工'
  if (empFormRef.value) {
    empFormRef.value.resetFields()
  }
  const res = await queryEmpByIdApi(id)
  if (res.code) {
    employee.value = res.data
    employee.value.exprList.forEach(
      (item) => {
        item.exprDate = [item.begin, item.end]
      }
    )
  }
  else {
    ElMessage.error(res.msg)
    dialogVisible.value = false
  }

}
const deleteEmpById = async (ids) => {
  ElMessageBox.confirm('此操作将永久删除该员工, 是否继续?', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(async () => {
    const res = await deleteEmpApi(ids)
    if (res.code) {
      ElMessage.success(res.msg)
      search()
    } else {
      ElMessage.error(res.msg)
    }
  }).catch(() => {
    ElMessage({
      type: 'info',
      message: '已取消删除',
    })
  })

}

const deleteEmpBatch = async () => {
  if (deletedIds.value.length == 0) {
      ElMessage.warning('请选择要删除的记录')
      return
    }
  ElMessageBox.confirm('此操作将永久删除选中的员工, 是否继续?', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning',
  }).then(async () => {
    
    const res = await deleteEmpApi(deletedIds.value)
    if (res.code) {
      ElMessage.success(res.msg)
      search()
    } else {
      ElMessage.error(res.msg)
    }
  }).catch(() => {
    ElMessage({
      type: 'info',
      message: '已取消删除',
    })
  })
}

const handleSelectionChange = (val) => {
  deletedIds.value = val.map(item => item.id)
}
</script>

<template>
  <h1>员工管理</h1>
  <div class="container">
    <div>
      <el-form :inline="true" :model="formSearchEmp" class="demo-form-inline">
        <el-form-item label="姓名">
          <el-input v-model="formSearchEmp.name" placeholder="请输入姓名" clearable />
        </el-form-item>
        <el-form-item label="性别">
          <el-select v-model="formSearchEmp.gender" placeholder="请选择性别" clearable>
            <el-option label="男" value='1' />
            <el-option label="女" value='2' />
          </el-select>
        </el-form-item>
        <el-form-item label="入职时间">
          <el-date-picker v-model="formSearchEmp.date" type="daterange" range-separator="To" start-placeholder="开始时间"
            end-placeholder="结束时间" :size="small" value-format="YYYY-MM-DD" clearable />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="search">查询</el-button>
          <el-button type="danger" @click="clear">重置</el-button>
        </el-form-item>
      </el-form>
    </div>


    <div class="btn-group">
      <el-button type="primary" @click="addEmp">新增员工</el-button>
      <el-button type="danger" @click="deleteEmpBatch">批量删除</el-button>
    </div>

    <div>
      <el-table :data="empList" style="width: 100%" @selection-change="handleSelectionChange"  border>
        
        <el-table-column type="selection" width="50" align="center" />
        <el-table-column prop="name" label="姓名" width="120" align="center" />

        <el-table-column prop="gender" label="性别" width="80" align="center">
          <template #default="scope">
            {{ scope.row.gender == 1 ? '男' : '女' }}
          </template>
        </el-table-column>
        <el-table-column prop="image" label="头像" width="70" align="center">
          <template #default="scope">
            <el-image :src="scope.row.image" fit="fill" />
          </template>
        </el-table-column>

        <el-table-column prop="deptName" label="所属部门" width="120" align="center" />
        <el-table-column prop="job" label="职务" width="120" align="center">
          <template #default="scope">
            <span v-if="scope.row.job == 1">Java开发</span>
            <span v-else-if="scope.row.job == 2">前端开发</span>
            <span v-else-if="scope.row.job == 3">UI设计</span>
            <span v-else-if="scope.row.job == 4">测试开发</span>
            <span v-else-if="scope.row.job == 5">数据库管理员</span>
            <span v-else-if="scope.row.job == 6">系统管理员</span>
            <span v-else>其他</span>
          </template>
        </el-table-column>

        <el-table-column prop="entryDate" label="入职时间" width="180" align="center" />
        <el-table-column prop="updateTime" label="最后操作时间" width="180" align="center" />
        <el-table-column label="操作" width="180" align="center">
          <template #default="scope">
            <el-button type="primary" size="small" @click="edit(scope.row.id)"><el-icon>
                <Edit />
              </el-icon>编辑
            </el-button>
            <el-button type="danger" size="small" @click="deleteEmpById(scope.row.id)"><el-icon>
                <Delete />
              </el-icon>删除
            </el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <div class="demo-pagination-block">
      <el-pagination v-model:current-page="formSearchEmp.page" v-model:page-size="formSearchEmp.pageSize"
        :page-sizes="[5, 10, 20, 30, 40, 75, 100]" :background="background"
        layout="total, sizes, prev, pager, next, jumper" :total="totalPage" @size-change="handleSizeChange"
        @current-change="handleCurrentChange" />
    </div>
  </div>

  <div>
    <el-dialog v-model="dialogVisible" :title="dialogTitle">
      {{ employee }}
      <el-form :model="employee" :rules="rules" ref="empFormRef" label-width="80px">
        <!-- 基本信息 -->
        <!-- 第一行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="用户名" prop="username">
              <el-input v-model="employee.username" placeholder="请输入员工用户名，2-20个字"></el-input>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="姓名" prop="name">
              <el-input v-model="employee.name" placeholder="请输入员工姓名，2-10个字"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第二行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="性别" prop="gender">
              <el-select v-model="employee.gender" placeholder="请选择性别" style="width: 100%;">
                <el-option v-for="g in genders" :key="g.value" :label="g.name" :value="g.value" />
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="手机号" prop="phone">
              <el-input v-model="employee.phone" placeholder="请输入员工手机号"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第三行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="职位">
              <el-select v-model="employee.job" placeholder="请选择职位" style="width: 100%;">
                <el-option v-for="j in jobs" :key="j.value" :label="j.name" :value="j.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="薪资">
              <el-input v-model="employee.salary" placeholder="请输入员工薪资"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第四行 -->
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="所属部门">
              <el-select v-model="employee.deptId" placeholder="请选择部门" style="width: 100%;">
                <el-option v-for="d in deptList" :key="d.id" :label="d.name" :value="d.id" />

              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="入职日期">
              <el-date-picker v-model="employee.entryDate" type="date" style="width: 100%;" placeholder="选择日期"
                format="YYYY-MM-DD" value-format="YYYY-MM-DD"></el-date-picker>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第五行 -->
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="头像">
              <el-upload 
                class="avatar-uploader" 
                action="/api/upload" 
                :show-file-list="true"
                :on-success="handleAvatarSuccess" 
                :before-upload="beforeAvatarUpload"
                :headers="{'token': token}"
              >
                <img v-if="employee.image" :src="employee.image" class="avatar" />
                <el-icon v-else class="avatar-uploader-icon">
                  <Plus />
                </el-icon>
              </el-upload>
            </el-form-item>
          </el-col>
        </el-row>


        <!-- 工作经历 -->
        <!-- 第六行 -->
        <el-row :gutter="10">
          <el-col :span="24">
            <el-form-item label="工作经历">
              <el-button type="success" size="small" @click="addExprItem">+ 添加工作经历</el-button>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 第七行 ...  工作经历 -->
        <el-row :gutter="3" v-for="(expr, index) in employee.exprList">
          <el-col :span="10">
            <el-form-item size="small" label="时间" label-width="80px">
              <el-date-picker type="daterange" v-model="expr.exprDate" range-separator="至" start-placeholder="开始日期"
                end-placeholder="结束日期" format="YYYY-MM-DD" value-format="YYYY-MM-DD"></el-date-picker>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item size="small" label="公司" label-width="60px">
              <el-input v-model="expr.company" placeholder="请输入公司名称"></el-input>
            </el-form-item>
          </el-col>

          <el-col :span="6">
            <el-form-item size="small" label="职位" label-width="60px">
              <el-input v-model="expr.job" placeholder="请输入职位"></el-input>
            </el-form-item>
          </el-col>

          <el-col :span="2">
            <el-form-item size="small" label-width="0px">
              <el-button type="danger" @click="removeExprItem(index)">- 删除</el-button>
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>

      <!-- 底部按钮 -->
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="save">保存</el-button>
        </span>
      </template>
    </el-dialog>
  </div>

</template>

<style scoped>
.container {
  margin-top: 20px;
}

.demo-form-inline .el-input {
  --el-input-width: auto;
}

.el-select {
  width: auto;
}

.btn-group {
  margin-bottom: 10px;
}

.demo-pagination-block {
  margin-top: 10px;
}

/* 头像上传样式 */

/* 头像上传器 */
.avatar {
  height: 40px;
}

/* 头像上传器的图片 */
.avatar-uploader .avatar {
  width: 78px;
  height: 78px;
  display: block;
}

/* 头像上传器的上传按钮 */
.avatar-uploader .el-upload {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

.avatar-uploader .el-upload:hover {
  border-color: var(--el-color-primary);
}

.el-icon.avatar-uploader-icon {
  font-size: 28px;
  color: #8c939d;
  width: 78px;
  height: 78px;
  text-align: center;
  border-radius: 10px;
  /* 添加灰色的虚线边框 */
  border: 1px dashed var(--el-border-color);
}
</style>