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
                    @click="handleAdd(undefined)"
            >新增
            </el-button>
            <el-button
                    class="ml-5"
                    type="info"
                    plain
                    icon="el-icon-sort"
                    size="mini"
                    @click="toggleExpandAll"
            >展开/折叠
            </el-button>
        </div>

        <el-table ref="multipleTable" :data="tableData" border v-loading="loading"
                  v-if="refreshTable"
                  stripe row-key="id" :default-expand-all="isExpandAll">
            <el-table-column prop="name" label="名称"></el-table-column>
            <el-table-column prop="path" label="路由路径"></el-table-column>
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
                            @confirm="handleDelete(scope.row)"
                    >
                        <el-button style="margin: 0 10px" size="mini"
                                   type="text"
                                   slot="reference"><i class="el-icon-delete"></i>删除
                        </el-button>
                    </el-popconfirm>
                </template>
            </el-table-column>
        </el-table>

        <el-dialog :title="title" :visible.sync="dialogFormVisible" width="30%">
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
                <el-button size="small" type="primary" @click="submitForm">确 定</el-button>
            </div>
        </el-dialog>
    </div>
</template>

<script>

    import {getMenus, addMenu, updateMenu, getMenusIcon, delMenuById, delMenusByIds, getMenu} from '@/api/system/menu'

    export default {
        name: "Menu",
        data() {
            return {
                // 是否展开，默认全部展开
                isExpandAll: false,
                // 重新渲染表格状态
                refreshTable: true,
                // 遮罩层
                loading: true,
                tableData: [],
                total: 0,
                title: '',
                pagequery: {},
                form: {
                    sortNum: 100,
                },
                dialogFormVisible: false,
                options: [],
                rules: {
                    name: [
                        {required: true, message: '请输入菜单名称', trigger: 'blur'},
                    ],
                    path: [
                         {required: true, message: '请输入路径', trigger: 'blur'},
                        {pattern: /^\/.*$/, message: '请以斜杠开头'}
                    ],
                    pagePath: [
                        {required: true, message: '请输入文件路径', trigger: 'blur'},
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
            /** 提交按钮 */
            submitForm: function () {
                this.$refs["menuForm"].validate(valid => {
                    if (valid) {
                        if (this.form.id != undefined) {
                            updateMenu(this.form).then(response => {
                                this.$message.success("修改成功");
                                this.dialogFormVisible = false;
                                this.load();
                            });
                        } else {
                            addMenu(this.form).then(response => {
                                this.$message.success("新增成功");
                                this.dialogFormVisible = false;
                                this.load();
                            });
                        }
                    }
                });
            },
            /** 删除按钮操作 */
            handleDelete(row) {
                console.log("@@", this.ids)
                const menuIds = row?.id || this.ids;
                if (menuIds.length <= 0) {
                    this.$message.warning("请选择删除的菜单")
                    return
                }
                delMenuById(menuIds).then(res => {
                    if (res.code === 200) {
                        this.$message.success("删除成功")
                        this.load();
                    } else if (res.code === 1010 || res.code === 1011) {
                        this.$message.warning(res.msg)
                    } else {
                        this.$message.error("删除失败")
                    }
                })
            },
            handleAdd(pid) {
                this.title = '添加菜单'
                this.dialogFormVisible = true
                this.form = {
                    sortNum: 100
                }
                this.form.pid = pid
            },
            //修改
            handleEdit(row) {
                const menuId = row.id
                getMenu(menuId).then(response => {
                    this.form = response.data
                    this.title = '修改菜单'
                });
                this.dialogFormVisible = true
            },
            reset() {
                this.pagequery = {}
                this.load()
            },
            /** 展开/折叠操作 */
            toggleExpandAll() {
                this.refreshTable = false;
                this.isExpandAll = !this.isExpandAll;
                this.$nextTick(() => {
                    this.refreshTable = true;
                });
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
