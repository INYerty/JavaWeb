<script setup>
import { ref } from 'vue'

const tableData = [
    { date: '2016-05-03', name: 'Tom1', address: 'No. 189, Grove St, Los Angeles', },
    { date: '2016-05-02', name: 'Tom2', address: 'No. 189, Grove St, Los Angeles', },
    { date: '2016-05-04', name: 'Tom3', address: 'No. 189, Grove St, Los Angeles', },
    { date: '2016-05-01', name: 'Tom4', address: 'No. 189, Grove St, Los Angeles', },
];

// 默认的页码，当前的页码
const currentPage4 = ref(3);
// 每页展示的记录数: 当前选择的每一页展示的记录数
const pageSize4 = ref(10);
// 标签页码是否有背景色
const background = ref(true);
//总记录数
const total = ref(400);
//控制对话框的显示与隐藏： 默认隐藏，改为true为页面展示即显示
const dialogTableVisible = ref(false);


const handleSizeChange = (val) => {
    console.log(`每页展示：${val}条`)
}
const handleCurrentChange = (val) => {
    console.log(`当前页码: ${val}`)
}


//表单组件
const user = ref({
    name: '',
    gender: '',
    birthday: '',
})
const onSubmit = () => {
    console.log(user.value)
}

</script>


<template>
    <!-- 按钮组件 -->
    <div class="button-example">
        <div class="button-row">
            <el-button>Default</el-button>
            <el-button type="primary">Primary</el-button>
            <el-button type="success">Success</el-button>
            <el-button type="info">Info</el-button>
            <el-button type="warning">Warning</el-button>
            <el-button type="danger">Danger</el-button>
        </div>

        <!-- html换行 -->
        <!--      <br></br> -->


        <div class="button-row">
            <el-button plain>Plain</el-button>
            <el-button type="primary" plain>Primary</el-button>
            <el-button type="success" plain>Success</el-button>
            <el-button type="info" plain>Info</el-button>
            <el-button type="warning" plain>Warning</el-button>
            <el-button type="danger" plain>Danger</el-button>
        </div>
    </div>


    <!-- 表格组件 -->
    <div class="button-row">
        <el-table :data="tableData" border style="width: 100%">
            <el-table-column prop="date" label="生日" width="180" align="center" />
            <el-table-column prop="name" label="姓名" width="180" align="center" />
            <el-table-column prop="address" label="地址" align="center" />
        </el-table>
    </div>

    <!-- 分页条 -->
    <!--layout：控制的是分页组件的组件布局-->
    <div class="button-row">
        <el-pagination v-model:current-page="currentPage4" v-model:page-size="pageSize4"
            :page-sizes="[10, 20, 30, 40, 50, 75, 100]" :background="background"
            layout=" sizes , prev, pager, next, jumper,total" :total="total" @size-change="handleSizeChange"
            @current-change="handleCurrentChange" />
    </div>

    <!-- 对话框组件 -->
    <div class="button-row">
        <el-button class="!ml-0" plain @click="dialogTableVisible = true">
            打开dialog对话框
        </el-button>
        <el-dialog v-model="dialogTableVisible" title="收货地址" width="800">
            <el-table :data="tableData">
                <el-table-column property="date" label="日期" width="150" />
                <el-table-column property="name" label="姓名" width="200" />
                <el-table-column property="address" label="地址" />
            </el-table>
        </el-dialog>
    </div>

    <!-- 表单组件 -->
    <div class="button-row">
        <el-form :inline="true" :model="formInline" class="demo-form-inline">
            <el-form-item label="姓名：">
                <el-input v-model="user.name" placeholder="请输入姓名" clearable />
            </el-form-item>
            <el-form-item label="性别:">
                <el-select v-model="user.gender" placeholder="请选择" clearable>
                    <el-option label="男" value="male" />
                    <el-option label="女" value="female" />
                </el-select>
            </el-form-item>
            <el-form-item label="生日：">
                <el-date-picker v-model="user.birthday" type="date" value-format="YYYY-MM-DD" placeholder="请选择"
                    clearable />
            </el-form-item>
            <el-form-item>
                <el-button type="primary" @click="onSubmit">确定</el-button>
            </el-form-item>
        </el-form>
    </div>


    <!-- 走马灯 -->
    <div class="button-row">
        <div class="block text-center">
            <span class="demonstration">Motion blur the switch (default)</span>
            <el-carousel height="200px" motion-blur>
                <el-carousel-item v-for="item in 4" :key="item">
                    <h3 class="small justify-center" text="2xl">{{ item }}</h3>
                </el-carousel-item>
            </el-carousel>
        </div>
    </div>


    <!-- 布局组件 -->

    <div class="button-row">
        <el-container class="layout-container-demo" style="height: 500px">
    <el-aside width="200px">
      <el-scrollbar>
        <el-menu :default-openeds="['1', '3']">
          <el-sub-menu index="1">
            <template #title>
              <el-icon><message /></el-icon>Navigator One
            </template>
            <el-menu-item-group>
              <template #title>Group 1</template>
              <el-menu-item index="1-1">Option 1</el-menu-item>
              <el-menu-item index="1-2">Option 2</el-menu-item>
            </el-menu-item-group>
            <el-menu-item-group title="Group 2">
              <el-menu-item index="1-3">Option 3</el-menu-item>
            </el-menu-item-group>
            <el-sub-menu index="1-4">
              <template #title>Option4</template>
              <el-menu-item index="1-4-1">Option 4-1</el-menu-item>
            </el-sub-menu>
          </el-sub-menu>
          <el-sub-menu index="2">
            <template #title>
              <el-icon><icon-menu /></el-icon>Navigator Two
            </template>
            <el-menu-item-group>
              <template #title>Group 1</template>
              <el-menu-item index="2-1">Option 1</el-menu-item>
              <el-menu-item index="2-2">Option 2</el-menu-item>
            </el-menu-item-group>
            <el-menu-item-group title="Group 2">
              <el-menu-item index="2-3">Option 3</el-menu-item>
            </el-menu-item-group>
            <el-sub-menu index="2-4">
              <template #title>Option 4</template>
              <el-menu-item index="2-4-1">Option 4-1</el-menu-item>
            </el-sub-menu>
          </el-sub-menu>
          <el-sub-menu index="3">
            <template #title>
              <el-icon><setting /></el-icon>Navigator Three
            </template>
            <el-menu-item-group>
              <template #title>Group 1</template>
              <el-menu-item index="3-1">Option 1</el-menu-item>
              <el-menu-item index="3-2">Option 2</el-menu-item>
            </el-menu-item-group>
            <el-menu-item-group title="Group 2">
              <el-menu-item index="3-3">Option 3</el-menu-item>
            </el-menu-item-group>
            <el-sub-menu index="3-4">
              <template #title>Option 4</template>
              <el-menu-item index="3-4-1">Option 4-1</el-menu-item>
            </el-sub-menu>
          </el-sub-menu>
        </el-menu>
      </el-scrollbar>
    </el-aside>

    <el-container>
      <el-header style="text-align: right; font-size: 12px">
        <div class="toolbar">
          <el-dropdown>
            <el-icon style="margin-right: 8px; margin-top: 1px">
              <setting />
            </el-icon>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item>View</el-dropdown-item>
                <el-dropdown-item>Add</el-dropdown-item>
                <el-dropdown-item>Delete</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
          <span>Tom</span>
        </div>
      </el-header>

      <el-main>
        <el-scrollbar>
          <el-table :data="tableData">
            <el-table-column prop="date" label="Date" width="140" />
            <el-table-column prop="name" label="Name" width="120" />
            <el-table-column prop="address" label="Address" />
          </el-table>
        </el-scrollbar>
      </el-main>
    </el-container>
  </el-container>
    </div>

</template>



<style scoped>
.button-row {
    margin-bottom: 20px;
}

/* 走马灯 */
.demonstration {
    color: var(--el-text-color-secondary);
}

.el-carousel__item h3 {
    color: #475669;
    opacity: 0.75;
    line-height: 200px;
    margin: 0;
    text-align: center;
}

.el-carousel__item:nth-child(2n) {
    background-color: #99a9bf;
}

.el-carousel__item:nth-child(2n + 1) {
    background-color: #d3dce6;
}

/* 表单组件样式 */
.demo-form-inline .el-input {
    --el-input-width: 220px;
}

.demo-form-inline .el-select {
    --el-select-width: 220px;
}
</style>
