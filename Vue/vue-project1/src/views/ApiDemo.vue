<script setup>
    //引入ref
    import { ref, onMounted } from 'vue';

    //声明响应式数据
    const count = ref(0);

    //定义函数 -- 在组合式API中没有this
    function increment(){
        count.value++;
    }

    //钩子函数
    onMounted(()=>{
        console.log('Vue mounted.....');
    })

</script>




<template>
    <button @click="increment">count: {{ count }}</button>
    
</template>




<style scoped>

</style>