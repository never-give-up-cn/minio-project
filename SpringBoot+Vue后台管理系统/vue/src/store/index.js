import Vue from 'vue'
import Vuex from 'vuex'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    avatarUrl:localStorage.getItem("userInfo")===null ? "" : JSON.parse(localStorage.getItem("userInfo"||"[]")).avatarUrl
  },
  getters: {
  },
  mutations: {
    changeAvatarUrl(){
      let user = JSON.parse(localStorage.getItem("userInfo"))
      console.log(this.state.avatarUrl)
      console.log(user.avatarUrl)
      this.state.avatarUrl = user.avatarUrl
    }
  },
  actions: {
  },
  modules: {
  }
})
