<template>
    <div class="home" style="height: 100%;">
        <el-container style="height: 100%;">
            <el-aside :width="sideWidth+'px'"
                      style="background-color: rgb(238, 241, 246);height: 100%;box-shadow: 2px 0 6px rgba(0,21,41,.35);">
                <el-menu style="height: 100%;overflow-x: hidden;"
                         background-color="rgb(48,65,86)"
                         text-color="#fff"
                         :collapse-transition="false"
                         :collapse="isCollapse"
                         :unique-opened="true"
                >
                    <div style="height: 60px;line-height: 60px;text-align: center;">
                        <img src="../assets/logo.png" style="width: 20px;position: relative;top: 5px" alt="">
                        <b style="color:white" v-show="logoText">后台管理系统</b>
                    </div>
                    <el-submenu index="1">
                        <template slot="title"><i class="el-icon-message"></i><span slot="title">导航一</span></template>
                        <el-menu-item-group>
                            <template slot="title">分组一</template>
                            <el-menu-item index="1-1">选项1</el-menu-item>
                            <el-menu-item index="1-2">选项2</el-menu-item>
                        </el-menu-item-group>
                        <el-menu-item-group title="分组2">
                            <el-menu-item index="1-3">选项3</el-menu-item>
                        </el-menu-item-group>
                        <el-submenu index="1-4">
                            <template slot="title">选项4</template>
                            <el-menu-item index="1-4-1">选项4-1</el-menu-item>
                        </el-submenu>
                    </el-submenu>
                    <el-submenu index="2">
                        <template slot="title"><i class="el-icon-menu"></i><span slot="title">导航二</span></template>
                        <el-menu-item-group>
                            <template slot="title">分组一</template>
                            <el-menu-item index="2-1">选项1</el-menu-item>
                            <el-menu-item index="2-2">选项2</el-menu-item>
                        </el-menu-item-group>
                        <el-menu-item-group title="分组2">
                            <el-menu-item index="2-3">选项3</el-menu-item>
                        </el-menu-item-group>
                        <el-submenu index="2-4">
                            <template slot="title">选项4</template>
                            <el-menu-item index="2-4-1">选项4-1</el-menu-item>
                        </el-submenu>
                    </el-submenu>
                    <el-submenu index="3">
                        <template slot="title"><i class="el-icon-setting"></i><span slot="title">导航三</span></template>
                        <el-menu-item-group>
                            <template slot="title">分组一</template>
                            <el-menu-item index="3-1">选项1</el-menu-item>
                            <el-menu-item index="3-2">选项2</el-menu-item>
                        </el-menu-item-group>
                        <el-menu-item-group title="分组2">
                            <el-menu-item index="3-3">选项3</el-menu-item>
                        </el-menu-item-group>
                        <el-submenu index="3-4">
                            <template slot="title">选项4</template>
                            <el-menu-item index="3-4-1">选项4-1</el-menu-item>
                        </el-submenu>
                    </el-submenu>
                </el-menu>
            </el-aside>

            <el-container>
                <el-header style="font-size: 12px;border-bottom: 1px solid #ccc;line-height: 60px;display: flex">
                    <div style="flex: 1; font-size: 20px">
                        <span :class="collapseBtnClass" style="cursor: pointer" @click="collapse"></span>
                    </div>
                    <el-dropdown style="width: 70px;cursor: pointer">
                        <span>王小虎</span><i class="el-icon-arrow-down" style="margin-left: 5px"></i>
                        <el-dropdown-menu slot="dropdown">
                            <el-dropdown-item>个人信息</el-dropdown-item>
                            <el-dropdown-item>退出</el-dropdown-item>
                        </el-dropdown-menu>
                    </el-dropdown>

                </el-header>

                <el-main>
                    <div style="margin-bottom: 30px">
                        <el-breadcrumb separator="/">
                            <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
                            <el-breadcrumb-item>用户管理</el-breadcrumb-item>
                        </el-breadcrumb>
                    </div>
                    <div style="margin: 10px 0">
                        <el-input style="width: 200px" placeholder="请输入名称" suffix-icon="el-icon-search"></el-input>
                        <el-input style="width: 200px" placeholder="请输入邮箱" suffix-icon="el-icon-message"
                                  class="ml-5"></el-input>
                        <el-input style="width: 200px" placeholder="请输入地址" suffix-icon="el-icon-position"
                                  class="ml-5"></el-input>
                        <el-button class="ml-5" type="primary">搜索</el-button>
                    </div>
                    <div style="margin: 10px 0">
                        <el-button type="primary">新增 <i class="el-icon-circle-plus-outline"></i></el-button>
                        <el-button type="danger">批量删除 <i class="el-icon-remove-outline"></i></el-button>
                        <el-button type="primary">导入 <i class="el-icon-bottom"></i></el-button>
                        <el-button type="primary">导出 <i class="el-icon-top"></i></el-button>
                    </div>

                    <el-table :data="tableData" border stripe :header-cell-style="{background:'#eee',color:'#000000'}">
                        <el-table-column prop="id" label="ID" width="80"></el-table-column>
                        <el-table-column prop="username" label="用户名" width="140"></el-table-column>
                        <el-table-column prop="nickname" label="昵称" width="120"></el-table-column>
                        <el-table-column prop="email" label="邮箱"></el-table-column>
                        <el-table-column prop="phonenumber" label="电话"></el-table-column>
                        <el-table-column prop="address" label="地址"></el-table-column>
                        <el-table-column label="操作" width="200" align="center">
                            <template slot-scope="scope">
                                <el-button type="success">编辑 <i class="el-icon-edit"></i></el-button>
                                <el-button type="danger">删除 <i class="el-icon-remove-outline"></i></el-button>
                            </template>
                        </el-table-column>
                    </el-table>
                    <div style="padding: 10px 0">
                        <el-pagination
                                @size-change="handleSizeChange"
                                @current-change="handleCurrentChange"
                                :current-page="pagequery.pageNum"
                                :page-sizes="[5, 10, 15, 20]"
                                :page-size="pagequery.pageSize"
                                layout="total, sizes, prev, pager, next, jumper"
                                :total="total">
                        </el-pagination>
                    </div>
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

    export default {
        name: 'HomeView',
        data() {
            return {
                collapseBtnClass: 'el-icon-s-fold',
                isCollapse: false,//是否隐藏导航栏
                sideWidth: 200,//隐藏后导航栏的宽度
                logoText: true,//是否隐藏项目名称
                tableData: [],
                total: 0,
                pagequery: {
                    pageNum: 1,
                    pageSize: 5,
                    username: "",
                }
            }
        },
        methods: {
            load() {
                request.get("/user/page?"+qs.stringify(this.pagequery)).then(res => {
                    this.total = res.total
                    this.tableData = res.data
                })
            },
            handleSizeChange(pageSize) {
                console.log(pageSize)
                this.pagequery.pageSize = pageSize
                this.load()
            },
            handleCurrentChange(pageNum) {
                console.log(pageNum)
                this.pagequery.pageNum = pageNum
                this.load()
            },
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
            }
        },
        created() {
            this.load()
        }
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
