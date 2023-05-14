<template>
    <div>
        <div style="margin: 10px 0">
            <el-form :model="pagequery" ref="queryForm" size="small" :inline="true" label-width="68px">
                <el-form-item label="菜单名称" prop="title">
                    <el-input
                            v-model="pagequery.menuName"
                            placeholder="请输入菜单名称"
                            clearable
                            style="width: 240px;"
                            @keyup.enter.native="handleQuery"
                    />
                </el-form-item>
                <el-form-item>
                    <el-button type="primary" icon="el-icon-search" size="mini" @click="load">搜索</el-button>
                    <el-button icon="el-icon-refresh" size="mini" @click="reset">重置</el-button>
                </el-form-item>
            </el-form>

        </div>

        <div style="margin: 10px 0">
            <el-button
                    type="primary"
                    plain
                    icon="el-icon-plus"
                    size="mini"
                    @click="handleAdd(null)"
            >新增</el-button>
            <el-popconfirm
                    class="ml-5"
                    confirm-button-text='确定'
                    cancel-button-text='我再想想'
                    icon="el-icon-info"
                    icon-color="red"
                    title="您确定批量删除这些数据吗？"
                    @confirm="delBatch"
            >
                <el-button  style="margin: 0 5px" size="mini" type="danger" icon="el-icon-delete" plain slot="reference">批量删除</el-button>
            </el-popconfirm>
        </div>

        <el-table ref="multipleTable" :data="tableData" border v-loading="loading"
                  @select="select"
                  @select-all="selectAll"
                  stripe row-key="id" default-expand-all @selection-change="handleSelectionChange" >
            <el-table-column type="selection" width="55"></el-table-column>
            <el-table-column prop="name" label="名称"></el-table-column>
            <el-table-column prop="path" label="url路径"></el-table-column>
            <el-table-column prop="pagePath" width="200" label="文件路径"></el-table-column>
            <el-table-column label="图标" class-name="fontSize18" align="center" label-class-name="fontSize12">
                <template slot-scope="scope">
                    <span :class="scope.row.icon"/>
                </template>
            </el-table-column>
            <el-table-column prop="description" label="描述" :show-overflow-tooltip="true"></el-table-column>
            <el-table-column prop="sortNum" label="顺序"></el-table-column>
            <el-table-column fixed="right" label="操作" width="300" align="center">
                <template slot-scope="scope">
                    <el-button
                            size="mini"
                            type="text"
                            v-if="!scope.row.path"
                            @click="handleAdd(scope.row.id)"
                            slot="reference"><i class="el-icon-plus"></i>新增子菜单
                    </el-button>
                    <el-button
                            size="mini"
                            type="text"
                            @click="handleEdit(scope.row)"
                            slot="reference"><i class="el-icon-edit"></i>编辑
                    </el-button>
                    <el-popconfirm
                            confirm-button-text='确定'
                            cancel-button-text='我再想想'
                            icon="el-icon-info"
                            icon-color="red"
                            title="您确定删除吗？"
                            @confirm="del(scope.row.id)"
                    >
                        <el-button style="margin: 0 10px" size="mini"
                                   type="text"
                                   slot="reference"><i class="el-icon-delete"></i>删除
                        </el-button>
                    </el-popconfirm>
                </template>
            </el-table-column>
        </el-table>

        <el-dialog title="菜单信息" :visible.sync="dialogFormVisible" width="30%">
            <el-form label-width="80px" size="small" :rules="rules" :model="form" ref="menuForm">
                <el-form-item prop="name" label="名称">
                    <el-input v-model="form.name" autocomplete="off" placeholder="测试"></el-input>
                </el-form-item>
                <el-form-item prop="path" label="url路径">
                    <el-input v-model="form.path" autocomplete="off" placeholder="/test"></el-input>
                </el-form-item>
                <el-form-item prop="pagePath" label="文件路径">
                    <el-input v-model="form.pagePath" autocomplete="off" placeholder="Test"></el-input>
                </el-form-item>
                <el-form-item prop="icon" label="图标">
                    <el-select clearable v-model="form.icon" placeholder="请选择" style="width: 100%">
                        <el-option v-for="item in options" :key="item.id" :label="item.name" :value="item.value">
                            <i :class="item.value" style="margin: 0px"/> {{ item.name }}
                        </el-option>
                    </el-select>
                </el-form-item>
                <el-form-item prop="permission" label="权限标识">
                    <el-input placeholder="例如：user:add" v-model="form.permission" autocomplete="off"></el-input>
                </el-form-item>
                <el-form-item label="顺序">
                    <el-input-number v-model="form.sortNum" :min="1" :max="999" label="描述文字"></el-input-number>
                </el-form-item>
                <el-form-item label="描述">
                    <el-input v-model="form.description" autocomplete="off"></el-input>
                </el-form-item>
            </el-form>
            <div slot="footer" class="dialog-footer">
                <el-button size="small" @click="dialogFormVisible = false">取 消</el-button>
                <el-button size="small" type="primary" @click="save">确 定</el-button>
            </div>
        </el-dialog>
    </div>
