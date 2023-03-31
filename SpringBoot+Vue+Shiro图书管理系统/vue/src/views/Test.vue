<!--<template>-->
<!--    <div>-->
<!--        <img src="https://open.weixin.qq.com/connect/qrconnect?appid=wxed9954c01bb89b47&scope=snsapi_login&redirect_uri=http://localhost:8160/auth/wx/callback&state=checkcode:a7a25e294bad4f19bd0fecb2b69675b2&login_type=jssdk&self_redirect=true&styletype=&sizetype=&bgcolor=&rst=" alt="二维码" />-->
<!--        -->
<!--    </div>-->
<!--</template>-->
<!--<template>-->
<!--    <div>-->
<!--        <div ref="qrcode"></div>-->
<!--    </div>-->
<!--</template>-->
<template>
    <div>
        <vue-wx-login appid="wxed9954c01bb89b47" scope="snsapi_login" theme="'black'"  redirect_uri="http://localhost:8160/auth/wx/callback" :href="'data:text/css;base64,LmltcG93ZXJCb3ggLnRpdGxlIHsNCiAgZGlzcGxheTogbm9uZTsNCn0NCi5pbXBvd2VyQm94IC5zdGF0dXMuc3RhdHVzX2Jyb3dzZXIgew0KICBkaXNwbGF5OiBub25lOw0KfQ0KLmltcG93ZXJCb3ggLnFyY29kZSB7DQogIGJvcmRlcjogbm9uZTsNCiAgd2lkdGg6IDIwMHB4Ow0KICBoZWlnaHQ6IDIwMHB4Ow0KfQ0KLmltcG93ZXJCb3ggLnN0YXR1c3sNCiAgZGlzcGxheTogbm9uZQ0KfQ=='"></vue-wx-login>
    </div>
</template>


<script>
    import VueWxLogin from 'vue-wxlogin'

    // 替换为自己的AppID和AppSecret

    export default {
        components: {
            VueWxLogin
        },
        props: {},
        data() {
            return {
                wxLogin: {
                    self_redirect:true,
                    id:"login_container",
                    appid: "wxed9954c01bb89b47",
                    scope: "snsapi_login",
                    redirect_uri: "http://localhost:8160/auth/wx/callback",
                    style: "",
                    href: ""
                }
            };
        },
        computed: {},

        watch: {},

        methods: {
        },
        //生命周期 - 创建完成（可以访问当前this实例）
        created() {
        },
        //生命周期 - 挂载完成（可以访问DOM元素）
        mounted() {
            // const qrcode = new QRCode(this.$refs.qrcode, {
            //     text: 'https://open.weixin.qq.com/connect/qrconnect?appid=wxed9954c01bb89b47&scope=snsapi_login&redirect_uri=http://localhost:8160/auth/wx/callback&state=checkcode:a7a25e294bad4f19bd0fecb2b69675b2&login_type=jssdk&self_redirect=true&styletype=&sizetype=&bgcolor=&rst=',
            //     width: 200,
            //     height: 200,
            //     colorDark: '#000000',
            //     colorLight: '#ffffff',
            //     correctLevel: QRCode.CorrectLevel.H
            // });
            // this.wxLogin = new WxLogin({
            //     id: 'wx-login-container',
            //     appid: 'your appid',
            //     scope: 'snsapi_login',
            //     redirect_uri: 'your redirect uri',
            //     state: ''
            // })
        },

        beforeCreate() {
        }, //生命周期 - 创建之前
        beforeMount() {
        }, //生命周期 - 挂载之前
        beforeUpdate() {
        }, //生命周期 - 更新之前
        updated() {
        }, //生命周期 - 更新之后
        beforeDestroy() {
        }, //生命周期 - 销毁之前
        destroyed() {
        }, //生命周期 - 销毁完成
        activated() {
        }, //如果页面有keep-alive缓存功能，这个函数会触发
    };
</script>
<style scoped>

</style>
