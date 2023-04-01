<template>
    <div class="wrapper">
        <el-form :model="form" :rules="rules" label width=" 80px" class="login-box" status-icon
                 style="background-color: #fff;border-radius: 10px;position: relative;top:100px" ref="loginForm">
            <h3 class="login-title">欢迎登录</h3>
            <el-form-item prop="username">
                <el-input prefix-icon="el-icon-user" type="text" placeholder=" 请输入用户名" v-model="form.username"/>
            </el-form-item>
            <el-form-item prop="password">
                <el-input prefix-icon="el-icon-lock" type="password" placeholder=" 请输入密码" v-model=" form.password"/>
            </el-form-item>
<!--            <el-form-item>-->
<!--                <p>验证码</p>-->
<!--                <p>-->
<!--                    <img :src="checkcode_img"/>-->
<!--                    <el-input type="text" name="checkcode" v-model="usernamejson.checkcode"/>-->
<!--                    <el-input type="hidden" name="checkcodekey" v-model="usernamejson.checkcodekey"/>-->
<!--                </p>-->
<!--            </el-form-item>-->
            <el-form-item style="text-align: center">
                <el-button style="width: 100%" type="primary" v-on:click="onSubmit('loginForm')">登录</el-button>

            </el-form-item>
            <span >
                <a @click="wechatLogin" href="javascript:void(0);"><img src="../assets/img/weixin.png" width="40" height="40"/></a>
                <a style="margin-left: 10px" href='/wxsign.html'><img src="../assets/img/QQ.png" width="40" height="40"/></a>
                <a style="margin-left: 10px" href='/wxsign.html'><img src="../assets/img/gitee.png" width="40" height="40"/></a>
                <el-link style="position: relative;left: 150px;bottom:10px" type="primary" v-on:click="$router.push('/register')">立即注册</el-link>
            </span>
        </el-form>
        <el-dialog
                title="温馨提示"
                :visible.sync="dialogVisible"
                width="30%"
                :before-close="handleClose">
            <span>请输入用户名和密码</span>
            <span slot="footer" class="dialog-footer">
<el-button type="primary" @click="dialogVisible = false">确 定</el-button>
      </span>
        </el-dialog>
    </div>
</template>
<script>
    import {getToken} from "@/api/login";

    export default {
        name: "Login",
        data() {
            return {
                usernamejson:{
                    username: '',
                    grant_type:'password',
                    client_secret:'112233',
                    client_id:'client'
                },
                form: {
                    username:'admin',
                    password:'123',
                    checkcode:'',
                    checkcodekey:'',
                    authType:'password'
                },
// 表单验证， 需要在el-form-item- 元素中增加prop属性
                rules: {
                    username: [{required: true, message: '账号不可为空', trigger: 'blur'}],
                    password: [{required: true, message: '密码不可为空', trigger: 'blur'}]
                },
//对话框显示和隐藏
                dialogVisible: false
            }
        },
        methods: {
            wechatLogin(){
                window.location.href = `
          	https://open.weixin.qq.com/connect/qrconnect
			?appid=wxed9954c01bb89b47
			&redirect_uri=http://localhost:8160/wx/callback
			&response_type=code
			&scope=snsapi_login`
                console.log("11")
            },
            handleClose: function () {
                console.log("Handle Close，空函数");
            },
            onSubmit(formName) {
                this.usernamejson.username = JSON.stringify(this.form)
                //为表单绑定验证功能
                this.$refs [formName].validate((valid) => {
                    if (valid) {
                        getToken(this.usernamejson).then(res=>{
                            if(res){
                                localStorage.setItem("token",res.access_token)
                                this.$router.replace("/index")
                            }


                        })

                    } else {
                        this.dialogVisible = true;
                        return false;
                    }
                });
            },

        },
        created() {
            console.log("dfafasfsadf")
        }
    }
</script>
<style scoped>
    .wrapper {
        height: 100vh;
        background-image: linear-gradient(to bottom right, #FC466B, #3F5EFB);
        overflow: hidden;
    }

    .login-box {
        border: 1px solid #DCDFE6;
        width: 350px;
        margin: 50px auto;
        padding: 35px 35px 15px 35px;
        border-radius: 5px;
        -webkit-border-radius: 5px;
        -moz-border-radius: 5px;
        box-shadow: 0 0 25px #909399;
    }

    .login-title {
        text-align: center;
        margin: 0 auto 40px auto;
        color: #303133;
    }
</style>
