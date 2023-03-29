import Vue from 'vue'
import VueRouter from 'vue-router'

Vue.use(VueRouter)

// 解决ElementUI导航栏中的vue-router在3.0版本以上重复点菜单报错问题
const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
    return originalPush.call(this, location).catch(err => err)
}

const routes = [
    {
        path: '/',
        component: () => import('../views/Manage.vue'),
        redirect: "/home",
        children: [
            {path: 'home', name: '首页', component: () => import('../views/Home.vue')},
            {
                path: 'sys',
                name: '系统管理',
                redirect: 'user',
                component: () => import('../layout/index.vue'),
                children: [
                    {
                        path: '/user',
                        name: '用户管理',
                        component: () => import('../views/User.vue')
                    },
                    {
                        path: '/file',
                        name: '文件管理',
                        component: () => import('../views/File.vue')
                    },
                    {
                        path: '/role',
                        name: '文件管理',
                        component: () => import('../views/Role.vue')
                    },
                    {
                        path: '/menu',
                        name: '菜单管理',
                        component: () => import('../views/Menu.vue')
                    },
                ]
            },
            {
                path: '/person',
                name: 'Person',
                component: () => import('../views/Person.vue')
            },
        ]
    },
    {
        path: '/login',
        name: 'Login',
        component: () => import('../views/Login.vue')
    },
    {
        path: '/register',
        name: 'Register',
        component: () => import('../views/Register.vue')
    },

]

const router = new VueRouter({
    mode: 'history',
    base: process.env.BASE_URL,
    routes
})

export default router
