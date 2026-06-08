import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    component: () => import('@/layout/index.vue'),
    redirect: '/dashboard',
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('@/views/Dashboard.vue'),
        meta: { title: '首页大盘' }
      },
      {
        path: 'goods-roi',
        name: 'GoodsRoi',
        component: () => import('@/views/GoodsRoi.vue'),
        meta: { title: '单品投产' }
      },
      {
        path: 'stock',
        name: 'Stock',
        component: () => import('@/views/Stock.vue'),
        meta: { title: '智能备货' }
      },
      {
        path: 'after-sale',
        name: 'AfterSale',
        component: () => import('@/views/AfterSale.vue'),
        meta: { title: '异常售后' }
      },
      {
        path: 'setting',
        name: 'Setting',
        component: () => import('@/views/Setting.vue'),
        meta: { title: '参数配置' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  document.title = to.meta.title || '抖店运营后台'
  next()
})

export default router