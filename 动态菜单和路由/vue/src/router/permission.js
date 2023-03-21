import router from './index';

// 路由拦截
router.beforeEach((to, from, next) => {
    const token = sessionStorage.getItem('token');

    if (token) {
        console.log(router.options.routes)
        // 是否有该路径
        if (to.matched.length > 0 || from.path !== '/') {
            console.log(1)
            next();
        } else {
            // 防止页面刷新
            if (from.path == '/' && to.matched.length <= 0) {
                console.log(2)
                next(to.path);
            } else {
                next('/404');
            }
        }
    } else {
        // 反正让你去登录页
        if (to.path == '/login') {
            console.log(3)
            next();
        } else {
            console.log(4)
            next('/login');
        }
    }
});
