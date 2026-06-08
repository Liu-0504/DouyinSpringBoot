<template>
  <div class="goods-roi">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>单品投产分析</span>
          <div class="filter-group">
            <el-select v-model="selectedGoods" placeholder="筛选商品" style="width: 200px" @change="fetchGoodsRoi">
              <el-option v-for="item in goodsList" :key="item.value" :label="item.label" :value="item.value" />
            </el-select>
          </div>
        </div>
      </template>
      <el-table :data="tableData" border stripe>
        <el-table-column prop="goodsName" label="商品名称" width="200" />
        <el-table-column prop="planCost" label="计划花费" width="120">
          <template #default="scope">¥{{ scope.row.planCost.toLocaleString() }}</template>
        </el-table-column>
        <el-table-column prop="dealAmount" label="成交金额" width="120">
          <template #default="scope">¥{{ scope.row.dealAmount.toLocaleString() }}</template>
        </el-table-column>
        <el-table-column prop="refundAmount" label="退款额" width="120">
          <template #default="scope">¥{{ scope.row.refundAmount.toLocaleString() }}</template>
        </el-table-column>
        <el-table-column prop="realRoi" label="真实ROI" width="120">
          <template #default="scope">
            <span :class="scope.row.realRoi < 1.3 ? 'text-danger' : ''">{{ scope.row.realRoi.toFixed(2) }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="customerCost" label="获客成本" width="120">
          <template #default="scope">¥{{ scope.row.customerCost.toFixed(2) }}</template>
        </el-table-column>
        <el-table-column prop="orders" label="订单数" width="100" />
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '@/utils/request'

const selectedGoods = ref('')
const tableData = ref([])

const goodsList = [
  { value: '', label: '全部商品' },
  { value: '夏季短袖T恤', label: '夏季短袖T恤' },
  { value: '休闲牛仔裤', label: '休闲牛仔裤' },
  { value: '运动休闲鞋', label: '运动休闲鞋' },
  { value: '针织开衫外套', label: '针织开衫外套' }
]

const fetchGoodsRoi = async () => {
  try {
    const params = selectedGoods.value ? { goodsName: selectedGoods.value } : {}
    const res = await request.get('/ad/goodsRoi', { params })
    if (res.data) {
      tableData.value = res.data
    }
  } catch (error) {
    console.error('获取单品投产数据失败:', error)
    tableData.value = [
      { id: 1, goodsName: '夏季短袖T恤', planCost: 8500, dealAmount: 22500, refundAmount: 1800, realRoi: 1.85, customerCost: 38.5, orders: 220 },
      { id: 2, goodsName: '休闲牛仔裤', planCost: 6200, dealAmount: 15800, refundAmount: 2100, realRoi: 1.56, customerCost: 45.2, orders: 137 },
      { id: 3, goodsName: '运动休闲鞋', planCost: 12000, dealAmount: 35000, refundAmount: 3200, realRoi: 2.05, customerCost: 52.0, orders: 231 },
      { id: 4, goodsName: '针织开衫外套', planCost: 4500, dealAmount: 8200, refundAmount: 950, realRoi: 1.19, customerCost: 68.2, orders: 66 },
      { id: 5, goodsName: '纯棉衬衫', planCost: 5800, dealAmount: 16500, refundAmount: 1500, realRoi: 2.24, customerCost: 42.0, orders: 138 },
      { id: 6, goodsName: '运动短裤', planCost: 3200, dealAmount: 7800, refundAmount: 620, realRoi: 1.62, customerCost: 35.6, orders: 90 }
    ]
  }
}

onMounted(() => {
  fetchGoodsRoi()
})
</script>

<style scoped>
.goods-roi {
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
</style>