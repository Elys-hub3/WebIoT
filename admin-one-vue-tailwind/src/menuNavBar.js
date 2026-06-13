import {
    mdiAccount,
    mdiCogOutline,
    mdiEmail,
    mdiLogout,
    mdiThemeLightDark,
    mdiGithub,
    mdiReact,
    mdiLogin,
    mdiRegisteredTrademark,
    mdiFactory,
    mdiCow,
    mdiFaceMan,
    mdiSettingsHelper,
} from '@mdi/js'


export default [
    // {
    //   icon: mdiMenu,
    //   label: 'Menu',
    //   menu: [
    //     {
    //       icon: mdiClockOutline,
    //       label: 'Item One',
    //     },
    //     {
    //       icon: mdiCloud,
    //       label: 'Item Two',
    //     },
    //     {
    //       isDivider: true,
    //     },
    //     {
    //       icon: mdiCrop,
    //       label: 'Item Last',
    //     },
    //   ],
    // },
    {
        isCurrentUser: true,
        menu: [{
                icon: mdiAccount,
                label: 'Mon Profile',
                to: '/profile',
            },
            {
                icon: mdiLogin,
                label: 'Connexion',
                to: '/login',
                isAuthenticated: true,
            },
            {
                icon: mdiFactory,
                label: 'Dashboard',
                to: '/eleveur/dashboard',
                isEleveur: true,
                active: true,
            },
            {
                icon: mdiCow,
                label: 'Mes animaux',
                to: '/eleveur/animal',
                isEleveur: true,
                active: true,
            },
            {
                icon: mdiSettingsHelper,
                label: 'Dashboard',
                to: '/admin/dashboard',
                isAdmin: true,
            },
            {
                icon: mdiFaceMan,
                label: 'Utilisateur',
                to: '/admin/users',
                isAdmin: true,
            },
            {
                icon: mdiRegisteredTrademark,
                label: 'Inscription',
                to: '/',
                isAuthenticated: true,
            },
            {
                icon: mdiCogOutline,
                label: 'Paramètres',
            },
            {
                icon: mdiEmail,
                label: 'Méssages',
            },
            {
                isDivider: true,
            },
            {
                icon: mdiLogout,
                label: 'Déconnexion',
                isLogout: true,
            },
        ],
    },
    {
        icon: mdiThemeLightDark,
        label: 'Light/Dark',
        isDesktopNoLabel: true,
        isToggleLightDark: true,
    },
    //{
    //icon: mdiGithub,
    //label: 'GitHub',
    //isDesktopNoLabel: true,
    //href: 'https://github.com/justboil/admin-one-vue-tailwind',
    //target: '_blank',
    //},
    //{
    //icon: mdiReact,
    //label: 'React version',
    //isDesktopNoLabel: true,
    //href: 'https://github.com/justboil/admin-one-react-tailwind',
    //target: '_blank',
    //},
    {
        icon: mdiLogout,
        label: 'Log out',
        isDesktopNoLabel: true,
        isLogout: true,
    },
]
