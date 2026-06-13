<script setup>
import { computed } from "vue";
import NotificationBarInCard from "@/components/NotificationBarInCard.vue";

// 🔥 on reçoit les erreurs en props
const props = defineProps({
  errors: {
    type: Object,
    default: () => ({})
  }
})

const hasErrors = computed(() => Object.keys(props.errors).length > 0)
</script>

<template>
  <NotificationBarInCard v-if="hasErrors" color="danger">
    <b>Whoops! Something went wrong.</b>
    <span v-for="(error, key) in props.errors" :key="key">{{ error }}</span>
  </NotificationBarInCard>
</template>
