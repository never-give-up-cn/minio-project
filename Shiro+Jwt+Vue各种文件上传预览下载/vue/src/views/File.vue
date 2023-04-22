<template>
    <div>
        <div style="margin: 10px 0">
            <el-input style="width: 200px" placeholder="请输入名称" suffix-icon="el-icon-search" v-model="name"></el-input>
            <el-button class="ml-5" type="primary" @click="load">搜索</el-button>
            <el-button type="info" @click="reset">重置</el-button>
        </div>
        <div style="margin: 10px 0">
            <el-button type="primary" @click="showUploadDialog" class="ml-5">点击上传 <i class="el-icon-top"></i>
            </el-button>
            <el-popconfirm
                    class="ml-5"
                    confirm-button-text='确定'
                    cancel-button-text='我再想想'
                    icon="el-icon-info"
                    icon-color="red"
                    title="您确定批量删除这些数据吗？"
                    @confirm="delBatch"
            >
                <el-button type="danger" slot="reference">批量删除 <i class="el-icon-remove-outline"></i></el-button>
            </el-popconfirm>

        </div>
        <el-table :data="tableData" border stripe :header-cell-class-name="'headerBg'"
                  @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55"></el-table-column>
            <el-table-column prop="id" label="ID" width="80"></el-table-column>
            <el-table-column prop="name" label="文件名称"></el-table-column>
            <el-table-column prop="type" label="文件类型"></el-table-column>
            <el-table-column prop="size" label="文件大小(kb)"></el-table-column>
            <el-table-column label="预览">
                <template slot-scope="scope">
                    <el-button type="primary" @click="lookonline(scope.row.url)">预览</el-button>
                </template>
            </el-table-column>
            <el-table-column label="下载">
                <template slot-scope="scope">
                    <el-button type="primary" @click="download(scope.row.url)">下载</el-button>
                </template>
            </el-table-column>
            <el-table-column label="启用">
                <template slot-scope="scope">
                    <el-switch v-model="scope.row.enable" active-color="#13ce66" inactive-color="#ccc"
                               @change="changeEnable(scope.row)"></el-switch>
                </template>
            </el-table-column>
            <el-table-column label="操作" width="200" align="center">
                <template slot-scope="scope">
                    <el-popconfirm
                            class="ml-5"
                            confirm-button-text='确定'
                            cancel-button-text='我再想想'
                            icon="el-icon-info"
                            icon-color="red"
                            title="您确定删除吗？"
                            @confirm="del(scope.row.id)"
                    >
                        <el-button type="danger" slot="reference">删除 <i class="el-icon-remove-outline"></i></el-button>
                    </el-popconfirm>
                </template>
            </el-table-column>
        </el-table>

        <div style="padding: 10px 0">
            <el-pagination
                    @size-change="handleSizeChange"
                    @current-change="handleCurrentChange"
                    :current-page="pageNum"
                    :page-sizes="[2, 5, 10, 20]"
                    :page-size="pageSize"
                    layout="total, sizes, prev, pager, next, jumper"
                    :total="total">
            </el-pagination>
        </div>

        <el-dialog title="批量上传" :visible.sync="fileTableVisible">
            <el-upload action=""
                       :show-file-list="false" :multiple="true"
                       :auto-upload="false"
                       :on-change="handleFileChange"
                       :on-success="handleFileUploadSuccess" style="display: inline-block">
                <el-button type="primary" class="ml-5">选择文件 <i class="el-icon-top"></i></el-button>
            </el-upload>
            <el-button type="primary" plain @click="startUpload" style="margin-left: 10px">开始上传</el-button>
            <el-table :data="uploadFilesList" style="width: 100%">
                <el-table-column prop="name" :show-overflow-tooltip="true" label="名称">
                    <template slot-scope="scope">
                        <i style="color:#409EFF" class=" el-icon-s-order"/>{{ scope.row.name }}
                    </template>
                </el-table-column>
                <el-table-column prop="name" label="是否成功" width="300">
                    <template slot-scope="scope">
                        <template v-if="scope.row.status==='success'">上传成功！</template>
                        <template v-else-if="scope.row.status==='error'">上传失败!</template>
                        <el-progress v-else :percentage="scope.row.progress"/>
                    </template>
                </el-table-column>
                <el-table-column width="120" prop="size" label="大小"/>
                <el-table-column prop="name" width="180" :show-overflow-tooltip="true" label="功能">
                    <template slot-scope="scope">
                        <el-button type="primary" size="mini" @click="deleteFile(scope.row)">移除</el-button>
                    </template>
                </el-table-column>
            </el-table>
        </el-dialog>
    </div>
</template>

