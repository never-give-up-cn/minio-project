import Vue from 'vue'
import App from './App.vue'
import router from './router'
import store from './store'
import ElementUI from 'element-ui';
import 'element-ui/lib/theme-chalk/index.css';
import request from "@/utils/request";
import './assets/gloable.css';
import Loading from "@/utils/loading.js";
import  "./assets/fonts/iconfont.css";

Vue.prototype.$Loading = Loading;
Vue.config.productionTip = false
Vue.prototype.request = request
Vue.use(ElementUI,{size:"medium"});
new Vue({
  router,
  store,
  render: h => h(App)
}).$mount('#app')
