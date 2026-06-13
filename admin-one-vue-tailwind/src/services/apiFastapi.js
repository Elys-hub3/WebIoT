import axios from "axios"

export const apiHealth = axios.create({
    baseURL: import.meta.env.VITE_API_HEALTH,
    withCredentials: true,
    headers: {
        "Content-Type": "application/json"
    }
})

export const apiRepro = axios.create({
    baseURL: import.meta.env.VITE_API_REPRO,
    headers: {
        "Content-Type": "application/json"
    }
})

export const apifeeding = axios.create({
    baseURL: import.meta.env.VITE_API_FEED,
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

apiHealth.interceptors.request.use(injectToken)
apiRepro.interceptors.request.use(injectToken)
apifeeding.interceptors.request.use(injectToken)

export default apiHealth