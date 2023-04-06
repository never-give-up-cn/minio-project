<template>
    <div style="text-align: center;position: relative;top: 100px">
        <h1>欢迎{{ user.username }}来到首页</h1>
        <div style="margin: 20px">
            <el-button type="primary" @click="getUserInfo">查询用户信息</el-button>
            <el-button type="danger" @click="logout">退出登录</el-button>
        </div>
        <div style="width: 600px; height:100px;margin: 40px auto">
            <el-descriptions title="作者信息">
                <el-descriptions-item label="昵称">{{ user.nickname }}</el-descriptions-item>
                <el-descriptions-item label="CSDN">
                    <el-link v-show="user.url" :href=user.url type="success">主页地址</el-link>
                </el-descriptions-item>
                <el-descriptions-item label="居住地">{{ user.address }}</el-descriptions-item>
                <el-descriptions-item label="简介">
                    <el-tag size="small">{{ user.text }}</el-tag>
                </el-descriptions-item>
                <el-descriptions-item label="联系qq">{{ user.qq }}</el-descriptions-item>
            </el-descriptions>
        </div>

    </div>
</template>

<script>
    import {getUser} from "@/api/login";
    import Cookies from 'js-cookie'

    export default {
        name: "Index",
        data() {
            return {
                user: {
                    username: '',
                    nickname: '',
                    qq: '',
                    address: '',
                    url: '',
                    text: ''
                }
            }
        },
        methods: {
            getUserInfo() {
                const user = JSON.parse(localStorage.getItem("user"))
                this.user.nickname = user.nickName
                console.log(user)
            },
            logout() {
                localStorage.clear()
                Cookies.remove("username");
                Cookies.remove("password");
                Cookies.remove("token");
                this.$router.replace("/login")
            },
        },
        created() {
            getUser().then(res => {
                console.log(res)
                // if (res.code!==401) {
                //     this.user.username = JSON.parse(res.data).username
                //     localStorage.setItem("user", res.data)
                // }
            }).catch(res=>{
                // console.log(res)
                // this.$message.error(res.response.data.msg)
                console.log(res)
                this.$message.error("没有权限")
                this.$router.replace("/login")
            })
            //this.user.username = localStorage.getItem("user") ? JSON.parse(localStorage.getItem("user")).username : ''
        },
    }
</script>
<style scoped>

</style>
