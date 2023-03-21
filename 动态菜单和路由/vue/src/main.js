import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
import store from './store';
import './router/permission'; // 路由守卫

createApp(App).use(store).use(router).mount('#app')
