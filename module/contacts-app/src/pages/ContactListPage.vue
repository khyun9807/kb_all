<template>
  <div class="container">
    <span class="title1"><i class="fa-solid fa-address-book"></i></span>
    <span class="title1"> 연락처</span>
  </div>
  <div class="container">
    <table>
      <tr>
        <th colspan="2"><b>id</b></th>
        <th colspan="4"><b>name</b></th>
        <th colspan="6"><b>tel</b></th>
      </tr>

      <tr v-for="contact in contacts.datas" :key="contact.id">
        <td colspan="2">
          {{ contact.id }}
        </td>
        <td colspan="4">
          <img :src="contact.photo" alt="준비중" width="20" />
          <router-link :to="'/contacts/detail/' + contact.id">{{ contact.name }}</router-link>
        </td>
        <td colspan="6">
          {{ contact.tel }}
        </td>
      </tr>
    </table>
  </div>

  <div class="container e">
    <button class="btn btn-primary" type="button" @click="createClicked">
      <i class="fa-solid fa-pen-to-square"></i> 새 연락처
    </button>
  </div>
</template>

<script setup>
import { reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'

const router = useRouter()

const contacts = reactive({ datas: [] })

const getContacts = async () => {
  const resData = (await axios.get('/api/contacts')).data
  contacts.datas = resData
}

const nameClicked = () => {
  router.push()
}

const createClicked = () => {
  router.push('/contacts/write')
}

onMounted(async () => {
  await getContacts()
})
</script>

<style scoped>
.title1 {
  font-size: 3rem;
}

.e {
  display: flex;
  justify-content: end;
}
</style>
