<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { mdiAccount, mdiAsterisk } from '@mdi/js'
import { useHead } from "@vueuse/head"
import apiSpring from "@/services/apiSpring"
import SectionFullScreen from '@/components/SectionFullScreen.vue'
import CardBox from '@/components/CardBox.vue'
import FormCheckRadio from '@/components/FormCheckRadio.vue'
import FormField from '@/components/FormField.vue'
import FormControl from '@/components/FormControl.vue'
import FormValidationErrors from '@/components/FormValidationErrors.vue'
import NotificationBarInCard from '@/components/NotificationBarInCard.vue'
import BaseButton from '@/components/BaseButton.vue'
import BaseButtons from '@/components/BaseButtons.vue'
import BaseLevel from '@/components/BaseLevel.vue'
import LayoutGuest from '@/layouts/LayoutGuest.vue'
import { useAuthStore } from '@/stores/auth'


useHead({
  title: "Connexion",
});

const props = defineProps({
  canResetPassword: Boolean,
  status: {
    type: String,
    default: null,
  },
});

const auth = useAuthStore()
const errors = ref({})

const form = reactive({
  email: 'john@doe.fr',
  password: 'highly-secure-password-fYjUw-',
  remember: true,
})

const router = useRouter()

const submit = async () => {
  errors.value = {}

  try {
    await auth.login(form)
  } catch (err) {

    // 🔥 récupération erreurs backend Spring
    if (err.response && err.response.data) {
      errors.value = err.response.data
    } else {
      errors.value = {
        general: "Une erreur est survenue"
      }
    }
  }
}
const logout = () => {
  localStorage.clear()
  router.push('/login')
}
</script>

<template>
  <LayoutGuest>

    <SectionFullScreen v-slot="{ cardClass }" bg="purplePink">
      <CardBox :class="cardClass" is-form @submit.prevent="submit">
        <FormValidationErrors :errors="errors" />

        <NotificationBarInCard v-if="status" color="info">
          {{ status }}
        </NotificationBarInCard>

        <FormField label="Login" help="Please enter your login">
          <FormControl
            v-model="form.email"
            :icon="mdiAccount"
            name="login"
            autocomplete="username"
          />
        </FormField>

        <FormField label="Password" help="Please enter your password">
          <FormControl
            v-model="form.password"
            :icon="mdiAsterisk"
            type="password"
            name="password"
            autocomplete="current-password"
          />
        </FormField>

        <FormCheckRadio
          v-model="form.remember"
          name="remember"
          label="Remember"
          :input-value="true"
        />

        <template #footer>
          <BaseLevel>
            <BaseButtons>
              <BaseButton 
              type="submit" 
              color="info" 
              label="Login"
              :class="{ 'opacity-25': form.processing }"
              :disabled="form.processing" 
              />
              <BaseButton
              v-if="canResetPassword"
              :route="password.request()"  
              color="info" 
              outline 
              label="Reprendre" />
              <BaseButton
              type="logout"
              @click="logout" 
              color="info" 
              outline 
              label="Retour" />
            </BaseButtons>
            <router-link to="/">Inscription</router-link>
          </BaseLevel>  
        </template>
      </CardBox>
    </SectionFullScreen>
  </LayoutGuest>
</template>
