<template>
    <div class="home" style="height: 100%;">
        <el-container style="height: 100%;">
            <el-aside :width="sideWidth+'px'">
                <Aside :isCollapse="isCollapse" :logoTextShow="logoTextShow" />
            </el-aside>

            <el-container>
                <el-header style="border-bottom: 1px solid #ccc;">
                    <Header :collapseBtnClass="collapseBtnClass" @collapse="collapse" />
                </el-header>

                <el-main>
                    <router-view/>
                </el-main>
            </el-container>
        </el-container>
    </div>
</template>

<script>
    // @ is an alias to /src
    import HelloWorld from '@/components/HelloWorld.vue'
    import request from "@/util/request";
    import qs from 'qs'
    import Aside from '../components/Aside'
    import Header from '../components/Header'
    export default {
        name: 'HomeView',
        components:{Aside,Header},
        data() {
            return {
                collapseBtnClass: 'el-icon-s-fold',
                isCollapse: false,//是否隐藏导航栏
                sideWidth: 200,//隐藏后导航栏的宽度
                logoTextShow: true,//是否隐藏项目名称
            }
        },
        methods: {
            collapse() {
                this.isCollapse = !this.isCollapse
                if (this.isCollapse) { //隐藏导航栏
                    this.logoTextShow = false
                    this.sideWidth = 64
                    this.collapseBtnClass = "el-icon-s-unfold"
                } else {
                    this.logoTextShow = true
                    this.sideWidth = 200
                    this.collapseBtnClass = "el-icon-s-fold"
                }
            }
        },

    }
</script>
<style scoped>


</style>
