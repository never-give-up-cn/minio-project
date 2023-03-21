import { createRouter, createWebHashHistory, RouteRecordRaw } from 'vue-router';
import layout from '@/views/layout/index.vue';

const routes = [
  {
    path: '/',
    redirect: '/home/index'
  },
  {
    path: '/home',
    name: 'home',
    component: layout,
    meta: { title: '首页1' },
    redirect: '/home/homeIndex',
    children: [
      {
        path: 'index',
        name: 'homeIndex',
        component: () => import('../views/home/index.vue'),
        meta: { title: '首页' }
      }
    ]
  },
  {
    path: '/login',
    name: 'login',
    component: () => import('../views/login/index.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/404',
    name: '404',
    component: () => import('../views/errorPage/404.vue'),
    meta: { title: '404' }
  }
];

const router = createRouter({
  history: createWebHashHistory(),
  routes
});

export default router;
