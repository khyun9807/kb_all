<template>
  <div class="container">
    <span class="title1"><i class="fa-solid fa-pen-to-square"></i></span>
    <span class="title1"> 연락처 수정</span>
  </div>
  <div class="container">
    <p>name:</p>
    <input
      class="form-control mb-2"
      type="text"
      placeholder="이름을 입려가시오"
      v-model="newName"
      required
    />
    <p>tel:</p>
    <input
      class="form-control mb-2"
      type="text"
      placeholder="전화번호를 입려가시오"
      v-model="newTell"
      required
    />

    <p>address:</p>
    <input
      class="form-control mb-2"
      type="text"
      placeholder="주소를 입려가시오"
      v-model="newAddress"
    />
    <p>photo url:</p>
    <input
      class="form-control mb-2"
      type="text"
      placeholder="사진의 url을 입려가시오"
      v-model="newUrl"
    />
  </div>
  <div class="container e">
    <button class="btn btn-primary me-1" type="button" @click="rd">
      <i class="fa-solid fa-check"></i>확인
    </button>
    <button class="btn btn-primary me-1" type="button" @click="backClicked">
      <i class="fa-solid fa-rotate-left"></i>취소
    </button>
  </div>
  <div v-if="isReal" class="container e">
    <button type="button" class="btn btn-danger" @click="confirmClicked">
      정말 수정하겠습니까?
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

const newName = ref('')
const newTell = ref('')
const newAddress = ref('')
const newUrl = ref('')

const currentRoute = useRoute()
const currentId = currentRoute.params.id

const router = useRouter()

const confirmClicked = async () => {
  if (newName == '' || newTell == '') return

  const result = {
    no: contact.value.no,
    name: newName.value,
    tel: newTell.value,
    address: newAddress.value,
    photo: newUrl.value,
    id: contact.value.id,
  }
  await axios.put('/api/contacts/' + contact.value.id, result)
  router.replace('/contacts')
}

const backClicked = () => {
  //   router.back()
  router.replace('/contacts/detail/' + currentId)
}

const contacts = reactive({ datas: [] })

const getContacts = async () => {
  const resData = (await axios.get('/api/contacts')).data
  contacts.datas = resData
}

onMounted(async () => {
  await getContacts()
  findContact()
  setInit()
})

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

const setInit = () => {
  newName.value = contact.value.name
  newTell.value = contact.value.tel
  newAddress.value = contact.value.address
  newUrl.value = contact.value.photo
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
