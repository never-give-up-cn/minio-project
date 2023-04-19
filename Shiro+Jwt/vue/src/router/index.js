import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    redirect:'/home',
    name: 'home',
    component: () => import('@/views/HomeView.vue'),
  },
  {
    path: '/home',
    name: 'home',
    component: () => import('@/views/HomeView.vue'),
    children:[
      {
        path: '/user',
        name: 'User',
        component: () => import('@/views/User.vue'),
      },
    ]
  },
  {
    path: '/login',
    name: 'login',
    component: () => import("@/views/Login.vue")
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import("@/views/Register.vue")
  },
  {
    path: '*',
    name: '404',
    component: () => import('@/views/404.vue')
  }
]

const router = new VueRouter({
  mode: 'history',
  routes
})

// 检查是否存在于免登陆白名单
function inWhiteList(toPath) {
  const whiteList = ['/login', '/register', '/404']
  const path = whiteList.find((value) => {
    // 使用正则匹配
    const reg = new RegExp('^' + value)
    return reg.test(toPath)
  })
  return !!path
}

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem("token")
  if (inWhiteList(to.path)) {
    next()
  } else {
    //用户已登录
    if (token) {
      next()
    } else {
      next(`/login`)
    }
  }
})


export default router
