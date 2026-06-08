<template>
  <div class="setting">
    <el-card>
      <template #header>
        <span>参数配置</span>
      </template>
      <el-form :model="form" label-width="160px" :rules="rules" ref="formRef">
        <el-form-item label="抖店AppKey" prop="appKey">
          <el-input v-model="form.appKey" placeholder="请输入抖店AppKey" />
        </el-form-item>
        <el-form-item label="抖店Secret" prop="secret">
          <el-input v-model="form.secret" type="password" placeholder="请输入抖店Secret" />
        </el-form-item>
        <el-form-item label="备货周期(天)" prop="stockCycle">
          <el-input-number v-model="form.stockCycle" :min="1" :max="90" placeholder="请输入备货周期" />
        </el-form-item>
        <el-form-item label="ROI预警阈值" prop="roiThreshold">
          <el-input-number v-model="form.roiThreshold" :min="0.1" :max="10" :step="0.1" placeholder="请输入ROI预警阈值" />
          <span style="margin-left: 10px; color: #606266;">当ROI低于此值时触发预警</span>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSubmit">保存配置</el-button>
          <el-button @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>
    <el-card style="margin-top: 20px;">
      <template #header>
        <span>API接口信息</span>
      </template>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="接口地址">http://localhost:8080/api</el-descriptions-item>
        <el-descriptions-item label="状态">正常</el-descriptions-item>
        <el-descriptions-item label="最后同步时间">2024-06-05 10:30:00</el-descriptions-item>
        <el-descriptions-item label="数据版本">v1.0.0</el-descriptions-item>
      </el-descriptions>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const formRef = ref(null)

const form = ref({
  appKey: '',
  secret: '',
  stockCycle: 7,
  roiThreshold: 1.3
})

const rules = {
  appKey: [
    { required: true, message: '请输入抖店AppKey', trigger: 'blur' }
  ],
  secret: [
    { required: true, message: '请输入抖店Secret', trigger: 'blur' }
  ],
  stockCycle: [
    { required: true, message: '请输入备货周期', trigger: 'blur' },
    { type: 'number', min: 1, max: 90, message: '备货周期应在1-90天之间', trigger: 'blur' }
  ],
  roiThreshold: [
    { required: true, message: '请输入ROI预警阈值', trigger: 'blur' },
    { type: 'number', min: 0.1, max: 10, message: 'ROI预警阈值应在0.1-10之间', trigger: 'blur' }
  ]
}

const handleSubmit = () => {
  formRef.value.validate((valid) => {
    if (valid) {
      console.log('表单数据:', form.value)
      alert('配置保存成功！')
    }
  })
}

const handleReset = () => {
  formRef.value.resetFields()
}
</script>

<style scoped>
.setting {
  height: 100%;
}
</style>