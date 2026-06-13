import {
    mdiAccountCircle,
    mdiMonitor,
    mdiGithub,
    mdiLock,
    mdiAlertCircle,
    mdiSquareEditOutline,
    mdiTable,
    mdiViewList,
    mdiTelevisionGuide,
    mdiResponsive,
    mdiPalette,
    mdiLogout,
} from '@mdi/js'

export const menuAsideMain = [{
        to: '/dashboard',
        icon: mdiMonitor,
        label: 'Dashboard',
    },
    {
        to: '/tables',
        label: 'Tables',
        icon: mdiTable,
    },
    {
        to: '/forms',
        label: 'Forms',
        icon: mdiSquareEditOutline,
    },
    {
        to: '/ui',
        label: 'UI',
        icon: mdiTelevisionGuide,
    },
    {
        to: '/eleveur/dashboard',
        label: 'EleveurDashboard',
        icon: mdiResponsive,
        isEleveur: true,
        hasPermission: 'ACCESS_DASHBOARD'
    },
    {
        to: '/',
        label: 'Styles',
        icon: mdiPalette,
    },
    {
        to: '/admin/dashboard',
        label: 'AdminDashboard',
        icon: mdiAccountCircle,
        isAdmin: true,
        hasPermission: 'ACCESS_DASHBOARD'
    },
    {
        to: '/admin/users',
        label: 'Utilisateurs',
        icon: mdiAccountCircle,
        isAdmin: true,
        hasPermission: 'MANAGE_USERS'
    },
    {
        to: '/unauthorised',
        label: 'Unauthorised',
        icon: mdiAccountCircle,
    },
    {
        to: '/login',
        label: 'Login',
        icon: mdiLock,
    },
    {
        to: '/error',
        label: 'Error',
        icon: mdiAlertCircle,
    },
    {
        label: 'Dropdown',
        icon: mdiViewList,
        menu: [{
                label: 'Item One',
            },
            {
                label: 'Item Two',
            },
        ],
    },
]

export const menuAsideBottom = [{
    label: 'Logout',
    icon: mdiLogout,
    color: 'info',
    isLogout: true,
}, ]
