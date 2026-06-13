<script setup>
import { useHead } from "@vueuse/head"
import { useRouter } from 'vue-router'
import SockJS from "sockjs-client"
import { Client } from "@stomp/stompjs"
import { ref, onMounted, onUnmounted } from "vue"
import apiSpring from "@/services/apiSpring"
import BaseButton from '@/components/BaseButton.vue'
import BaseButtons from '@/components/BaseButtons.vue'
import SectionMain from '@/components/SectionMain.vue'
import LayoutAuthenticated from '@/layouts/LayoutAuthenticated.vue'

useHead({
  title: "Attente ...",
});

const router = useRouter()
const message = ref("Compte en attente de validation...")
const activated = ref(false)

let intervalId = null
let client = null

const logout = () => {
  localStorage.clear()
  router.push('/login')
}

onMounted(() => {
  const userId = localStorage.getItem("userId")

  if (!userId) {
    console.error("User ID manquant")
    return router.push('/login')
  }

  // 🔌 WebSocket
  client = new Client({
    webSocketFactory: () => new SockJS("http://localhost:8080/ws"),

    onConnect: () => {
      console.log("✅ WebSocket connecté")

      client.subscribe(`/topic/validation/${userId}`, (msg) => {
        message.value = msg.body
        activated.value = true

        // 🚀 redirection auto après 2s
        setTimeout(() => {
          router.push('/eleveur/dashboard')
        }, 2000)
      })
    },

    onStompError: (frame) => {
      console.error("STOMP error:", frame)
    }
  })

  client.activate()

  // 🔁 Polling fallback sécurisé
  intervalId = setInterval(async () => {
    try {
      const res = await apiSpring.get("/auth/status")

      if (res.data === true) {
        activated.value = true
        message.value = "Votre compte est activé"

        clearInterval(intervalId)

        setTimeout(() => {
          router.push('/eleveur/dashboard')
        }, 2000)
      }
    } catch (err) {
      console.error("Erreur status:", err)

      // 🔐 token expiré → logout
      if (err.response?.status === 401 || err.response?.status === 403) {
        logout()
      }
    }
  }, 5000)
})

onUnmounted(() => {
  // 🧹 nettoyage
  if (intervalId) clearInterval(intervalId)
  if (client) client.deactivate()
})

</script>

<template>
    <LayoutAuthenticated>
        <SectionMain>
              <div class="min-h-screen flex items-center justify-center bg-gray-100">
	      <div class="bg-white p-10 rounded-xl shadow-xl text-center max-w-md">
		<h1 class="text-2xl font-bold mb-4">⏳ {{ message }}</h1>
	  
		<p class="text-gray-600 mb-6">
		  Votre compte éleveur est en cours de validation par un administrateur.
		</p>
	  
		<div class="animate-pulse text-4xl mb-4">🐄</div>
	  
		<p class="text-sm text-gray-400">
		  Vous serez automatiquement notifié dès l’activation.
		</p>
		<div class="flex items-center justify-between">
		  <BaseButtons>
		     <BaseButton @click="logout"
		     class="mt-6 bg-red-500 text-white px-4 py-2 rounded" />
		  </BaseButtons>
		</div>
	      </div>
	    </div>
        </SectionMain>
    </LayoutAuthenticated>
  </template>
