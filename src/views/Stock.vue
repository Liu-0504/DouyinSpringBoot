<template>
  <div class="stock">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>智能备货建议</span>
          <div class="filter-group">
            <el-input v-model="searchGoods" placeholder="搜索商品" style="width: 200px" @keyup.enter="fetchStockSuggest">
              <template #append>
                <el-button @click="fetchStockSuggest">搜索</el-button>
              </template>
            </el-input>
          </div>
        </div>
      </template>
      <el-table :data="tableData" border stripe>
        <el-table-column prop="goodsName" label="商品名称" width="180" />
        <el-table-column prop="size" label="尺码" width="80" />
        <el-table-column prop="currentStock" label="当前库存" width="100" />
        <el-table-column prop="sales30Days" label="30天销量" width="100" />
        <el-table-column prop="returnRate" label="退货率" width="100">
          <template #default="scope">
            <span :class="scope.row.returnRate > 20 ? 'text-danger' : ''">{{ scope.row.returnRate }}%</span>
          </template>
        </el-table-column>
        <el-table-column prop="recommendStock" label="推荐备货量" width="120">
          <template #default="scope">
            <span class="text-primary font-bold">{{ scope.row.recommendStock }}</span>
          </template>
        </el-table-column>
        <el-table-column prop="urgent" label="紧急程度" width="100">
          <template #default="scope">
            <el-tag :type="scope.row.urgent === '紧急' ? 'danger' : scope.row.urgent === '一般' ? 'warning' : 'success'">
              {{ scope.row.urgent }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="action" label="操作" width="100">
          <template #default>
            <el-button size="small" type="primary">备货</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import request from '@/utils/request'

const searchGoods = ref('')
const tableData = ref([])

const fetchStockSuggest = async () => {
  try {
    const params = searchGoods.value ? { goodsName: searchGoods.value } : {}
    const res = await request.get('/stock/getSuggest', { params })
    if (res.data) {
      tableData.value = res.data
    }
  } catch (error) {
    console.error('获取备货建议数据失败:', error)
    tableData.value = [
      { id: 1, goodsName: '夏季短袖T恤', size: 'S', currentStock: 25, sales30Days: 85, returnRate: 12, recommendStock: 60, urgent: '紧急' },
      { id: 2, goodsName: '夏季短袖T恤', size: 'M', currentStock: 45, sales30Days: 120, returnRate: 12, recommendStock: 75, urgent: '紧急' },
      { id: 3, goodsName: '夏季短袖T恤', size: 'L', currentStock: 38, sales30Days: 95, returnRate: 12, recommendStock: 57, urgent: '一般' },
      { id: 4, goodsName: '休闲牛仔裤', size: '28', currentStock: 20, sales30Days: 55, returnRate: 18, recommendStock: 35, urgent: '紧急' },
      { id: 5, goodsName: '休闲牛仔裤', size: '29', currentStock: 32, sales30Days: 78, returnRate: 18, recommendStock: 46, urgent: '一般' },
      { id: 6, goodsName: '休闲牛仔裤', size: '30', currentStock: 28, sales30Days: 82, returnRate: 18, recommendStock: 50, urgent: '一般' },
      { id: 7, goodsName: '运动休闲鞋', size: '38', currentStock: 15, sales30Days: 45, returnRate: 8, recommendStock: 30, urgent: '紧急' },
      { id: 8, goodsName: '运动休闲鞋', size: '39', currentStock: 22, sales30Days: 62, returnRate: 8, recommendStock: 40, urgent: '一般' },
      { id: 9, goodsName: '针织开衫外套', size: '均码', currentStock: 55, sales30Days: 42, returnRate: 25, recommendStock: 26, urgent: '正常' },
      { id: 10, goodsName: '纯棉衬衫', size: 'M', currentStock: 30, sales30Days: 58, returnRate: 15, recommendStock: 38, urgent: '一般' }
    ]
  }
}

onMounted(() => {
  fetchStockSuggest()
})
</script>

<style scoped>
.stock {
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

.text-primary {
  color: #409eff;
}

.font-bold {
  font-weight: bold;
}
</style>