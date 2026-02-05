<script setup lang="ts">
import { onMounted } from 'vue';
import { RouterView } from 'vue-router';
import AppHeader from './components/AppHeader.vue';
import AppFooter from './components/AppFooter.vue';
import { fetchDoctors } from './api/doctor';
import { store } from './store';

onMounted(async () => {
  if (store.state.doctors.length > 0) return;
  store.setDoctorsLoading(true);
  store.setDoctorsLoadError(null);
  try {
    const list = await fetchDoctors();
    store.setDoctors(
      list.map((d) => ({
        id: d.id,
        username: d.username,
        name: d.name,
        title: d.title,
        department: d.department,
        avatar: d.avatar ?? '',
        experience: d.experience ?? '',
        specialties: d.specialties ?? [],
        isActive: d.isActive,
      }))
    );
  } catch (e) {
    store.setDoctorsLoadError(e instanceof Error ? e.message : '加载医生列表失败');
  } finally {
    store.setDoctorsLoading(false);
  }
});
</script>

<template>
  <a-layout class="app-layout">
    <AppHeader />
    <a-layout-content class="app-content">
      <RouterView />
    </a-layout-content>
    <AppFooter />
  </a-layout>
</template>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'Roboto', 'Oxygen',
    'Ubuntu', 'Cantarell', 'Fira Sans', 'Droid Sans', 'Helvetica Neue',
    sans-serif;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
}

.app-layout {
  min-height: 100vh;
}

.app-content {
  background: #fff;
}
</style>
