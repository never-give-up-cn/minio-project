<template>
    <div>
        <div style="margin: 10px 0">
            <el-form :model="pagequery" ref="queryForm" size="small" :inline="true" label-width="68px">
                <el-form-item label="系统模块" prop="title">
                    <el-input
                            v-model="pagequery.title"
                            placeholder="请输入系统模块"
                            clearable
                            style="width: 240px;"
                            @keyup.enter.native="handleQuery"
                    />
                </el-form-item>
                <el-form-item label="操作人员" prop="operName">
                    <el-input
                            v-model="pagequery.operName"
                            placeholder="请输入操作人员"
                            clearable
                            style="width: 240px;"
                            @keyup.enter.native="handleQuery"
                    />
                </el-form-item>
                <el-form-item label="操作类型" prop="businessType">
                    <el-select
                            v-model="pagequery.businessType"
                            placeholder="操作类型"
                            clearable
                            style="width: 240px"
                    >
                        <el-option
                                v-for="dict in dictType"
                                :key="dict.value"
                                :label="dict.label"
                                :value="dict.value"
                        />
                    </el-select>
                </el-form-item>
                <el-form-item label="状态" prop="status">
                    <el-select
                            v-model="pagequery.status"
                            placeholder="操作状态"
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
                <el-form-item label="操作时间">
                    <el-date-picker
                            v-model="dateRange"
                            style="width: 240px"
                            value-format="yyyy-MM-dd HH:mm:ss"
                            type="daterange"
                            range-separator="-"
                            start-placeholder="开始日期"
                            end-placeholder="结束日期"
                            @change="dateFormat"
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
            <el-popconfirm
                    class="ml-5"
                    confirm-button-text='确定'
                    cancel-button-text='我再想想'
                    icon="el-icon-info"
                    icon-color="red"
                    title="您确定批量删除这些数据吗？"
                    @confirm="delBatch"
            >
                <el-button type="danger" plain slot="reference">删除 <i class="el-icon-remove-outline"></i></el-button>
            </el-popconfirm>
        </div>

        <el-table ref="tables" border stripe :header-cell-style="{background:'#eee',color:'#000000'}" v-loading="loading" :data="tableData"
                  @selection-change="handleSelectionChange">
            <el-table-column type="selection" width="50" align="center"/>
            <el-table-column label="日志编号" align="center" prop="operId"/>
            <el-table-column label="系统模块" align="center" prop="title" :show-overflow-tooltip="true"/>
            <el-table-column label="操作类型" align="center" prop="businessType">
                <template slot-scope="scope">
                    <el-tag type="info" v-if="scope.row.businessType==0">其他</el-tag>
                    <el-tag v-else-if="scope.row.businessType==1">新增</el-tag>
                    <el-tag v-else-if="scope.row.businessType==2">修改</el-tag>
                    <el-tag type="danger" v-else-if="scope.row.businessType==3">批量删除</el-tag>
                </template>
            </el-table-column>
            <el-table-column label="操作人员" align="center" prop="operName" width="110" :show-overflow-tooltip="true"
                             sortable="custom" :sort-orders="['descending', 'ascending']"/>
            <el-table-column label="操作地址" align="center" prop="operIp" width="130" :show-overflow-tooltip="true"/>
            <el-table-column label="操作地点" align="center" prop="operLocation" :show-overflow-tooltip="true"/>
            <el-table-column label="操作状态" align="center" prop="status">
                <template slot-scope="scope">
                    <el-tag type="success" v-if="scope.row.status==0">成功</el-tag>
                    <el-tag type="danger" v-else-if="scope.row.status==1">失败</el-tag>
                </template>
            </el-table-column>
            <el-table-column label="操作日期" align="center" prop="operTime" width="160" sortable="custom"
                             :sort-orders="['descending', 'ascending']">
                <template slot-scope="scope">
                    <span>{{ scope.row.operTime }}</span>
                </template>
            </el-table-column>
            <el-table-column label="消耗时间" align="center" prop="costTime" width="110" :show-overflow-tooltip="true"
                             sortable="custom" :sort-orders="['descending', 'ascending']">
                <template slot-scope="scope">
                    <span>{{ scope.row.costTime }}毫秒</span>
                </template>
            </el-table-column>
            <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
                <template slot-scope="scope">
                    <el-button
                            size="mini"
                            type="text"
                            icon="el-icon-view"
                            @click="handleView(scope.row,scope.index)"
                    >详细
                    </el-button>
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

        <!-- 操作日志详细 -->
        <el-dialog title="操作日志详细" :visible.sync="open" width="700px" append-to-body>
            <el-form ref="form" :model="form" label-width="100px" size="mini">
                <el-row>
                    <el-col :span="12">
                        <el-form-item label="操作模块：">{{ form.title }} / {{ typeFormat(form.businessType) }}</el-form-item>
                        <el-form-item
                                label="登录信息："
                        >{{ form.operName }} / {{ form.operIp }} / {{ form.operLocation }}
                        </el-form-item>
                    </el-col>
                    <el-col :span="12">
                        <el-form-item label="请求地址：">{{ form.operUrl }}</el-form-item>
                        <el-form-item label="请求方式：">{{ form.requestMethod }}</el-form-item>
                    </el-col>
                    <el-col :span="24">
                        <el-form-item label="操作方法：">{{ form.method }}</el-form-item>
                    </el-col>
                    <el-col :span="24">
                        <el-form-item label="请求参数：">{{ form.operParam }}</el-form-item>
                    </el-col>
                    <el-col :span="24" v-if="form.status===0">
                        <el-form-item label="返回参数：">{{ form.jsonResult }}</el-form-item>
                    </el-col>
                    <el-col :span="6">
                        <el-form-item label="操作状态：">
                            <div v-if="form.status === 0">正常</div>
                            <div v-else-if="form.status === 1">失败</div>
                        </el-form-item>
                    </el-col>
                    <el-col :span="8">
                        <el-form-item label="消耗时间：">{{ form.costTime }}毫秒</el-form-item>
                    </el-col>
                    <el-col :span="10">
                        <el-form-item label="操作时间：">{{ form.operTime }}</el-form-item>
                    </el-col>
                    <el-col :span="24">
                        <el-form-item label="异常信息：" v-if="form.status === 1">{{ form.errorMsg }}</el-form-item>
                    </el-col>
                </el-row>
            </el-form>
            <div slot="footer" class="dialog-footer">
                <el-button @click="open = false">关 闭</el-button>
            </div>
        </el-dialog>

    </div>
