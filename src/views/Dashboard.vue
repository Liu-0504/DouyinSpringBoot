<template>
  <div class="dashboard">
    <div class="stats-cards">
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-label">今日实收</div>
          <div class="stat-value">¥{{ todayRevenue.toLocaleString() }}</div>
          <div class="stat-trend positive">↑ 12.5%</div>
        </div>
      </el-card>
      <el-card class="stat-card">
        <div class="stat-content">
          <div class="stat-label">广告消耗</div>
          <div class="stat-value">¥{{ adCost.toLocaleString() }}</div>
          <div class="stat-trend negative">↓ 5.2%</div>
        </div>
      </el-card>
      <el-card class="stat-card" :class="{ 'roi-warning': overallRoi < 1.3 }">
        <div class="stat-content">
          <div class="stat-label">整体ROI</div>
          <div class="stat-value" :class="{ 'text-danger': overallRoi < 1.3 }">{{ overallRoi.toFixed(2) }}</div>
          <div class="stat-trend" :class="overallRoi < 1.3 ? 'negative' : 'positive'">
            {{ overallRoi < 1.3 ? '⚠ ROI预警' : '↑ 8.3%' }}
          </div>
        </div>
      </el-card>
    </div>
    <el-card class="chart-card">
      <template #header>
        <span>7日营收趋势</span>
      </template>
      <div ref="chartRef" class="chart"></div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import * as echarts from 'echarts'
import request from '@/utils/request'

const todayRevenue = ref(0)
const adCost = ref(0)
const overallRoi = ref(0)
const chartRef = ref(null)
let chartInstance = null

const chartData = {
  dates: ['6/1', '6/2', '6/3', '6/4', '6/5', '6/6', '6/7'],
  revenue: [85000, 92000, 105000, 98000, 110000, 125680, 118000]
}

const fetchTotal = async () => {
  try {
    const res = await request.get('/home/getTotal')
    if (res.data) {
      todayRevenue.value = res.data.todayRevenue || 125680
      adCost.value = res.data.adCost || 35200
      overallRoi.value = res.data.overallRoi || 1.28
    }
  } catch (error) {
    console.error('获取首页数据失败:', error)
    todayRevenue.value = 125680
    adCost.value = 35200
    overallRoi.value = 1.28
  }
}

const initChart = () => {
  if (chartRef.value) {
    chartInstance = echarts.init(chartRef.value)
    const option = {
      tooltip: {
        trigger: 'axis',
        formatter: '{b}<br/>营收: ¥{c}'
      },
      grid: {
        left: '3%',
        right: '4%',
        bottom: '3%',
        containLabel: true
      },
      xAxis: {
        type: 'category',
        boundaryGap: false,
        data: chartData.dates
      },
      yAxis: {
        type: 'value',
        axisLabel: {
          formatter: (value) => `¥${(value / 10000).toFixed(1)}万`
        }
      },
      series: [{
        name: '营收',
        type: 'line',
        smooth: true,
        data: chartData.revenue,
        areaStyle: {
          color: new echarts.graphic.LinearGradient(0, 0, 0, 1, [
            { offset: 0, color: 'rgba(24, 144, 255, 0.3)' },
            { offset: 1, color: 'rgba(24, 144, 255, 0.05)' }
          ])
        },
        lineStyle: {
          color: '#1890ff',
          width: 2
        },
        itemStyle: {
          color: '#1890ff'
        }
      }]
    }
    chartInstance.setOption(option)
  }
}

const handleResize = () => {
  chartInstance?.resize()
}

onMounted(() => {
  fetchTotal()
  initChart()
  window.addEventListener('resize', handleResize)
})

onUnmounted(() => {
  window.removeEventListener('resize', handleResize)
  chartInstance?.dispose()
})
</script>

<style scoped>
.dashboard {
  height: 100%;
}

.stats-cards {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
}

.stat-card {
  flex: 1;
}

.stat-content {
  text-align: center;
}

.stat-label {
  font-size: 14px;
  color: #606266;
  margin-bottom: 10px;
}

.stat-value {
  font-size: 28px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 8px;
}

.text-danger {
  color: #f56c6c !important;
}

.stat-trend {
  font-size: 12px;
}

.positive {
  color: #67c23a;
}

.negative {
  color: #f56c6c;
}

.roi-warning {
  border: 1px solid #f56c6c !important;
}

.chart-card {
  height: calc(100% - 140px);
}

.chart {
  height: calc(100% - 50px);
}
</style>