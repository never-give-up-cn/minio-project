import router from './index';
import {routes} from './test'
const routerlist = [...routes]
// 将后端菜单数据与前端路由匹配
const dealWithRoute = (use, all=routerlist) => {
    const resul = [];
    all.forEach((aa) => {
        use.forEach((bb) => {
            // 这匹配值根据后台传的值来定
            if (bb.path == aa.name) {
                if (bb.childer && bb.childer > 0) {
                    dealWithRoute(bb.childer, aa.childer);
                }
                resul.push(aa);
            }
        });
    });
    addDynamicRoute(resul);
};

// 添加动态路由,parent默认为home是首页最外层的路由name名
const addDynamicRoute = (useroute, parent = 'home') => {
    for (let i = 0; i < useroute.length; i++) {
        if (useroute[i].childer && useroute[i].childer.length > 0) {
            router.addRoute(parent, useroute[i]);
            // 递归添加动态路由
            addDynamicRoute(useroute[i].childer, useroute[i].name);
        } else {
            router.addRoute(parent, useroute[i]);
        }
    }
};

export default dealWithRoute;
