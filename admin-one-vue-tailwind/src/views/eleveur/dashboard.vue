<script setup>
import { useHead } from "@vueuse/head"
import SectionMain from '@/components/SectionMain.vue'
import BaseButton from '@/components/BaseButton.vue'
import AppBreadcrumb from '@/components/AppBreadcrumb.vue'
import TableSampleEleveurs from '@/components/TableSampleEleveurs.vue';
import LayoutAuthenticated from '@/layouts/LayoutAuthenticated.vue'

useHead({
  title: "Tableau de bord Eleveur",
});
</script>
<template>
  <LayoutAuthenticated>
        <SectionMain>
            <AppBreadcrumb />
             <div class="p-10">
	       <h1 class="text-3xl font-bold">Dashboard Éleveur 🐄</h1>
	     </div>
        </SectionMain>
  </LayoutAuthenticated> 
</template>
