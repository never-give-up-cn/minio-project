<template>
    <div class="app-container">
        <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch"
                 label-width="68px">
            <el-form-item label="字典名称" prop="dictName">
                <el-input
                        v-model="queryParams.dictName"
                        placeholder="请输入字典名称"
                        clearable
                        style="width: 240px"
                        @keyup.enter.native="handleQuery"
                />
            </el-form-item>
            <el-form-item label="字典类型" prop="dictType">
                <el-input
                        v-model="queryParams.dictType"
                        placeholder="请输入字典类型"
                        clearable
                        style="width: 240px"
                        @keyup.enter.native="handleQuery"
                />
            </el-form-item>
            <el-form-item label="状态" prop="status">
                <el-select
                        v-model="queryParams.status"
                        placeholder="字典状态"
                        clearable
                        style="width: 240px"
                >
                    <el-option
                            v-for="dict in dict.type.sys_normal_disable"
                            :key="dict.value"
                            :label="dict.label"
                            :value="dict.value"
                    />
                </el-select>
            </el-form-item>
            <el-form-item label="创建时间">
                <el-date-picker
                        v-model="dateRange"
                        style="width: 240px"
                        value-format="yyyy-MM-dd"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                ></el-date-picker>
            </el-form-item>
            <el-form-item>
                <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
                <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
            </el-form-item>
        </el-form>
        <div style="margin: 10px 0">
            <el-button
                    type="primary"
                    plain
                    icon="el-icon-plus"
                    size="mini"
                    @click="handleAdd"
            >新增
            </el-button>
            <el-popconfirm
                    class="ml-5"
                    confirm-button-text='确定'
                    cancel-button-text='我再想想'
                    icon="el-icon-info"
                    icon-color="red"
                    title="您确定批量删除这些数据吗？"
                    @confirm="handleDelete"
            >
                <el-button style="margin: 0 5px" size="mini" type="danger" icon="el-icon-delete" plain slot="reference">
                    批量删除
                </el-button>
            </el-popconfirm>
            <el-button
                    style="margin: 0 5px"
                    type="danger"
                    plain
                    icon="el-icon-refresh"
                    size="mini"
                    @click="handleRefreshCache"
            >刷新缓存
            </el-button>
        </div>


        <el-table v-loading="loading" :data="typeList" @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="55" align="center"/>
            <el-table-column label="字典编号" align="center" prop="id"/>
            <el-table-column label="字典名称" align="center" prop="dictName" :show-overflow-tooltip="true"/>
            <el-table-column label="字典类型" align="center" :show-overflow-tooltip="true">
                <template slot-scope="scope">
                    <router-link :to="'/dict-data/index/' + scope.row.id" class="link-type">
                        <span>{{ scope.row.dictType }}</span>
                    </router-link>
                </template>
            </el-table-column>
            <el-table-column label="状态" align="center" prop="status">
                <template slot-scope="scope">
                    <dict-tag :options="dict.type.sys_normal_disable" :value="scope.row.status"/>
                </template>
            </el-table-column>
            <el-table-column label="备注" align="center" prop="remark" :show-overflow-tooltip="true"/>
            <el-table-column label="创建时间" align="center" prop="createTime" width="180">
                <template slot-scope="scope">
                    <span>{{ scope.row.createTime }}</span>
                </template>
            </el-table-column>
            <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
                <template slot-scope="scope">
                    <el-button
                            size="mini"
                            type="text"
                            @click="handleUpdate(scope.row)"
                    ><i class="el-icon-edit"></i>修改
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
        <div style="padding: 10px 0">
            <el-pagination
                    @size-change="handleSizeChange"
                    @current-change="handleCurrentChange"
                    :current-page="queryParams.pageNum"
                    :page-sizes="[2, 5, 10, 20]"
                    :page-size="queryParams.pageSize"
                    layout="total, sizes, prev, pager, next, jumper"
                    :total="total">
            </el-pagination>
        </div>


        <!-- 添加或修改参数配置对话框 -->
        <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
            <el-form ref="form" :model="form" :rules="rules" label-width="80px">
                <el-form-item label="字典名称" prop="dictName">
                    <el-input v-model="form.dictName" placeholder="请输入字典名称"/>
                </el-form-item>
                <el-form-item label="字典类型" prop="dictType">
                    <el-input v-model="form.dictType" placeholder="请输入字典类型"/>
                </el-form-item>
                <el-form-item label="状态" prop="status">
                    <el-radio-group v-model="form.status">
                        <el-radio
                                v-for="dict in dict.type.sys_normal_disable"
                                :key="dict.value"
                                :label="dict.value"
                        >{{ dict.label }}
                        </el-radio>
                    </el-radio-group>
                </el-form-item>
                <el-form-item label="备注" prop="remark">
                    <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"></el-input>
                </el-form-item>
            </el-form>
            <div slot="footer" class="dialog-footer">
                <el-button type="primary" @click="submitForm">确 定</el-button>
                <el-button @click="cancel">取 消</el-button>
            </div>
        </el-dialog>
    </div>
