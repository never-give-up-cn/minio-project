import Vue from 'vue'
import VueRouter from 'vue-router'
import request from "@/util/request";

Vue.use(VueRouter)

const routes = [
    {
        path: '/',
        redirect: '/index'
    },
    {
        path: '/login',
        name: 'Login',
        component: () => import("@/views/Login.vue")
    },
    {
        path: '/register',
        name: 'Register',
        component: () => import("@/views/Register.vue")
    },
    {
        path: '/index',
        name: 'Index',
        component: () => import("@/views/Index.vue")
    },
]

const router = new VueRouter({
    routes,
    mode: "history"
})

// 检查是否存在于免登陆白名单
function inWhiteList(toPath) {
    const whiteList = ['/login', '/register', '/404','/wxsign.html']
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
        console.log("1")
        next()
    } else {
        console.log("2")
        //用户已登录
        if (token) {
            next()
        } else {
            next(`/login`)
        }
    }
})

export default router
