import { createApp } from 'vue';
import Antd from 'ant-design-vue';
import { message } from 'ant-design-vue';
import 'ant-design-vue/dist/reset.css';
import './style.css';
import App from './App.vue';
import router from './router';
import { setApiErrorNotifier } from './api/request';

// 统一后端错误时以 Ant Design message 友好提醒用户
setApiErrorNotifier((msg) => message.error(msg));

const app = createApp(App);

app.use(Antd);
app.use(router);
app.mount('#app');
