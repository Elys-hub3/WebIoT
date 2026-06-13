<script setup>
import { onMounted, computed, ref } from 'vue'
import { useMainStore } from '@/stores/main'
import { mdiEye, mdiTrashCan, mdiCheck } from '@mdi/js'
import CardBoxModal from '@/components/CardBoxModal.vue'
import TableCheckboxCell from '@/components/TableCheckboxCell.vue'
import BaseLevel from '@/components/BaseLevel.vue'
//import BaseButtons from '@/components/BaseButtons.vue'
import BaseButton from '@/components/BaseButton.vue'
import UserAvatar from '@/components/UserAvatar.vue'
import apiSpring from "@/services/apiSpring"

defineProps({
  checkable: Boolean,
})

const eleveurs = ref([])

const loadUsers = async () => {
  const res = await apiSpring.get("/admin/users")
  eleveurs.value = res.data
}

const activate = async (id) => {
  await apiSpring.post(`/admin/approve/${id}`)
  loadUsers()
}

const mainStore = useMainStore()

const items = computed(() => mainStore.us)

const isModalActive = ref(false)

const isModalDangerActive = ref(false)

const perPage = ref(5)

const currentPage = ref(0)

const checkedRows = ref([])

const itemsPaginated = computed(() =>
  eleveurs.value.slice(perPage.value * currentPage.value, perPage.value * (currentPage.value + 1)),
)

const numPages = computed(() => Math.ceil(eleveurs.value.length / perPage.value))

const currentPageHuman = computed(() => currentPage.value + 1)

const pagesList = computed(() => {
  const pagesList = []

  for (let i = 0; i < numPages.value; i++) {
    pagesList.push(i)
  }

  return pagesList
})

const remove = (arr, cb) => {
  const newArr = []

  arr.forEach((item) => {
    if (!cb(item)) {
      newArr.push(item)
    }
  })

  return newArr
}

const checked = (isChecked, u) => {
  if (isChecked) {
    checkedRows.value.push(u)
  } else {
    checkedRows.value = remove(checkedRows.value, (row) => row.id === u.id)
  }
}
onMounted(loadUsers)
</script>

<template>
  <CardBoxModal v-model="isModalActive" title="Sample modal">
    <p>Lorem ipsum dolor sit amet <b>adipiscing elit</b></p>
    <p>This is sample modal</p>
  </CardBoxModal>

  <CardBoxModal v-model="isModalDangerActive" title="Please confirm" button="danger" has-cancel>
    <p>Lorem ipsum dolor sit amet <b>adipiscing elit</b></p>
    <p>This is sample modal</p>
  </CardBoxModal>

  <table>
    <thead>
      <tr>
        <th v-if="checkable" />
        <th />
        <th>Nom</th>
        <th>Prenom</th>
        <th>Email</th>
        <th>Ferme</th>
        <th>Role</th>
        <th>Active</th>
        <th />
      </tr>
    </thead>
    <tbody>
      <tr v-for="u in itemsPaginated" :key="u.id">
        <TableCheckboxCell v-if="checkable" @checked="checked($event, u)" />
        <td class="border-b-0 before:hidden lg:w-6">
          <UserAvatar :username="u.nom" class="mx-auto h-24 w-24 lg:h-6 lg:w-6" />
        </td>
        <td data-label="Prenom">
          {{ u.nom }}
        </td>
        <td data-label="Email">
          {{ u.prenom }}
        </td>
         <td data-label="Email">
          {{ u.email }}
        </td>
         <td data-label="Ferme">
          {{ u.ferme }}
        </td>
        <td data-label="Ferme">
          {{ u.role.name }}
        </td>
        <td data-label="Created">
            {{ u.active }}
        </td>
        <td data-label="Created" class="whitespace-nowrap lg:w-1">
          <small class="text-gray-500 dark:text-slate-400" :title="u.created">{{
            u.created
          }}</small>
        </td>
        <td class="whitespace-nowrap before:hidden lg:w-1">
            <BaseButton color="info" :icon="mdiEye" small @click="isModalActive = true" />
            <BaseButton
              color="danger"
              :icon="mdiTrashCan"
              small
              @click="isModalDangerActive = true"
            />
            <BaseButton
              color="success"
              :icon="mdiCheck"
              small
              @click="activate(u.id)"
            >
            Activer
            </BaseButton>
        </td>
      </tr>
    </tbody>
  </table>
  <div class="border-t border-gray-100 p-3 lg:px-6 dark:border-slate-800">
    <BaseLevel>
      <BaseButtons>
        <BaseButton
          v-for="page in pagesList"
          :key="page"
          :active="page === currentPage"
          :label="page + 1"
          :color="page === currentPage ? 'lightDark' : 'whiteDark'"
          small
          @click="currentPage = page"
        />
      </BaseButtons>
      <small>Page {{ currentPageHuman }} of {{ numPages }}</small>
    </BaseLevel>
  </div>
</template>
