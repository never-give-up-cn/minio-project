<template>
    <div class="home" style="height: 100vh;">
        <el-container style="height: 100vh;">
            <el-aside :width="sideWidth+'px'"
                      style="background-color: rgb(238, 241, 246);height: 100%;box-shadow: 2px 0 6px rgba(0,21,41,.35);">
                <el-menu style="height: 100%;overflow-x: hidden;"
                         background-color="rgb(48,65,86)"
                         text-color="#fff"
                         :collapse-transition="false"
                         :collapse="isCollapse"
                         router
                         :unique-opened="true"
                >
                    <div style="height: 60px;line-height: 60px;text-align: center;">
                        <img src="../assets/logo.png" style="width: 20px;position: relative;top: 5px" alt="">
                        <b style="color:white" v-show="logoText">后台管理系统</b>
                    </div>
                    <el-menu-item index="home">
                        <i class="el-icon-s-home"></i>
                        <span slot="title">主页</span>
                    </el-menu-item>
                    <el-submenu index="1">
                        <template slot="title">
                            <i class="el-icon-s-custom"></i>
                            <span>权限管理</span>
                        </template>
                        <el-menu-item index="user">
                            <i class="el-icon-user-solid"></i>
                            <span slot="title">用户管理</span>
                        </el-menu-item>
                        <el-menu-item index="role">
                            <i class="el-icon-coordinate"></i>
                            <span slot="title">角色管理</span>
                        </el-menu-item>
                        <el-menu-item index="menu">
                            <i class="el-icon-menu"></i>
                            <span slot="title">菜单管理</span>
                        </el-menu-item>
                    </el-submenu>
                </el-menu>
            </el-aside>

            <el-container>
                <el-header style="font-size: 12px;border-bottom: 1px solid #ccc;line-height: 60px;display: flex">
                    <div style="flex: 9; font-size: 20px">
                        <span :class="collapseBtnClass" style="cursor: pointer" @click="collapse"></span>
                    </div>
                    <el-dropdown  @command="handleCommand" style="width: 100px;cursor: pointer;flex:1">
                        <div style="display: inline-block">
                            <img :src="user.avatarUrl" alt=""
                                 style="width: 30px; border-radius: 50%; position: relative; top: 10px; right: 5px">
                            <span >{{ user.nickname }}</span><i class="el-icon-arrow-down" style="margin-left: 5px"></i>
                        </div>
                        <el-dropdown-menu  slot="dropdown">
                            <el-dropdown-item command="toPerson">
                                <span style="display:inline-block;width:100%;text-decoration: none;">个人信息</span>
                            </el-dropdown-item>
                            <el-dropdown-item command="toEditPassword">
                                <span style="display:inline-block;width:100%;text-decoration: none">修改密码</span>
                            </el-dropdown-item>
                            <el-dropdown-item command="signOut">
                                <span style="display:inline-block;width:100%;text-decoration: none">退出</span>
                            </el-dropdown-item>
                        </el-dropdown-menu>
                    </el-dropdown>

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

    import store from '../store'
    import {resetRouter} from "@/router";

    export default {
        name: 'Manage',
        data() {
            return {
                user: localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")) : {},
                menuList: [],
                collapseBtnClass: 'el-icon-s-fold',
                isCollapse: false,//是否隐藏导航栏
                sideWidth: 200,//隐藏后导航栏的宽度
                logoText: true,//是否隐藏项目名称
            }
        },
        methods: {
            collapse() {
                this.isCollapse = !this.isCollapse
                if (this.isCollapse) { //隐藏导航栏
                    this.logoText = false
                    this.sideWidth = 64
                    this.collapseBtnClass = "el-icon-s-unfold"
                } else {
                    this.logoText = true
                    this.sideWidth = 200
                    this.collapseBtnClass = "el-icon-s-fold"
                }
            },
            handleCommand (command) {
                if(command ==="signOut"){
                    localStorage.clear()
                    this.$router.push('/login')
                }else if(command ==="toPerson"){
                    this.$router.replace('/person')
                }else if(command === "toEditPassword"){
                    this.$router.replace('/password')
                }
            },
            toPerson(){
                this.$router.replace('/person')
            },
            toEditPassword(){
                this.$router.replace('/password')
            },
        },
        //监控data中的数据变化
        watch: {
            '$store.state.avatarUrl'(newVal,oldVal){
                console.log("更新图片成功")
                this.user.avatarUrl = newVal
            },
        },
    }
</script>
<style scoped>
    /*子菜单悬停颜色*/
    .el-menu-item:hover {
        background-color: #001528 !important;
    }

    /*菜单父级悬停颜色*/
    .el-submenu /deep/ .el-submenu__title:hover {
        background-color: rgb(45, 61, 81) !important;
    }

    /*.el-menu-item.is-active {*/
    /*    background-color: #001528 !important;*/
    /*}*/
    /*子菜单的背景色*/
    .el-menu-item {
        background-color: #1F2D3D !important;
    }

</style>
