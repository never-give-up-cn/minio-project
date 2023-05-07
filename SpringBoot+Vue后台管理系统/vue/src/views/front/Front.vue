<template>
  <div>
<!--    头部-->
    <div style="display: flex; height: 60px; line-height: 60px; border-bottom: 1px solid #eee">
      <div style="width: 300px; display: flex; padding-left: 30px">
        <div style="width: 60px">
          <img src="../../assets/logo1.png" alt="" style="width: 50px; position: relative; top: 5px; right: 0">
        </div>
        <div style="flex: 1">欢迎来到xx系统</div>
      </div>
      <div style="flex: 1">
<!--        导航菜单-->
<!--        <ul style="list-style: none; background-color: 	#98FB98; ">-->
<!--          <li class="item">-->
<!--            <el-dropdown size="medium">-->
<!--              <span>更多菜单<i class="el-icon-arrow-down el-icon&#45;&#45;right"></i></span>-->
<!--              <el-dropdown-sysMenu slot="dropdown">-->
<!--                <el-dropdown-item icon="el-icon-plus">黄金糕</el-dropdown-item>-->
<!--                <el-dropdown-item>狮子头</el-dropdown-item>-->
<!--                <el-dropdown-item>螺蛳粉</el-dropdown-item>-->
<!--                <el-dropdown-item>双皮奶</el-dropdown-item>-->
<!--                <el-dropdown-item>蚵仔煎</el-dropdown-item>-->
<!--              </el-dropdown-sysMenu>-->
<!--            </el-dropdown>-->
<!--          </li>-->
<!--          <li class="item"><a href="/">菜单2</a></li>-->
<!--          <li class="item"><a href="/">菜单3</a></li>-->
<!--          <li class="item"><a href="/">菜单4</a></li>-->
<!--        </ul>-->

        <el-sysMenu :default-active="'1'" class="el-sysMenu-demo" mode="horizontal" router>
          <el-sysMenu-item index="/front/home">首页</el-sysMenu-item>
          <el-sysMenu-item index="/front/video">视频播放</el-sysMenu-item>
          <el-sysMenu-item index="/front/article">文章列表</el-sysMenu-item>
          <el-submenu index="2">
            <template slot="title">我的工作台</template>
            <el-sysMenu-item index="/front/item1">选项1</el-sysMenu-item>
            <el-sysMenu-item index="2-2">选项2</el-sysMenu-item>
            <el-sysMenu-item index="2-3">选项3</el-sysMenu-item>
            <el-submenu index="2-4">
              <template slot="title">选项4</template>
              <el-sysMenu-item index="2-4-1">选项1</el-sysMenu-item>
              <el-sysMenu-item index="2-4-2">选项2</el-sysMenu-item>
              <el-sysMenu-item index="2-4-3">选项3</el-sysMenu-item>
            </el-submenu>
          </el-submenu>
          <el-sysMenu-item index="3" disabled>消息中心</el-sysMenu-item>
          <el-sysMenu-item index="4"><a href="https://www.ele.me" target="_blank">订单管理</a></el-sysMenu-item>
        </el-sysMenu>
      </div>
      <div style="width: 200px">
        <div v-if="!sysUser.username" style="text-align: right; padding-right: 30px">
          <el-button @click="$router.push('/login')">登录</el-button>
          <el-button @click="$router.push('/register')">注册</el-button>
        </div>
        <div v-else>
          <el-dropdown style="width: 150px; cursor: pointer; text-align: right">
            <div style="display: inline-block">
              <img :src="sysUser.avatarUrl" alt=""
                   style="width: 30px; border-radius: 50%; position: relative; top: 10px; right: 5px">
              <span>{{ sysUser.nickname }}</span><i class="el-icon-arrow-down" style="margin-left: 5px"></i>
            </div>
            <el-dropdown-sysMenu slot="dropdown" style="width: 100px; text-align: center">
              <el-dropdown-item style="font-size: 14px; padding: 5px 0">
                <router-link to="/front/password">修改密码</router-link>
              </el-dropdown-item>
              <el-dropdown-item style="font-size: 14px; padding: 5px 0">
                <router-link to="/front/person">个人信息</router-link>
              </el-dropdown-item>
              <el-dropdown-item style="font-size: 14px; padding: 5px 0">
                <span style="text-decoration: none" @click="logout">退出</span>
              </el-dropdown-item>
            </el-dropdown-sysMenu>
          </el-dropdown>
        </div>
      </div>
    </div>

    <div style="width: 1000px; margin: 0 auto">
      <router-view @refreshUser="getUser" />
    </div>
  </div>
</template>

<script>
export default {
  name: "Front",
  data() {
    return {
      sysUser: localStorage.getItem("userInfo") ? JSON.parse(localStorage.getItem("userInfo")) : {}
    }
  },
  created() {

  },
  methods: {
    logout() {
      this.$store.commit("logout")
      this.$message.success("退出成功")
    },
    getUser() {
      let username = localStorage.getItem("userInfo") ? JSON.parse(localStorage.getItem("userInfo")).username : ""
      if (username) {
        // 从后台获取User数据
        this.request.get("/sysUser/username/" + username).then(res => {
          // 重新赋值后台的最新User数据
          this.sysUser = res.data
        })
      }
    }
  }
}
</script>

<style>
.item{
  display: inline-block;
  width: 100px;

  text-align: center;
  cursor: pointer
}
.item a {
  color: 	#1E90FF;
}
.item:hover{
  background-color: 	LightPink;
}
</style>
