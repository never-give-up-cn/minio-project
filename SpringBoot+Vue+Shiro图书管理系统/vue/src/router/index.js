import Vue from 'vue'
import Router from 'vue-router'
import store from '@/store/index'
// 导入刚才编写的组件

Vue.use(Router)

const router =  new Router({
  mode:"history",
  routes: [
    {
      path: '/home',
      name: 'Home',
      component: ()=>import('@/components/Home'),
      // home页面并不需要被访问
      redirect: '/index',
      children: [
        {
          path: '/index',
          name: 'AppIndex',
          component: ()=>import('@/components/home/AppIndex'),
          meta: {
            requireAuth: true
          }
        },
        {
          path: '/library',
          name: 'Library',
          component: ()=>import('@/components/library/LibraryIndex'),
          meta: {
            requireAuth: true
          }
        }
      ]
    },
    // 下面都是固定的写法
    {
      path: '/login',
      name: 'Login',
      component: ()=>import('@/components/Login')
    },
    {
      path: '/register',
      name: 'Register',
      component: ()=>import('@/components/Register')
    },
    {
      path: '/test',
      name: 'Test',
      component: ()=>import('@/views/Test')
    },

  ]
})

router.beforeEach((to, from, next) => {
      if (to.meta.requireAuth) {
        console.log(1)
        if (store.state.user.username) {
          console.log(2)
          next()
        } else {
          console.log(3)
          next({
            path:"/login",
            redirect:to.fullPath
          })
        }
      } else {
        console.log(4)
        next()
      }
    }
)

export default router
