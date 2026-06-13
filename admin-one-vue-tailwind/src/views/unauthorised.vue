<script setup>
import { useHead } from "@vueuse/head"
import SectionFullScreen from '@/components/SectionFullScreen.vue'
import CardBox from '@/components/CardBox.vue'
import BaseButton from '@/components/BaseButton.vue'
import BaseButtons from '@/components/BaseButtons.vue'
import LayoutAuthenticated from '@/layouts/LayoutAuthenticated.vue'

useHead({
  title: "Pas autorise",
});

</script>

<template>
<LayoutAuthenticated>
<SectionFullScreen v-slot="{ cardClass }" bg="pinkRed">
  <CardBox :class="cardClass">
    <div class="space-y-3">
      <h1 class="text-2xl">Pas authorisé</h1>

      <p>An Error Occurred</p>
    </div>

    <template #footer>
      <BaseButtons>
        <BaseButton label="Done" to="/" color="danger" />
      </BaseButtons>
    </template>
  </CardBox>
</SectionFullScreen>
</LayoutAuthenticated>
</template>
