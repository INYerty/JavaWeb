<script setup>
//引入ref
import { onMounted, ref } from 'vue';
import axios from 'axios';

const emp = ref({
    id: '',
    name: '',
    image: '',
    gender: '',
    job: '',
    entrydate: '',
    updatetime: ''
})



//自定义职工表格数据
const search = async () => {
    const result = await axios.get(`https://web-server.itheima.net/emps/list?name=${emp.value.name}&gender=${emp.value.gender}&job=${emp.value.job}`);
    empList.value = result.data.data;
}


const empList = ref([]);



const clear = () => {
    emp.value = { name: '', gender: '', job: '' }
    search();
}

onMounted(() => {
    search();
})

</script>




<template>
    <div id="container">
        <el-container>
            <el-header>Header
                <!-- 搜索表单 -->
                <el-form :inline="true" :model="emp" class="demo-form-inline">
                    <el-form-item label="姓名：">
                        <el-input v-model="emp.name" placeholder="请输入姓名" clearable />
                    </el-form-item>
                    <el-form-item label="性别：">
                        <el-select v-model="emp.gender" placeholder="请选择" clearable>
                            <el-option label="男" value="1" />
                            <el-option label="女" value="2" />
                        </el-select>
                    </el-form-item>
                    <el-form-item label="职位：">
                        <!-- <el-date-picker v-model="formInline.date" type="date" placeholder="请选择" clearable /> -->
                        <el-select v-model="emp.job" placeholder="请选择" clearable>
                            <el-option label="班主任" value="1"></el-option>
                            <el-option label="讲师" value="2"></el-option>
                            <el-option label="学工主管" value="3"></el-option>
                            <el-option label="教研主管" value="4"></el-option>
                            <el-option label="咨询师" value="5"></el-option>

                        </el-select>
                    </el-form-item>
                    <el-form-item>
                        <el-button type="primary" @click="search">查询</el-button>
                        <el-button type="danger" v-on:click="clear">清空</el-button>
                    </el-form-item>
                </el-form>
            </el-header>


            <!-- 表格 -->
            <el-main>Main
                <el-table :data="empList" border style="width: 100%">
                    <el-table-column prop="id" label="ID" width="100" align="center" />
                    <el-table-column prop="name" label="姓名" width="120" align="center" />
                    <el-table-column prop="image" label="头像" width="180" align="center">
                        <template #default="scope">
                            <!-- <img src v-bind="scope.row.image" height="40px"> -->
                            <img src="https://java-ai-heima01.oss-cn-beijing.aliyuncs.com/2025/11/3ac13910-0095-44e4-9802-9b0743e0cdb7.png" height="40px">
                        </template>
                    </el-table-column>
                    <el-table-column prop="gender" label="性别" width="90" align="center">
                        <template #default="scope">
                            <!-- <span v-if="scope.row.gender==1">男</span>
                            <span v-else>女</span> -->
                            {{ scope.row.gender ==1?'男':'女' }}
                        </template>
                    </el-table-column>
                    <el-table-column prop="job" label="职位" width="90" align="center">
                        <template #default="scope">
                            <span v-if="scope.row.job==1">班主任</span>
                            <span v-else-if="scope.row.job==2">讲师</span>
                            <span v-else-if="scope.row.job==3">学工主管</span>
                            <span v-else-if="scope.row.job==4">教研主管</span>
                            <span v-else-if="scope.row.job==5">咨询师</span>
                            <span v-else>其他</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="entrydate" label="入职日期" width="180" align="center" />
                    <el-table-column prop="updatetime" label="更新时间" align="center" />
                </el-table>
            </el-main>
        </el-container>
    </div>

</template>




<style scoped>
#container {
    width: 70%;
    margin-left: 15%;
    margin-right: auto;
}

.demo-form-inline .el-input {
    --el-input-width: 220px;
}

.demo-form-inline .el-select {
    --el-select-width: 220px;
}
</style>