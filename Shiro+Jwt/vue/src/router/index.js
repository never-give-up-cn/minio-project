import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
  {
    path: '/',
    redirect:'/home',
    name: 'home',
    component: () => import('@/views/Manage.vue'),
    children:[
      {
        path: '/home',
        name: 'Home',
        component: () => import('@/views/Home.vue'),
      },
      {
        path: '/user',
        name: '用户管理',
        component: () => import('@/views/User.vue'),
      },
      {
        path: '/role',
        name: '角色管理',
        component: () => import('@/views/Role.vue'),
      },
      {
        path: '/menu',
        name: '菜单管理',
        component: () => import('@/views/Menu.vue'),
      },
      {
        path: '/person',
        name: '个人信息',
        component: () => import('@/views/Person.vue'),
      },
      {
        path: '/password',
        name: '修改密码',
        component: () => import('@/views/Password.vue'),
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
