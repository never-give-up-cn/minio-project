<template>
    <div style="background: aqua">
        <h1>HelloWorld</h1>
    </div>
</template>

<script setup>
    import store  from '@/store';
    import { useRouter } from 'vue-router';
    import { getCurrentInstance } from 'vue'

    const router = useRouter();
    //const {proxy}:any = getCurrentInstance();//获取公共方法

    //登录成功后
    sessionStorage.setItem('token', 'afjskafjksafjsk');
    store.dispatch("AddDynamicRoute"); // 获取菜单
    router.push({ name: 'homeIndex' });


</script>
<style scoped>

</style>
