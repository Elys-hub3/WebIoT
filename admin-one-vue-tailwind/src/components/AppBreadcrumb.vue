<script setup>
import { useRoute } from 'vue-router'
import { computed } from 'vue'
import { findMenuByRoute } from '@/utils/menuHelper'
import menu from '@/router/index.js'

const route = useRoute()

const currentMenu = computed(() => 
  findMenuByRoute(route.path, menu) // 🔥 PASSER menu
)

const title = computed(() => currentMenu.value?.meta?.title || 'Dashboard')

const breadcrumb = computed(() => currentMenu.value?.meta?.breadcrumb || [])

</script>
<template>
    <div class="bg-white shadow rounded-2xl p-4 mb-6">
      <!-- Title -->
      <h3 class="text-2xl font-bold text-gray-800">
        {{ title }}
      </h3>  
  
      <!-- 🧭 Breadcrumb -->
      <div class="text-sm text-gray-500 mb-2">
        <span v-for="(item, index) in breadcrumb" :key="index">
          <span>{{ item }}</span>
          <span v-if="index < breadcrumb.length - 1"> > </span>
        </span>
      </div>
    </div>
  </template>
