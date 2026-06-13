import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import apiSpring from '@/services/apiSpring' // ton axios instance
import router from '@/router'

export const useAuthStore = defineStore('auth', () => {

    // 🔹 STATE
    const token = ref(localStorage.getItem('token') || null)
    const refreshToken = ref(localStorage.getItem('refreshToken') || null)
    const role = ref(localStorage.getItem('role') || null)
    const userId = ref(localStorage.getItem('userId') || null)
    const active = ref(localStorage.getItem('active') === 'true')
    const permissions = ref(JSON.parse(localStorage.getItem('permissions') || '[]'))

    // 🔹 GETTERS
    const isAuthenticated = computed(() => !!token.value)
    const isAdmin = computed(() => role.value === 'ADMIN')
    const isEleveur = computed(() => role.value === 'ELEVEUR')
    const hasPermission = (perm) => permissions.value.includes(perm)

    // 🔹 ACTION: LOGIN
    const login = async(form) => {
        try {
            const payload = {
                ...form,
                remember: form.remember && form.remember.length ? "on" : ""
            };
            const res = await apiSpring.post('/auth/login', payload)

            token.value = res.data.token
            refreshToken.value = res.data.refreshToken
            role.value = res.data.role
            userId.value = res.data.userId
            active.value = res.data.active

            // 🔥 stockage local
            localStorage.setItem("token", token.value)
            localStorage.setItem("refreshToken", refreshToken.value)
            localStorage.setItem("role", role.value)
            localStorage.setItem("userId", userId.value)
            localStorage.setItem("active", active.value)

            // 🔥 redirection intelligente
            if (role.value === 'ELEVEUR' && !active.value) {
                router.push('/attentevalidation')
            } else if (role.value === 'ELEVEUR') {
                router.push('/eleveur/dashboard')
            } else if (role.value === 'ADMIN') {
                router.push('/admin/dashboard')
            } else {
                router.push('/unauthorised')
            }

        } catch (error) {
            console.error("Erreur login :", error)
            throw error
        }
    }

    // 🔹 ACTION: LOGOUT
    const logout = () => {
        token.value = null
        role.value = null
        active.value = false
        permissions.value = []
        hasPermission = null

        localStorage.removeItem("token")
        localStorage.removeItem("role")
        localStorage.removeItem("active")
        localStorage.setItem("permissions", JSON.stringify(permissions.value))

        router.push('/login')
    }

    return {
        token,
        role,
        active,
        isAuthenticated,
        isAdmin,
        isEleveur,
        hasPermission,
        permissions,
        login,
        logout
    }
})
