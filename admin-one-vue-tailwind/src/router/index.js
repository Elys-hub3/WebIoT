import { createRouter, createWebHashHistory } from 'vue-router'
import Style from '@/views/StyleView.vue'
import Register from '@/views/auth/Register.vue'
import Home from '@/views/HomeView.vue'
import { useAuthStore } from '@/stores/auth'

const routes = [{
        meta: {
            title: 'Register',
        },
        path: '/',
        name: 'register',
        component: Register,
    },
    {
        // Document title tag
        // We combine it with defaultDocumentTitle set in `src/main.js` on router.afterEach hook
        meta: {
            title: 'Dashboard',
        },
        path: '/dashboard',
        name: 'dashboard',
        component: Home,
    },
    {
        meta: {
            title: 'Tables',
        },
        path: '/tables',
        name: 'tables',
        component: () =>
            import ('@/views/TablesView.vue'),
    },
    {
        meta: {
            title: 'Tableau de bord Eleveur',
            breadcrumb: ['Tableau de bord', 'Éleveur'],
            hasPermission: 'ACCESS_DASHBOARD',
            requiresAuth: true
            //role: "eleveur"
        },
        path: "/eleveur/dashboard",
        component: () =>
            import ('@/views/eleveur/dashboard.vue'),
    },
    {
        meta: {
            title: 'Animaux',
            breadcrumb: ['Animaux', 'Éleveur'],
            hasPermission: 'MANAGE_ANIMALS',
            requiresAuth: true
            //role: "eleveur"
        },
        path: "/eleveur/animal",
        component: () =>
            import ('@/views/eleveur/Animaux.vue'),
    },
    {
        meta: {
            title: 'Tableau de bord Admin',
            breadcrumb: ['Tableau de bord', 'Admin'],
            hasPermission: 'ACCESS_DASHBOARD',
            requiresAuth: true
            //requiresAdmin: true,
            //role: "ADMIN"
        },
        path: "/admin/dashboard",
        component: () =>
            import ('@/views/admin/dashboard.vue'),
    },
    {
        meta: {
            title: 'Utilisateurs',
            breadcrumb: ['Utilisateurs', 'Admin'],
            hasPermission: 'MANAGE_USERS',
            requiresAuth: true
            //requiresAdmin: true,
            //role: "admin"
        },
        path: "/admin/users",
        component: () =>
            import ('@/views/admin/utilisateurs.vue'),
    },
    {
        meta: {
            title: 'Forms',
        },
        path: '/forms',
        name: 'forms',
        component: () =>
            import ('@/views/FormsView.vue'),
    },
    {
        meta: {
            title: 'Attente valide',
        },
        path: '/attentevalidation',
        name: 'AttenteValidation',
        component: () =>
            import ('@/views/AttenteValidation.vue'),
    },
    {
        meta: {
            title: 'Profile',
        },
        path: '/profile',
        name: 'profile',
        component: () =>
            import ('@/views/ProfileView.vue'),
    },
    {
        meta: {
            title: 'Ui',
        },
        path: '/ui',
        name: 'ui',
        component: () =>
            import ('@/views/UiView.vue'),
    },
    {
        meta: {
            title: 'Responsive layout',
        },
        path: '/responsive',
        name: 'responsive',
        component: () =>
            import ('@/views/ResponsiveView.vue'),
    },
    {
        meta: {
            title: 'Login',
        },
        path: '/login',
        name: 'login',
        component: () =>
            import ('@/views/auth/LoginView.vue'),
    },
    {
        meta: {
            title: 'Unauthorised',
        },
        path: '/unauthorised',
        name: 'Pas autorise',
        component: () =>
            import ('@/views/unauthorised.vue'),
    },
    {
        meta: {
            title: 'Error',
        },
        path: '/error',
        name: 'error',
        component: () =>
            import ('@/views/ErrorView.vue'),
    },
]

const router = createRouter({
    history: createWebHashHistory(),
    routes,
    scrollBehavior(to, from, savedPosition) {
        return savedPosition || { top: 0 }
    },
})

const publicPages = ['/login', '/']

router.beforeEach((to, from, next) => {
    const auth = useAuthStore()

    // 🔒 page protégée
    if (to.meta.requiresAuth && !auth.isAuthenticated && !publicPages.includes(to.path)) {
        return next('/login')
    }

    // 🔒 vérif rôle
    if (to.meta.role && auth.role !== to.meta.role) {
        return next('/unauthorised')
    }

    // 🔒 eleveur non validé
    if (auth.isEleveur && !auth.active &&
        !publicPages.includes(to.path) && to.path !== '/attentevalidation') {
        return next('/attentevalidation')
    }
    if (to.meta.permission) {
        if (!auth.hasPermission(to.meta.permission)) {
            return next('/unauthorized')
        }
    }

    next()
})

export default router