<script>
    import axios from 'axios'

    export default {
        name: "File",
        data() {
            return {
                uploadFilesList: [],
                fileTableVisible: false,
                uploadHeaders: localStorage.getItem("token")?JSON.parse(localStorage.getItem("token")):'',
                tableData: [],
                name: '',
                multipleSelection: [],
                pageNum: 1,
                pageSize: 10,
                total: 0,
                headers: localStorage.getItem('token')
            }
        },
        created() {
            this.load()
        },
        methods: {
            showUploadDialog() {
                //如果有文件没有上传成功就保留这个文件，这样下次打开弹框还有记录
                this.uploadFilesList = this.uploadFilesList.filter(item => item.status !== "success")
                this.fileTableVisible = true
            },
            handleFileChange(file) {
                const fileList = {}
                for (const key in file) {
                    fileList[key] = file[key]
                }
                // status:uploading、success、error 文件上传状态
                // progress 文件上传进度
                this.uploadFilesList.push({...fileList, progress: 0, status: 'uploading'})
            },
            deleteFile(file) {
                let deleteIndex = this.uploadFilesList.findIndex(item => item.name === file.name)
                this.uploadFilesList.splice(deleteIndex, 1)
                this.$message.info("移除成功")
            },
            startUpload() {
                this.uploadFilesList.filter(item => item.progress !== 100).forEach(item => {
                    this.httpRequest(item, parms => {
                        this.showProgress(item, parms)
                    })
                })
                if (this.uploadFilesList.filter(item => item.status !== "success")) {
                    this.$message.success("全部上传成功")
                    this.load()
                }
                this.$nextTick(()=>{
                    this.load()
                })
            },
            showProgress(file, parms) {
                const {progress, status} = parms
                const arr = [...this.uploadFilesList].map(items => {
                    if (items.uid === file.uid) {
                        items.progress = progress
                        items.status = status
                    }
                    return items
                })
                this.uploadFilesList = [...arr]
            },
            async httpRequest(file, callback) {
                let progress = 0
                const formData = new FormData()
                formData.append('file', file.raw) // 将文件添加到FormData对象中
                axios({
                    headers: {'Content-Type': 'multipart/form-data', 'token': this.uploadHeaders},
                    method: 'post',
                    url: 'http://localhost:9090/file/upload',
                    data: formData,
                    onUploadProgress: progressEvent => { // 获取文件上传进度 axios自带的
                        progress = (progressEvent.loaded / progressEvent.total * 100) | 0
                        callback({progress, status: 'uploading'})
                    }
                }).then(() => { // 成功状态
                    callback({progress, status: 'success'})
                }).catch(() => { // 失败状态
                    callback({progress, status: 'error'})
                })
            },
            load() {
                this.request.get("/file/page", {
                    params: {
                        pageNum: this.pageNum,
                        pageSize: this.pageSize,
                        name: this.name,
                    }
                }).then(res => {
                    this.tableData = res.data.records
                    this.total = res.data.total

                })
            },
            changeEnable(row) {
                this.request.post("/file/update", row).then(res => {
                    if (res.code === 200) {
                        this.$message.success("操作成功")
                    }
                })
            },
            del(id) {
                this.request.delete("/file/" + id).then(res => {
                    if (res.code === 200) {
                        this.$message.success("删除成功")
                        this.load()
                    } else {
                        this.$message.error("删除失败")
                    }
                })
            },
            handleSelectionChange(val) {
                this.multipleSelection = val
            },
            delBatch() {
                let ids = this.multipleSelection.map(v => v.id)  // [{}, {}, {}] => [1,2,3]
                if(ids.length===0){
                    this.$message.warning("请选择删除的文件")
                    return
                }
                this.request.post("/file/del/batch", ids).then(res => {
                    if (res.code === 200) {
                        this.$message.success("批量删除成功")
                        this.load()
                    } else {
                        this.$message.error("批量删除失败")
                    }
                })
            },
            reset() {
                this.name = ""
                this.load()
            },
            handleSizeChange(pageSize) {
                console.log(pageSize)
                this.pageSize = pageSize
                this.load()
            },
            handleCurrentChange(pageNum) {
                console.log(pageNum)
                this.pageNum = pageNum
                this.load()
            },
            handleFileUploadSuccess(res) {
                console.log(res)
                this.load()
            },
            download(url) {
                const filename = url.substring(url.lastIndexOf('/') + 1)
                // window.open(url)
                this.request({
                    method: 'get',
                    url: "/file/" + filename,
                    responseType: 'blob'
                }).then(res => {
                    const blob = new Blob([res]); //excel,pdf等
                    const href = URL.createObjectURL(blob); //创建新的URL表示指定的blob对象
                    const a = document.createElement("a"); //创建a标签
                    a.style.display = "none";
                    a.href = href; // 指定下载链接
                    a.download = filename; //指定下载文件名
                    a.click(); //触发下载
                    URL.revokeObjectURL(a.href); //释放URL对象
                })
            },
            lookonline(url) {
                window.open('http://127.0.0.1:8012/onlinePreview?url=' + encodeURIComponent(Base64.encode(url)));
            }
        }
    }
</script>

<style scoped>

</style>
