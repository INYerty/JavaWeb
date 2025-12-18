import { createApp } from 'vue'
import App from './App.vue'
//引入的element-plus
import ElementPlus from 'element-plus'
import zhCn from 'element-plus/es/locale/lang/zh-cn'

import 'element-plus/dist/index.css'

const app = createApp(App)


// import './assets/main.css'

createApp(App).use(ElementPlus, {locale: zhCn}).mount('#app')