</template>

<script>
    import {listType, getType, delType, addType, updateType, refreshCache} from "@/api/system/dict/type";
    import {delMenusByIds} from "@/api/system/menu";
    import {delUserById} from "@/api/system/user";

    export default {
        name: "Dict",
        dicts: ['sys_normal_disable'],
        data() {
            return {
                // 遮罩层
                loading: true,
                // 选中数组
                ids: [],
                // 非单个禁用
                single: true,
                // 非多个禁用
                multiple: true,
                // 显示搜索条件
                showSearch: true,
                // 总条数
                total: 0,
                // 字典表格数据
                typeList: [],
                // 弹出层标题
                title: "",
                // 是否显示弹出层
                open: false,
                // 日期范围
                dateRange: [],
                // 查询参数
                queryParams: {
                    pageNum: 1,
                    pageSize: 10,
                    dictName: undefined,
                    dictType: undefined,
                    status: undefined
                },
                // 表单参数
                form: {},
                // 表单校验
                rules: {
                    dictName: [
                        {required: true, message: "字典名称不能为空", trigger: "blur"}
                    ],
                    dictType: [
                        {required: true, message: "字典类型不能为空", trigger: "blur"}
                    ]
                }
            };
        },
        created() {
            this.getList();
        },
        methods: {
            /** 查询字典类型列表 */
            getList() {
                this.loading = true;
                listType(this.queryParams).then(res => {
                        this.typeList = res.data.records;
                        this.total = res.data.total;
                        this.loading = false;
                    }
                );
            },
            // 取消按钮
            cancel() {
                this.open = false;
                this.reset();
            },
            // 表单重置
            reset() {
                this.form = {
                    id: undefined,
                    dictName: undefined,
                    dictType: undefined,
                    status: "0",
                    remark: undefined
                };
                // this.resetForm("form");
            },
            /** 搜索按钮操作 */
            handleQuery() {
                this.queryParams.pageNum = 1;
                this.getList();
            },
            /** 重置按钮操作 */
            resetQuery() {
                this.dateRange = [];
                this.queryParams = {
                    pageNum: 1,
                    pageSize: 10,
                    dictName: undefined,
                    dictType: undefined,
                    status: undefined
                }
                // this.resetForm("queryForm");
                this.handleQuery();
            },
            /** 新增按钮操作 */
            handleAdd() {
                this.reset();
                this.open = true;
                this.title = "添加字典类型";
            },
            // 多选框选中数据
            handleSelectionChange(selection) {
                this.ids = selection.map(item => item.id)
                this.single = selection.length != 1
                this.multiple = !selection.length
            },
            /** 修改按钮操作 */
            handleUpdate(row) {
                this.reset();
                const id = row.id || this.ids
                getType(id).then(response => {
                    this.form = response.data;
                    this.open = true;
                    this.title = "修改字典类型";
                });
            },
            /** 提交按钮 */
            submitForm: function () {
                this.$refs["form"].validate(valid => {
                    if (valid) {
                        if (this.form.id != undefined) {
                            updateType(this.form).then(response => {
                                this.$message.success("修改成功");
                                this.open = false;
                                this.getList();
                            });
                        } else {
                            addType(this.form).then(response => {
                                this.$message.success("新增成功");
                                this.open = false;
                                this.getList();
                            });
                        }
                    }
                });
            },
            /** 删除按钮操作 */
            handleDelete(row) {
                const dictIds = row?.id || this.ids;
                delType(dictIds).then(res => {
                    if (res.code === 200) {
                        this.$message.success("删除成功")
                        this.getList();
                    } else {
                        this.$message.error(res.msg)
                    }
                })
            },
            handleSizeChange(pageSize) {
                this.queryParams.pageSize = pageSize
                this.getList()
            },
            handleCurrentChange(pageNum) {
                this.queryParams.pageNum = pageNum
                this.getList()
            },
            /** 刷新缓存按钮操作 */
            handleRefreshCache() {
                refreshCache().then(() => {
                    this.$message.success("刷新成功");
                    this.$store.dispatch('dict/cleanDict');
                });
            },
        },

    };
</script>
<style>
</style>