</template>

<script>

    import {getMenus, saveMenu, getMenusIcon, delMenuById, delMenusByIds} from '@/api/system/menu'
    import {saveUser} from "@/api/system/user";

    export default {
        name: "Menu",
        data() {
            return {
                // 遮罩层
                loading: true,
                tableData: [],
                total: 0,
                pagequery: {
                },
                form: {
                    sortNum: 100,
                },
                dialogFormVisible: false,
                ids:[],//删除传递id
                options: [],
                rules: {
                    name: [
                        {required: true, message: '请输入菜单名称', trigger: 'blur'},
                    ],
                    path: [
                        // {required: true, message: '请输入路径', trigger: 'blur'},
                        {pattern: /^\/.*$/, message: '请以斜杠开头'}
                    ],
                    pagePath: [
                        { required: true, message: '请输入文件路径', trigger: 'blur' },
                        {pattern: /^\/.*$/, message: '请以斜杠开头'}
                    ],
                    permission: [
                        {required: true, message: '请输入权限标识', trigger: 'blur'},
                    ],
                }
            }
        },
        created() {
            this.load()
        },
        methods: { // 当用户手动勾选全选 Checkbox 时触发的事件
            setChildren(children, type) {
                // 编辑多个子层级
                children.map(j => {
                    this.toggleSelection(j, type)
                    if (j.children) {
                        this.setChildren(j.children, type)
                    }
                })
            },
            // 选中父节点时，子节点一起选中取消
            select(selection, row) {
                const hasSelect = selection.some(el => {
                    return row.id === el.id
                })
                if (hasSelect) {
                    if (row.children) {
                        // 解决子组件没有被勾选到
                        this.setChildren(row.children, true)
                    }
                } else {
                    if (row.children) {
                        this.setChildren(row.children, false)
                    }
                }
            },
            toggleSelection(row, select) {
                if (row) {
                    this.$nextTick(() => {
                        this.$refs.multipleTable &&
                        this.$refs.multipleTable.toggleRowSelection(row, select)
                    })
                }
            },
            // 选择全部
            selectAll(selection) {
                // tabledata第一层只要有在selection里面就是全选
                const isSelect = selection.some(el => {
                    const tableDataIds = this.tableData.map(j => j.id)
                    return tableDataIds.includes(el.id)
                })
                // tableDate第一层只要有不在selection里面就是全不选
                const isCancel = !this.tableData.every(el => {
                    const selectIds = selection.map(j => j.id)
                    return selectIds.includes(el.id)
                })
                if (isSelect) {
                    selection.map(el => {
                        if (el.children) {
                            // 解决子组件没有被勾选到
                            this.setChildren(el.children, true)
                        }
                    })
                }
                if (isCancel) {
                    this.tableData.map(el => {
                        if (el.children) {
                            // 解决子组件没有被勾选到
                            this.setChildren(el.children, false)
                        }
                    })
                }
            },

            load() {
                this.loading = true
                getMenus(this.pagequery.menuName).then(res => {
                    this.tableData = res.data
                    // 请求图标的数据
                    getMenusIcon().then(res => {
                        this.options = res.data
                    })
                    this.loading = false
                })

            },
            save() {
                this.$refs['menuForm'].validate((valid) => {
                    if (valid) {
                        saveMenu(this.form).then(res => {
                            if (res.code === 200) {
                                this.$message.success("保存成功")
                                this.dialogFormVisible = false
                                this.load()
                            } else {
                                this.$message.error("保存失败")
                            }
                        })
                    } else {
                        this.$message.error("请填写完整菜单信息")
                        return false;
                    }
                });

            },
            handleAdd(pid) {
                this.dialogFormVisible = true
                this.form = {
                    sortNum: 100
                }
                this.form.pid = pid

            },
            handleEdit(row) {
                this.form = JSON.parse(JSON.stringify(row))
                this.dialogFormVisible = true
            },
            del(id) {
                delMenuById(id).then(res => {
                    if (res.code === 200) {
                        this.$message.success("删除成功")
                        this.load()
                    } else {
                        this.$message.error("删除失败")
                    }
                })
            },
            handleSelectionChange(selection) {
                this.ids = selection.map(item => item.id)
            },
            delBatch() {
                if (this.ids.length === 0) {
                    this.$message.warning("请选择删除的菜单")
                    return
                }
                delMenusByIds(this.ids).then(res => {
                    if (res.code === 200) {
                        this.$message.success("批量删除成功")
                        this.load()
                    } else {
                        this.$message.error("批量删除失败")
                    }
                })
            },
            reset() {
                this.pagequery = {

                }
                this.load()
            },
            /** 搜索按钮操作 */
            handleQuery() {
                this.load();
            },
            //获取时间区间方法
            dateFormat(picker) {
                this.pagequery.startTime = picker[0]
                this.pagequery.endTime = picker[1]
            },
        }
    }
</script>


<style>
    .fontSize18 {
        font-size: 18px;
    }

    .fontSize12 {
        font-size: 12px;
    }
</style>
