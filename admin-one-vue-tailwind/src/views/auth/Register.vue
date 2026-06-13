<script setup>
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import apiSpring from "@/services/apiSpring"
import { useHead } from "@vueuse/head"
import { mdiAccount, mdiMail, mdiPresentation, mdiPhone, mdiHome } from '@mdi/js'
import CardBox from '@/components/CardBox.vue'
import FormField from '@/components/FormField.vue'
import FormControl from '@/components/FormControl.vue'
import BaseButton from '@/components/BaseButton.vue'
import BaseButtons from '@/components/BaseButtons.vue'
import SectionFullScreen from '@/components/SectionFullScreen.vue'
import LayoutAuthenticated from '@/layouts/LayoutAuthenticated.vue'
import FormValidationErrors from '@/components/FormValidationErrors.vue'
import NotificationBarInCard from '@/components/NotificationBarInCard.vue'


useHead({
  title: "Inscription",
});

const router = useRouter()
const role = ref('eleveur')

const activeBtn = 'w-1/2 mr-2 bg-green-600 text-white py-2 rounded-lg'
const inactiveBtn = 'w-1/2 mr-2 bg-gray-200 py-2 rounded-lg'

const form = reactive({
  nom: 'JOHAN',
  prenom: 'Najô',
  email: 'john.doe@example.com',
  password: '',
  telephone: '01....',
  password: '',
  ferme: '',
  adresse: '',
  codePostal: '',
  entreprise: '',
  sigle: ''
})

const submit = async () => {
  const payload = {
    role: role.value.toUpperCase(),
    ...form
  }

  const res = await apiSpring.post("/auth/register", payload)
  console.log(res.data)

  localStorage.setItem("token", res.data.token)
  localStorage.setItem("role", res.data.role)

  if (!form.email || !form.nom || !form.prenom) {
    alert("Champs obligatoires manquants")
    return
  }

  // Simulation navigation
  if (res.data.role === 'ELEVEUR') {
    router.push('/login')
  } else if (res.data.role === 'ADMIN') {
    router.push('/login')
  } else {
    router.push('/error')
  }
}

const login = () => {
  localStorage.clear()
  router.push('/login')
}
const formStatusWithHeader = ref(true)

const formStatusCurrent = ref(0)

const formStatusOptions = ['info', 'success', 'danger', 'warning']

const formStatusSubmit = () => {
  formStatusCurrent.value = formStatusOptions[formStatusCurrent.value + 1]
    ? formStatusCurrent.value + 1
    : 0
}
</script>

<template>
  <LayoutAuthenticated>

    <SectionFullScreen v-slot="{ cardClass }" bg="purplePink">
      <!--<div class="min-h-screen flex items-center justify-center bg-gray-100">
        <div class="bg-white p-8 rounded-xl shadow-lg w-full max-w-md">
        </div>
      </div>-->
       <!-- Formulaire -->
      <CardBox :class="cardClass" is-form @submit.prevent="submit">
        <FormValidationErrors />
        
        <NotificationBarInCard v-if="status" color="info">
          {{ status }}
        </NotificationBarInCard>
  
        <!-- Choix du rôle -->
        <div class="flex justify-between mb-6">
          <button
            @click="role = 'eleveur'"
            :class="role === 'eleveur' ? activeBtn : inactiveBtn"
          >
            🐄 Éleveur
          </button>
  
          <button
            @click="role = 'admin'"
            :class="role === 'admin' ? activeBtn : inactiveBtn"
          >
            🛠️ Administrateur
          </button>
        </div>
        <FormField label="Votre Nom et Prénom">
          <FormControl v-model="form.nom" type="text" :icon="mdiAccount" />
          <FormControl v-model="form.prenom" type="text" :icon="mdiPresentation" />
        </FormField>
        <FormField label="Email" label-for="email" help="Entrer votre mail">
          <FormControl 
          v-model="form.email" 
          id="email" 
          type="email" 
          :icon="mdiMail" 
          autocomplete="email" 
          required 
          />
        </FormField>
        <FormField label="Télepnone" label-for="telephone" help="n'oublie pas le 01">
          <FormControl 
          v-model="form.telephone"
          id="telephone"  
          type="tel" 
          :icon="mdiPhone" 
          autocomplete="telephone"
          required
          />
        </FormField>
        <FormField label="Password" label-for="password" help="Entrer le mot de passe">
          <FormControl
            v-model="form.password"
            id="password"
            :icon="mdiFormTextboxPassword"
            type="password"
            autocomplete="new-password"
            required
          />
        </FormField>

        <!--<FormField
          label="Confirm Password"
          label-for="password_confirmation"
          help="Veuillez confirmer"
        >
          <FormControl
            v-model="form.password_confirmation"
            id="password_confirmation"
            :icon="mdiFormTextboxPassword"
            type="password"
            autocomplete="new-password"
            required
          />
        </FormField>-->

        <!-- Champs Eleveur -->
        <div v-if="role === 'eleveur'" >
          <FormField >
            <FormControl 
            v-model="form.ferme" 
            id="ferme"
            type="text" 
            :icon="mdiHome"
            autocomplete="ferme" 
            placeholder="Nom de la ferme"
            required 
            />
          </FormField>
          <FormField >
            <FormControl 
            v-model="form.adresse"
            id="adresse" 
            type="text"
            autocomplete="adresse" 
            placeholder="Adresse physique"
            required 
            />
          </FormField>
          <FormField >
            <FormControl 
            v-model="form.codePostal"
            id="codePostal" 
            type="text" 
            autocomplete="codePostal"
            placeholder="Code postal"
            required 
            />
          </FormField>
          <FormField >
            <FormControl 
            v-model="form.entreprise" 
            id="entreprise"
            type="text" 
            autocomplete="entreprise"
            placeholder="Nom de l'entreprise"
            required
            />
          </FormField>
          <FormField >
            <FormControl 
            v-model="form.sigle" 
            id="sigle"
            type="text" 
            autocomplete="sigle"
            placeholder="Sigle" 
            required
            />
          </FormField>
        </div>
        <template #footer>
          <BaseButtons>
            <BaseButton type="submit" color="info" label="Envoyer" :class="{ 'opacity-25': form.processing }" :disabled="form.processing" />
            <BaseButton type="reset" color="info" outline label="Annuler" />
            <BaseButton @click="login" color="info" outline label="Login" />
          </BaseButtons>
        </template>

        <!--<button
          type="submit"
          class="w-full bg-green-600 hover:bg-green-700 text-white py-2 rounded-lg mt-4"
        >
          Envoyer
        </button>-->
      </CardBox>
    </SectionFullScreen>
  </LayoutAuthenticated>  
</template>
  
<style scoped>
  
</style>
