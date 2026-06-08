<template>
  <div class="after-sale">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>异常售后订单</span>
          <div class="filter-group">
            <el-date-picker v-model="dateRange" type="daterange" range-separator="至" start-placeholder="开始日期" end-placeholder="结束日期" />
          </div>
        </div>
      </template>
      <el-table :data="tableData" border stripe>
        <el-table-column prop="orderNo" label="订单号" width="180" />
        <el-table-column prop="goodsName" label="商品名称" width="180" />
        <el-table-column prop="customerName" label="买家姓名" width="100" />
        <el-table-column prop="orderAmount" label="订单金额" width="120">
          <template #default="scope">¥{{ scope.row.orderAmount.toFixed(2) }}</template>
        </el-table-column>
        <el-table-column prop="refundAmount" label="退款金额" width="120">
          <template #default="scope"><span class="text-danger">¥{{ scope.row.refundAmount.toFixed(2) }}</span></template>
        </el-table-column>
        <el-table-column prop="refundRate" label="退款率" width="100">
          <template #default="scope">
            <span :class="scope.row.refundRate > 50 ? 'text-danger font-bold' : ''">{{ scope.row.refundRate }}%</span>
          </template>
        </el-table-column>
        <el-table-column prop="refundReason" label="退款原因" width="150" />
        <el-table-column prop="orderTime" label="下单时间" width="150" />
        <el-table-column prop="status" label="状态" width="100">
          <template #default="scope">
            <el-tag :type="scope.row.status === '处理中' ? 'warning' : scope.row.status === '已完成' ? 'success' : 'danger'">
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="action" label="操作" width="120">
          <template #default>
            <el-button size="small" type="primary">查看详情</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '@/utils/request'

const dateRange = ref([])
const tableData = ref([])

const fetchBadAfterSale = async () => {
  try {
    const res = await request.get('/order/badAfterSale')
    if (res.data) {
      tableData.value = res.data
    }
  } catch (error) {
    console.error('获取异常售后订单失败:', error)
    tableData.value = [
      { id: 1, orderNo: 'DD20240601001', goodsName: '夏季短袖T恤', customerName: '张三', orderAmount: 129.00, refundAmount: 129.00, refundRate: 100, refundReason: '尺码不符', orderTime: '2024-06-01 14:30:25', status: '处理中' },
      { id: 2, orderNo: 'DD20240601003', goodsName: '休闲牛仔裤', customerName: '李四', orderAmount: 199.00, refundAmount: 99.50, refundRate: 50, refundReason: '质量问题', orderTime: '2024-06-01 16:22:10', status: '处理中' },
      { id: 3, orderNo: 'DD20240602005', goodsName: '针织开衫外套', customerName: '王五', orderAmount: 259.00, refundAmount: 259.00, refundRate: 100, refundReason: '拍错款式', orderTime: '2024-06-02 09:15:33', status: '已完成' },
      { id: 4, orderNo: 'DD20240602008', goodsName: '运动休闲鞋', customerName: '赵六', orderAmount: 329.00, refundAmount: 329.00, refundRate: 100, refundReason: '发货延迟', orderTime: '2024-06-02 11:45:00', status: '已完成' },
      { id: 5, orderNo: 'DD20240603002', goodsName: '纯棉衬衫', customerName: '孙七', orderAmount: 159.00, refundAmount: 79.50, refundRate: 50, refundReason: '颜色差异', orderTime: '2024-06-03 15:20:18', status: '处理中' },
      { id: 6, orderNo: 'DD20240603006', goodsName: '运动短裤', customerName: '周八', orderAmount: 89.00, refundAmount: 89.00, refundRate: 100, refundReason: '不喜欢', orderTime: '2024-06-03 18:05:45', status: '待审核' },
      { id: 7, orderNo: 'DD20240604001', goodsName: '夏季短袖T恤', customerName: '吴九', orderAmount: 129.00, refundAmount: 64.50, refundRate: 50, refundReason: '质量问题', orderTime: '2024-06-04 10:30:22', status: '处理中' },
      { id: 8, orderNo: 'DD20240604004', goodsName: '休闲牛仔裤', customerName: '郑十', orderAmount: 199.00, refundAmount: 199.00, refundRate: 100, refundReason: '退货退款', orderTime: '2024-06-04 13:15:55', status: '已完成' }
    ]
  }
}

onMounted(() => {
  fetchBadAfterSale()
})
</script>

<style scoped>
.after-sale {
  height: 100%;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.filter-group {
  display: flex;
  gap: 10px;
}

.text-danger {
  color: #f56c6c;
}

.font-bold {
  font-weight: bold;
}
</style>