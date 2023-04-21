import Vue from 'vue'
import Vuex from 'vuex'
import router  from "@/router";
Vue.use(Vuex)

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
      //清空缓存
      localStorage.clear()
      router.replace("/login")
    },
  },
  actions: {
  },
  modules: {
  }
})
