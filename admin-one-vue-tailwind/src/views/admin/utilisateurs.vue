<script setup>
import { useHead } from "@vueuse/head"
import { mdiMonitorCellphone, mdiTableBorder, mdiTableOff, mdiGithub } from '@mdi/js'
import SectionMain from '@/components/SectionMain.vue'
import NotificationBar from '@/components/NotificationBar.vue'
import CardBox from '@/components/CardBox.vue'
import CardBoxComponentEmpty from '@/components/CardBoxComponentEmpty.vue'
import BaseButton from '@/components/BaseButton.vue'
import AppBreadcrumb from '@/components/AppBreadcrumb.vue'
import TableSampleEleveurs from '@/components/TableSampleEleveurs.vue';
import LayoutAuthenticated from '@/layouts/LayoutAuthenticated.vue'

useHead({
  title: "Utilisateurs",
});

</script>
<template>
    <LayoutAuthenticated>
        <SectionMain>
            <AppBreadcrumb />
            <div class="p-10">
                <h1 class="text-3xl font-bold">Dashboard Administrateur 🛠️</h1>
            </div>

            <NotificationBar color="info" :icon="mdiMonitorCellphone">
                <b>Responsive table.</b> Collapses on mobile
            </NotificationBar>

            <CardBox class="mb-6" has-table>
                <TableSampleEleveurs checkable />
            </CardBox>

            <SectionTitleLineWithButton :icon="mdiTableOff" title="Empty variation" />

            <NotificationBar color="danger" :icon="mdiTableOff">
                <b>Empty table.</b> When there's nothing to show
            </NotificationBar>

            <CardBox>
                <CardBoxComponentEmpty />
            </CardBox>
        </SectionMain>
    </LayoutAuthenticated>
    </template>
