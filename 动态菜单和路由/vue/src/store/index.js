import { createStore } from 'vuex'
import router from '@/router'
import dealWithRoute from '@/router/allrouter';
export default createStore({
    state: () => {
        return {
            MenuList: [], // 菜单数据
        };
    },
    // 相当于 vue 中的 computed 计算属性
    getters: {
    },
    // 相当于 vue 中的 methods 方法
    actions:{
        /* 获取菜单，添加动态路由 */
        AddDynamicRoute () {
            let nowmenulist = [];
            if (this.MenuList?.length > 0) {
                nowmenulist = this.MenuList;
            } else {
                // 通过接口拿菜单数据
                nowmenulist = [
                    {
                        icon: 'Menu',
                        name: '控制台',
                        path: 'homeIndex'
                    },
                    {
                        icon: 'Stopwatch',
                        name: '移动端商城',
                        path: 'aa'
                    },
                    {
                        icon: 'Ticket',
                        name: '少时诵诗书',
                        path: 'bb',
                        childer: [
                            {
                                icon: 'ShoppingCart',
                                name: '的点点滴滴',
                                path: 'bb/dd'
                            }
                        ]
                    },
                    {
                        icon: 'Reading',
                        name: '灌灌灌灌',
                        path: 'cc'
                    }
                ];
            }
            this.MenuList = nowmenulist;
            dealWithRoute(nowmenulist); // 将拿到的菜单去匹配生成动态路由
            return true
        },
    }
})
