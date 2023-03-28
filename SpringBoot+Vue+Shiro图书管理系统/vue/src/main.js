import Vue from 'vue'
import App from './App'
import router from './router'
import ElementUI from 'element-ui';
import 'element-ui/lib/theme-chalk/index.css';
import './assets/gloable.css';
import request from "@/util/request";
import store from './store/index'
// 设置反向代理，前端请求默认发送到 http://localhost:8443/api
Vue.use(ElementUI);

// 全局注册，之后可在其他组件中通过 this.$axios 发送数据
Vue.config.productionTip = false
Vue.prototype.request = request
/* eslint-disable no-new */
//runtime

new Vue({
  router,
  store,
  render: h => h(App)
}).$mount("#app")


