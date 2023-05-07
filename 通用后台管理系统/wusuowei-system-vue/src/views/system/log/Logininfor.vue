<template>
    <div>
        <div style="margin: 10px 0">
            <el-form :model="pagequery" ref="queryForm" size="small" :inline="true" label-width="68px">
                <el-form-item label="登录地址" prop="ipaddr">
                    <el-input
                            v-model="pagequery.ipaddr"
                            placeholder="请输入登录地址"
                            clearable
                            style="width: 240px;"
                            @keyup.enter.native="handleQuery"
                    />
                </el-form-item>
                <el-form-item label="用户名称" prop="userName">
                    <el-input
                            v-model="pagequery.userName"
                            placeholder="请输入用户名称"
                            clearable
                            style="width: 240px;"
                            @keyup.enter.native="handleQuery"
                    />
                </el-form-item>
                <el-form-item label="状态" prop="status">
                    <el-select
                            v-model="pagequery.status"
                            placeholder="登录状态"
                            clearable
                            style="width: 240px"
                    >
                        <el-option
                                v-for="dict in dicts"
                                :key="dict.value"
                                :label="dict.label"
                                :value="dict.value"
                        />
                    </el-select>
                </el-form-item>
                <el-form-item label="登录时间">
                    <el-date-picker
                            v-model="pagequery.dateRange"
                            style="width: 240px"
                            value-format="yyyy-MM-dd HH:mm:ss"
                            type="daterange"
                            range-separator="-"
                            start-placeholder="开始日期"
                            end-placeholder="结束日期"
                            :default-time="['00:00:00', '23:59:59']"
                    ></el-date-picker>
                </el-form-item>
                <el-form-item>
                    <el-button type="primary" icon="el-icon-search" size="mini" @click="load">搜索</el-button>
                    <el-button icon="el-icon-refresh" size="mini" @click="reset">重置</el-button>
                </el-form-item>
            </el-form>
        </div>

        <div style="margin: 10px 0">
            <el-button type="primary" @click="handleAdd">新增 <i class="el-icon-circle-plus-outline"></i></el-button>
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

        <el-table ref="tables" border stripe :header-cell-style="{background:'#eee',color:'#000000'}" :data="tableData" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="访问编号" align="center" prop="infoId" />
            <el-table-column label="用户名称" align="center" prop="userName" :show-overflow-tooltip="true" sortable="custom" :sort-orders="['descending', 'ascending']" />
            <el-table-column label="登录地址" align="center" prop="ipaddr" width="130" :show-overflow-tooltip="true" />
            <el-table-column label="登录地点" align="center" prop="loginLocation" :show-overflow-tooltip="true" />
            <el-table-column label="浏览器" align="center" prop="browser" :show-overflow-tooltip="true" />
            <el-table-column label="操作系统" align="center" prop="os" />
            <el-table-column label="登录状态" align="center" prop="status">
                <template slot-scope="scope">
                    <el-tag type="success" v-if="scope.row.status==0">成功</el-tag>
                    <el-tag type="danger" v-else-if="scope.row.status==1">失败</el-tag>
                </template>
            </el-table-column>
            <el-table-column label="操作信息" align="center" prop="msg" :show-overflow-tooltip="true" />
            <el-table-column label="登录日期" align="center" prop="loginTime" sortable="custom" :sort-orders="['descending', 'ascending']" width="180">
                <template slot-scope="scope">
                    <span>{{ scope.row.loginTime }}</span>
                </template>
            </el-table-column>
        </el-table>
        <div style="padding: 10px 0">
            <el-pagination
                    @size-change="handleSizeChange"
                    @current-change="handleCurrentChange"
                    :current-page="pagequery.pageNum"
                    :page-sizes="[2, 5, 10, 20]"
                    :page-size="pagequery.pageSize"
                    layout="total, sizes, prev, pager, next, jumper"
                    :total="total">
            </el-pagination>
        </div>

        <el-dialog title="角色信息" :visible.sync="dialogFormVisible" width="30%">
            <el-form :model="form" label-width="80px" size="small" :rules="rules" ref="roleForm">
                <el-form-item prop="name" label="名称">
                    <el-input v-model="form.name" autocomplete="off"></el-input>
                </el-form-item>
                <el-form-item prop="roleKey" label="唯一标识">
                    <el-input v-model="form.roleKey" autocomplete="off"></el-input>
                </el-form-item>
                <el-form-item label="描述">
                    <el-input v-model="form.description" autocomplete="off"></el-input>
                </el-form-item>
            </el-form>
            <div slot="footer" class="dialog-footer">
                <el-button @click="dialogFormVisible = false">取 消</el-button>
                <el-button type="primary" @click="save">确 定</el-button>
            </div>
        </el-dialog>

        <el-dialog title="菜单分配" :visible.sync="menuDialogVis" width="30%">
            <el-tree
                    :props="props"
                    :data="menuData"
                    show-checkbox
                    node-key="id"
                    ref="tree"
                    :default-expanded-keys="expends"
                    :default-checked-keys="checks">
         <span class="custom-tree-node" slot-scope="{ node, data }">
            <span><i :class="data.icon"></i> {{ data.name }}</span>
         </span>
            </el-tree>
            <div slot="footer" class="dialog-footer">
                <el-button @click="menuDialogVis = false">取 消</el-button>
                <el-button type="primary" @click="saveRoleMenu">确 定</el-button>
            </div>
        </el-dialog>
    </div>
