<template>
  <div class="container">
    <span class="title1"><i class="fa-solid fa-address-book"></i></span>
    <span class="title1"> 연락처</span>
  </div>
  <div class="container">
    <table>
      <tr>
        <th rowspan="5"><img :src="contact.photo" alt="준비중" width="150" /></th>
      </tr>
      <tr>
        <td>id</td>
        <td>{{ contact.id }}</td>
      </tr>
      <tr>
        <td>name</td>
        <td>{{ contact.name }}</td>
      </tr>
      <tr>
        <td>tel</td>
        <td>{{ contact.tel }}</td>
      </tr>
      <tr>
        <td>address</td>
        <td>{{ contact.address }}</td>
      </tr>
    </table>
  </div>
  <div class="container e">
    <button class="btn btn-primary me-1" type="button" @click="listClicked">
      <i class="fa-solid fa-list"></i>
      <span>목록</span>
    </button>
    <button class="btn btn-primary me-1" type="button" @click="editClicked">
      <i class="fa-solid fa-pen-to-square"></i>
      <span>수정</span>
    </button>
    <button class="btn btn-danger me-1" type="button" @click="rd">
      <i class="fa-solid fa-trashcan"></i>
      <span>삭제</span>
    </button>
  </div>
  <div v-if="isReal" class="container e">
    <button type="button" class="btn btn-danger" @click="deleteClicked">
      정말 삭제하겠습니까?
    </button>
  </div>
</template>
<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import axios from 'axios'

const rd = () => {
  isReal.value = true
}
const isReal = ref(false)

const currentRoute = useRoute()
const currentId = currentRoute.params.id

const router = useRouter()

const contacts = reactive({ datas: [] })

const getContacts = async () => {
  const resData = (await axios.get('/api/contacts')).data
  contacts.datas = resData
}

const contact = ref({
  no: '9',
  name: 'Kalisa Ross',
  tel: '010-3456-8297',
  address: '서울시',
  photo: 'https://contactsvc.bmaster.kro.kr/photos/Fhd0masEgx',
  id: 'bc97',
})

const findContact = () => {
  for (let i = 0; i < contacts.datas.length; i++) {
    if (contacts.datas[i].id === currentId) {
      contact.value = contacts.datas[i]
      break
    }
  }
}

onMounted(async () => {
  await getContacts()
  findContact()
})

const listClicked = () => {
  router.replace('/contacts')
}
const editClicked = () => {
  router.push('/contacts/edit/' + currentId)
}
const deleteClicked = async () => {
  await axios.delete('/api/contacts/' + currentId)
  router.replace('/contacts')
}
</script>
<style scoped>
.title1 {
  font-size: 3rem;
}

.e {
  display: flex;
  justify-content: center;
}
</style>
