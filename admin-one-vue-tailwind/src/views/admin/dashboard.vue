<script setup>
import { useHead } from "@vueuse/head"
import { mdiMonitorCellphone, mdiTableBorder, mdiTableOff, mdiGithub } from '@mdi/js'
import { ref, onMounted } from "vue"
import { Client } from "@stomp/stompjs"
import SectionMain from '@/components/SectionMain.vue'
import SockJS from "sockjs-client"
import Chart from "chart.js/auto"
import apiSpring from "@/services/apiSpring"
import AppBreadcrumb from '@/components/AppBreadcrumb.vue'
import LayoutAuthenticated from '@/layouts/LayoutAuthenticated.vue'

useHead({
  title: "Tableau de bord",
});

const stats = ref({})
let chart = null

const loadStats = async () => {
  const res = await apiSpring.get("/admin/dashboard/stats")
  stats.value = res.data
  renderChart()
}

const renderChart = () => {
  const ctx = document.getElementById("chart")

  if (chart) chart.destroy()

  chart = new Chart(ctx, {
    type: "bar",
    data: {
      labels: ["Total", "Eleveurs", "Actifs", "Attente", "Admins"],
      datasets: [{
        label: "Statistiques",
        data: [
          stats.value.totalUsers,
          stats.value.totalEleveurs,
          stats.value.eleveursActifs,
          stats.value.eleveursEnAttente,
          stats.value.totalAdmins
        ]
      }]
    }
  })
}

onMounted(async () => {
  await loadStats()

  // 🔥 WebSocket temps réel
  const client = new Client({
    webSocketFactory: () => new SockJS("http://localhost:8080/ws"),

    onConnect: () => {
      client.subscribe("/topic/admin/dashboard", (msg) => {
        stats.value = JSON.parse(msg.body)
        renderChart()
      })
    }
  })

  client.activate()
})
</script>

<template>
  <LayoutAuthenticated>
    <SectionMain>
      <AppBreadcrumb />
      <div class="p-6">
      <h1 class="text-2xl font-bold mb-6">📊 Tableau de bord Admin</h1>

      <!-- Cards -->
      <div class="grid grid-cols-5 gap-4 mb-8">
        <div class="bg-white p-4 shadow rounded">👥 {{ stats.totalUsers }}</div>
        <div class="bg-white p-4 shadow rounded">🐄 {{ stats.totalEleveurs }}</div>
        <div class="bg-green-100 p-4 shadow rounded">✅ {{ stats.eleveursActifs }}</div>
        <div class="bg-yellow-100 p-4 shadow rounded">⏳ {{ stats.eleveursEnAttente }}</div>
        <div class="bg-blue-100 p-4 shadow rounded">🔐 {{ stats.totalAdmins }}</div>
      </div>

      <!-- Chart -->
      <div class="bg-white p-6 shadow rounded">
        <canvas id="chart"></canvas>
      </div>
    </div>
    </SectionMain>
  </LayoutAuthenticated>
</template>
