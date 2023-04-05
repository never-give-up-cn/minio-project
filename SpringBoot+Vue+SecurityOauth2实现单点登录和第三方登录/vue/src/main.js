import Vue from 'vue'
import App from './App.vue'
import router from './router'
import store from './store'
import ElementUI from 'element-ui';
import 'element-ui/lib/theme-chalk/index.css';
import './assets/gloable.css'
import request from "@/util/request";
import 'default-passive-events'
import '@/assets/iconfont/iconfont.css'
Vue.config.productionTip = false
Vue.prototype.request = request

//注册插件
Vue.use(ElementUI)
new Vue({
  router,
  store,
  render: h => h(App)
}).$mount('#app')

