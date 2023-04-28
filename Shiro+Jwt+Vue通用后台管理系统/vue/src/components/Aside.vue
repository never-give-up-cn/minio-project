<template>

    <el-menu :default-openeds="opens"
             style="height: 100%;"
             background-color="rgb(48,65,86)"
             text-color="#fff"
             router
             :collapse-transition="false"
             :collapse="isCollapse"
             :unique-opened="true"
    >
        <div style="height: 60px;line-height: 60px;text-align: center;">
            <img src="../assets/logo.png" style="width: 20px;position: relative;top: 5px" alt="">
            <b style="color:white" v-show="logoTextShow">后台管理系统</b>
        </div>
        <!--菜单列表-->
<!--        <div v-for="item in menus" :key="item.id">-->
<!--            &lt;!&ndash;显示单个目录&ndash;&gt;-->
<!--            <div v-if="item.path">-->
<!--                <el-menu-item :index="item.path">-->
<!--                    <i :class="item.icon"></i>-->
<!--                    <span slot="title">{{ item.name }}</span>-->
<!--                </el-menu-item>-->
<!--            </div>-->
<!--            &lt;!&ndash;显示下拉型菜单&ndash;&gt;-->
<!--            <div v-else>-->
<!--                <el-submenu :index="item.id + ''">-->
<!--                    <template slot="title">-->
<!--                        <i :class="item.icon"></i>-->
<!--                        <span slot="title">{{ item.name }}</span>-->
<!--                    </template>-->
<!--                    <div  v-for="subItem in item.children" :key="subItem.id">-->
<!--                        <el-menu-item :index="subItem.path">-->
<!--                            <i :class="subItem.icon"></i>-->
<!--                            <span slot="title">{{ subItem.name }}</span>-->
<!--                        </el-menu-item>-->
<!--                    </div>-->
<!--                    <Aside :menus="item.children"></Aside>-->
<!--                </el-submenu>-->
<!--            </div>-->
<!--        </div>-->

        <menu-tree :menu-data="menus"></menu-tree>
    </el-menu>

</template>

<script>
    import MenuTree from "@/components/MenuTree";
    export default {
        name:"Aside",
        components: {MenuTree},
        props: {
            isCollapse: Boolean,
            logoTextShow: Boolean
        },
        data() {
            //这里存放数据
            return {
                menus: localStorage.getItem("menus") ? JSON.parse(localStorage.getItem("menus")) : [],
                opens: localStorage.getItem("menus") ? JSON.parse(localStorage.getItem("menus")).map(v => v.id + '') : []
            };
        },
    };
</script>
<style scoped>

</style>
