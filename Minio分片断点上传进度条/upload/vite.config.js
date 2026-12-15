import {
	fileURLToPath,
	URL
} from 'node:url'

import {
	defineConfig
} from 'vite'
import vue from '@vitejs/plugin-vue'

// https://vitejs.dev/config/
export default defineConfig({
	server: {
		host: '0.0.0.0',
		port: 80, // 是否开启 https 
		https: false,
		cors: true,
		proxy: {
		  "/spms": {
		    target: "http://192.168.1.121:8552/", /* 测试根域名 */
		    // target: "http://192.168.1.100:8552/", /* 测试根域名 */
		    // target: "http://192.168.1.23:8552/", /* 测试根域名 */
		    changeOrigin: true,
		    secure: true,
		    rewrite: (path) => path.replace(/^\/spms/, "")
		  }
		}
	},
	plugins: [
		vue(),
	],
	resolve: {
		alias: {
			'@': fileURLToPath(new URL('./src', import.meta.url))
		}
	}
})