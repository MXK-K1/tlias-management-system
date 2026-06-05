import request from '@/utils/request'
// 分页查询员工列表
export function getEmpListApi(params) {
  return request.get(`/emps?name=${params.name}&gender=${params.gender}&begin=${params.begin}&end=${params.end}&page=${params.page}&pageSize=${params.pageSize}`)
}

export const addEmpApi = (emp) => request.post('/emps', emp)

//查询员工详情
export const queryByIdApi = (id) => request.get(`/emps/${id}`)

//批量删除员工
export const deleteEmpApi = (ids) => request.delete(`/emps?ids=${ids}`)

//更新员工
export const updateEmpApi = (emp) => request.put('/emps',emp)
