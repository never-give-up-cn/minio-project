<template>
    <el-container>
        <el-aside style="width: 200px;margin-top: 20px">
            <switch></switch>
            <SideMenu @indexSelect="listByCategory" ref="sideMenu"></SideMenu>
        </el-aside>
        <el-main>
            <books class="books-area" ref="booksArea"></books>
        </el-main>
    </el-container>
</template>

<script>
    import SideMenu from './SideMenu'
    import Books from './Books'

    export default {
        name: 'AppLibrary',
        components: {Books, SideMenu},
        methods: {
            listByCategory () {
                var cid = this.$refs.sideMenu.cid
                var url = 'categories/' + cid + '/books'
                this.request.get(url).then(resp => {
                    if (resp && resp.code === 200) {
                        this.$refs.booksArea.books = resp.data
                    }
                })
            }
        }
    }
</script>

<style scoped>
    .books-area {
        width: 990px;
        margin:auto;
    }
</style>