</template>

<script>
    import * as operlogApi from '@/api/system/operlog'

    export default {
        name: "Role",
        data() {
            return {
                // 遮罩层
                loading: true,
                dateRange: '',
                dictType: [{value: '1', label: '新增'}, {value: '2', label: '修改'}, {value: '3', label: '删除'}, {value: '0', label: '其他'}],
                dicts: [{value: '0', label: '成功'}, {value: '1', label: '失败'}],
                // 是否显示弹出层
                open: false,
                tableData: [],
                total: 0,
                pagequery: {  //分页查询条件
                    pageNum: 1,
                    pageSize: 5,
                },
                form: {},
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
                this.loading = true;
                operlogApi.getOperlogsPage(this.pagequery).then(res => {
                    this.tableData = res.data.records
                    this.total = res.data.total
                    this.loading = false;
                })
            },
            /** 详细按钮操作 */
            handleView(row) {
                this.open = true;
                this.form = row;
            },
            handleSelectionChange(val) {
                console.log("@",val)
                this.multipleSelection = val
            },
            delBatch() {
                let ids = this.multipleSelection.map(v => v.operId)  // [{}, {}, {}] => [1,2,3]
                if (ids.length === 0) {
                    this.$message.warning("请选择删除的操作日志")
                    return
                }
                operlogApi.delOperlogsByIds(ids).then(res => {
                    if (res.code === 200) {
                        this.$message.success("批量删除成功")
                        this.load()
                    } else {
                        if (res.msg !== '') {
                            this.$message.error(res.msg)
                        } else {
                            this.$message.error("删除失败")
                        }
                    }
                })
            },
            reset() {
                this.pagequery = {  //分页查询条件
                    pageNum: 1,
                    pageSize: 5,
                }
                this.dateRange = ''
                this.load()
            },
            handleSizeChange(pageSize) {
                this.pageSize = pageSize
                this.load()
            },
            handleCurrentChange(pageNum) {
                this.pageNum = pageNum
                this.load()
            },
            //获取时间区间方法
            dateFormat(picker) {
                this.pagequery.startTime = picker[0]
                this.pagequery.endTime = picker[1]
            },
            /** 搜索按钮操作 */
            handleQuery() {
                this.load();
            },
            typeFormat(businessType){
                switch (businessType){
                    case 0:return "其他"
                    case 1:return "新增"
                    case 2:return "修改"
                    case 3:return "删除"
                }
            }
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
