import axios from "axios"

const apiSpring = axios.create({
    baseURL: import.meta.env.VITE_SPRING_URL,
    withCredentials: true,
    headers: {
        "Content-Type": "application/json"
    }
})


const injectToken = (config) => {
    const token = localStorage.getItem("token")
    if (token) {
        config.headers.Authorization = `Bearer ${token}`
    }
    return config
}

apiSpring.interceptors.request.use(injectToken)
    // 🔥 REFRESH TOKEN INTERCEPTOR
apiSpring.interceptors.response.use(
    (response) => response,
    async(error) => {
        const originalRequest = error.config

        // ⚠️ éviter boucle infinie
        if (error.response.status === 401 && !originalRequest._retry) {
            originalRequest._retry = true

            try {
                const refreshToken = localStorage.getItem("refreshToken")

                // 🔥 appel refresh
                const res = await axios.post(
                    `${import.meta.env.VITE_SPRING_URL}/auth/refresh`, { refreshToken }
                )

                const newToken = res.data.token

                // 🔥 stocker nouveau token
                localStorage.setItem("token", newToken)

                // 🔥 réinjecter token
                originalRequest.headers.Authorization = `Bearer ${newToken}`

                // 🔁 rejouer requête
                return apiSpring(originalRequest)

            } catch (err) {
                console.error("Refresh token expiré")

                // 🔥 logout automatique
                localStorage.clear()
                window.location.href = "/login"
            }
        }

        return Promise.reject(error)
    }
)

export default apiSpring
