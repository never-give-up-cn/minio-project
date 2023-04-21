import Vue from 'vue'
import Vuex from 'vuex'
import router  from "@/router";
Vue.use(Vuex)
import request from "@/utils/request";

export default new Vuex.Store({
  state: {
    uploadHeaders: localStorage.getItem("token") ? JSON.parse(localStorage.getItem("token")) : '',
    avatarUrl: localStorage.getItem("user") === null ? "" : JSON.parse(localStorage.getItem("user" || "[]")).avatarUrl
  },
  getters: {
  },
  mutations: {
    changeAvatarUrl() {
      let user = JSON.parse(localStorage.getItem("user"))
      console.log(this.state.avatarUrl)
      console.log(user.avatarUrl)
      this.state.avatarUrl = user.avatarUrl
    },
    logout() {
      request.post("/logout").then(res=>{
        if(res.code===200){
          this.$message.success("退出成功")
          //清空缓存
          localStorage.clear()
        }
      }).catch(err=>{
        console.log("出错")
      })
      router.replace("/login")
    },
  },
  actions: {
  },
  modules: {
  }
})
