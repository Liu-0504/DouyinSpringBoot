<template>
  <div class="layout-container">
    <aside class="sidebar">
      <div class="logo">
        <span>抖店运营后台</span>
      </div>
      <nav class="nav-menu">
        <el-menu :default-active="activeMenu" class="el-menu-vertical-demo">
          <el-menu-item index="/dashboard" @click="navigate('/dashboard')">
            <el-icon><Monitor /></el-icon>
            <span>首页大盘</span>
          </el-menu-item>
          <el-menu-item index="/goods-roi" @click="navigate('/goods-roi')">
            <el-icon><TrendCharts /></el-icon>
            <span>单品投产</span>
          </el-menu-item>
          <el-menu-item index="/stock" @click="navigate('/stock')">
            <el-icon><ShoppingCart /></el-icon>
            <span>智能备货</span>
          </el-menu-item>
          <el-menu-item index="/after-sale" @click="navigate('/after-sale')">
            <el-icon><Ticket /></el-icon>
            <span>异常售后</span>
          </el-menu-item>
          <el-menu-item index="/setting" @click="navigate('/setting')">
            <el-icon><Setting /></el-icon>
            <span>参数配置</span>
          </el-menu-item>
        </el-menu>
      </nav>
    </aside>
    <main class="main-content">
      <header class="header">
        <div class="header-title">{{ currentTitle }}</div>
        <div class="header-right">
          <span>欢迎使用</span>
        </div>
      </header>
      <div class="content-wrapper">
        <router-view />
      </div>
    </main>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { Monitor, TrendCharts, ShoppingCart, Ticket, Setting } from '@element-plus/icons-vue'

const route = useRoute()
const router = useRouter()

const activeMenu = computed(() => route.path)

const currentTitle = computed(() => route.meta.title || '首页大盘')

const navigate = (path) => {
  router.push(path)
}
</script>

<style scoped>
.layout-container {
  display: flex;
  height: 100%;
}

.sidebar {
  width: 200px;
  background: #2a3f5f;
  color: #fff;
  display: flex;
  flex-direction: column;
}

.logo {
  padding: 20px;
  font-size: 16px;
  font-weight: bold;
  border-bottom: 1px solid rgba(255, 255, 255, 0.1);
}

.nav-menu {
  flex: 1;
  padding-top: 20px;
}

.el-menu-vertical-demo {
  background: transparent;
  border-right: none;
}

.el-menu-item {
  color: #bfcbd9;
}

.el-menu-item:hover {
  background: rgba(255, 255, 255, 0.1);
}

.el-menu-item.is-active {
  background: #1890ff;
  color: #fff;
}

.main-content {
  flex: 1;
  display: flex;
  flex-direction: column;
  background: #f0f2f5;
}

.header {
  height: 60px;
  background: #fff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0 20px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.1);
}

.header-title {
  font-size: 18px;
  font-weight: bold;
  color: #303133;
}

.header-right {
  color: #606266;
}

.content-wrapper {
  flex: 1;
  padding: 20px;
  overflow-y: auto;
}
</style>