</template>

<script>
    import {getRolesPage,saveRole,delRoleById,delRolesByIds,saveRoleAndMenu,getMenusByRoleId} from '@/api/system/role'
    export default {
        name: "Role",
        data() {
            return {
                dicts: [{
                    value: '0',
                    label: '成功'
                }, {
                    value: '1',
                    label: '失败'
                }],
                tableData: [],
                total: 0,
                pagequery: {  //分页查询条件
                    pageNum: 1,
                    pageSize: 5,
                    name:''
                },
                form: {},
                dialogFormVisible: false,
                menuDialogVis: false,
                multipleSelection: [],
                menuData: [],
                props: {
                    label: 'name',
                },
                expends: [],
                checks: [],
                roleId: 0,
                roleFlag: '',
                ids: [],
                rules: {
                    name: [
                        {required: true, message: '请输入角色名称', trigger: 'blur'},
                    ],
                    roleKey: [
                        {required: true, message: '请输入昵称', trigger: 'blur'},
                    ],
                }
            }
        },
        methods: {
            load() {
                getRolesPage(this.pagequery).then(res => {
                    this.tableData = res.data.records
                    this.total = res.data.total
                    getAllMenusId().then(r => {
                        this.ids = r.data
                    })
                })
            },
            save() {
                this.$refs['roleForm'].validate((valid) => {
                    if (valid) {
                        saveRole(this.form).then(res => {
                            if (res.code === 200) {
                                this.$message.success("保存成功")
                                this.dialogFormVisible = false
                                this.load()
                            } else {
                                this.$message.error("保存失败")
                            }
                        })
                    } else {
                        this.$message.error("请填写完整角色信息")
                        return false;
                    }
                });
            },
            saveRoleMenu() {
                saveRoleAndMenu(this.roleId,this.$refs.tree.getCheckedKeys()).then(res => {
                    let localRoleId = JSON.parse(localStorage.getItem("sysUser")).role.map(k => k.id);
                    if (res.code === 200) {
                        this.$message.success("绑定成功")
                        this.menuDialogVis = false
                        // 操作管理员角色后需要重新登录
                        if (localRoleId.indexOf(this.roleId) >= 0) {
                            this.$store.commit("logout")
                        }

                    } else {
                        this.$message.error(res.msg)
                    }
                })
            },
            handleAdd() {
                this.dialogFormVisible = true
                this.form = {}
            },
            handleEdit(row) {
                this.form = JSON.parse(JSON.stringify(row))
                this.dialogFormVisible = true
            },
            del(id) {
                delRoleById(id).then(res => {
                    if (res.code === 200) {
                        this.$message.success("删除成功")
                        this.load()
                    } else {
                        if(res.msg!==''){
                            this.$message.error(res.msg)
                        }else{
                            this.$message.error("删除失败")
                        }
                    }
                })
            },
            handleSelectionChange(val) {
                console.log(val)
                this.multipleSelection = val
            },
            delBatch() {
                let ids = this.multipleSelection.map(v => v.id)  // [{}, {}, {}] => [1,2,3]
                if(ids.length===0){
                    this.$message.warning("请选择删除的角色")
                    return
                }
                delRolesByIds(ids).then(res => {
                    if (res.code === 200) {
                        this.$message.success("批量删除成功")
                        this.load()
                    } else {
                        if(res.msg!==''){
                            this.$message.error(res.msg)
                        }else{
                            this.$message.error("删除失败")
                        }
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
            selectMenu(role) {
                this.expends = []
                this.checks = []
                this.roleId = role.id
                this.roleFlag = role.flag

                // 请求菜单数据
                getMenus().then(res => {
                    this.menuData = res.data
                    // 把后台返回的菜单数据处理成 id数组
                    this.expends = this.menuData.map(v => v.id)
                })

                getMenusByRoleId(this.roleId).then(res => {
                    this.checks = res.data
                    this.$nextTick(() => {
                        setTimeout(() => {
                            this.ids.forEach(id => {
                                // 可能会报错：Uncaught (in promise) TypeError: Cannot read properties of undefined (reading 'setChecked')
                                //把选中父节点后默认全选的子节点取消选中
                                if(this.checks.indexOf(id)<0)
                                    this.$refs.tree.setChecked(id,false)
                            })
                            //设置延时，因为只有弹框渲染出来，才能通过this.$refs.tree取到组件
                        }, 3)

                    })
                })

                this.menuDialogVis = true
            },
        },
        created() {
            this.load()
        },

    }
</script>


<style>
    .headerBg {
        background: #eee !important;
    }
</style>
