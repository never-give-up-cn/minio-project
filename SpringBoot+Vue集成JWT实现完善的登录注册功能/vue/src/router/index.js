import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

const routes = [
    {
        path: '/',
        redirect: '/index'
    },
    {
        path: '/login',
        name: 'Login',
        component: () =>import("@/views/Login.vue")
    },
    {
        path: '/register',
        name: 'Register',
        component: () =>import("@/views/Register.vue")
    },
    {
        path: '/index',
        name: 'Index',
        component: () =>import("@/views/Index.vue")
    },
    {
        path: '/404',
        component: () =>import("@/views/404Error.vue")
    }
]

const router = new VueRouter({
    routes,
    mode: "history"
})

// 检查是否存在于免登陆白名单
function inWhiteList(toPath) {
    const whiteList = ['/login','/register','/404']
    const path = whiteList.find((value) => {
        // 使用正则匹配
        const reg = new RegExp('^' + value)
        return reg.test(toPath)
    })
    return !!path
}

router.beforeEach((to, from, next) => {
    const token = sessionStorage.getItem("token")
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
