import axios from 'axios'
import router from "@/router";
import ElementUI from "element-ui";

import {Loading} from 'element-ui'
let loading;
function startLoading() {    //使用Element loading-start 方法
    loading = Loading.service({
        lock: true,
        text: '拼命加载中...',
        background:'rgba(255,255,255,0)',
    })
}
function endLoading() {    //使用Element loading-close 方法
    loading.close()
}
const request = axios.create({
    baseURL: `http://localhost:9090`,
    timeout: 30000,
})

// request 拦截器
// 可以自请求发送前对请求做一些处理
// 比如统一加token，对请求参数统一加密
request.interceptors.request.use(config => {
    config.headers['Content-Type'] = 'application/json;charset=utf-8';
    let user = localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : ""
    let token = localStorage.getItem("token") ? JSON.parse(localStorage.getItem("token")) : ""
    if (user) {
        config.headers['Authorization'] = token;  // 设置请求头
    }

    startLoading();

    return config
}, error => {
    return Promise.reject(error)
});

// response 拦截器
// 可以在接口响应后统一处理结果
request.interceptors.response.use(
    response => {
        endLoading();
        let res = response.data;
        // 如果是返回的文件
        if (response.headers === 'blob') {
            return res
        }
        // 兼容服务端返回的字符串数据
        if (typeof res === 'string') {
            res = res ? JSON.parse(res) : res
            console.log(res)
        }
        let refreshtoken = response.headers.refreshtoken
        if(refreshtoken){
            console.log(refreshtoken)
        }
        if(refreshtoken!==undefined&&refreshtoken!==""){
            localStorage.setItem("token",JSON.stringify(refreshtoken))
            console.log("token续期成功")
        }

        if (res.code === 401||res.code===403) {
            ElementUI.Message({
                message: res.msg,
                type: 'error'
            });
            router.replace("/login")
        }
        return res;
    },
    error => {
        console.log(error)
        let res = JSON.parse(error.request.response)
        console.log('err' + error) // for debug
        ElementUI.Message({
            message: res.msg,
            type: 'error'
        });
        if(res.code===401){
            router.replace("/login")
        }
        return Promise.reject(error)
    }
)


export default request

