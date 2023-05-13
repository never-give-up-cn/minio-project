<template>
  <div id="app">
<!--      <keep-alive :include="cachedViews">-->
          <router-view/>
<!--      </keep-alive>-->
  </div>
</template>
<script>
    export default {
        name: 'AppMain',
        computed: {
            cachedViews() {
                return this.$store.state.tagsView.cachedViews
            },
            key() {
                return this.$route.path
            }
        }
    }
</script>
<style lang="scss">

</style>
