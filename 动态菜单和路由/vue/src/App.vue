<template>
  <router-view/>
</template>
<script setup>
    import basicStore  from './store/index';
    const store = basicStore;
    if (sessionStorage.getItem('token')) {
        // 防止刷新页面后动态路由消失
        store.dispatch("AddDynamicRoute");
    }
</script>

<style lang="scss">
#app {
  font-family: Avenir, Helvetica, Arial, sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
  text-align: center;
  color: #2c3e50;
}

nav {
  padding: 30px;

  a {
    font-weight: bold;
    color: #2c3e50;

    &.router-link-exact-active {
      color: #42b983;
    }
  }
}
</style>
