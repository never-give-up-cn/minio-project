import Vue from 'vue'
import Vuex from 'vuex'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    user: {
      username: sessionStorage.getItem('user' || '[]') == null ? '' : JSON.parse(sessionStorage.getItem('user' || '[]')).username
    }
  },
  getters: {
    GET_USER(state){
      return state.user.username
    }
  },
  mutations: {
    setUser (state, user) {
      state.user = user
      //sessionStorage.setItem('user', JSON.stringify(user))
    }
  },
  actions: {
  },
  modules: {
  }
})
