<template>
  <div class="container">
    <span class="title1"><i class="fa-solid fa-pen-to-square"></i></span>
    <span class="title1">새 연락처</span>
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
    <button class="btn btn-primary" type="button" @click="backClicked">
      <i class="fa-solid fa-rotate-left"></i>취소
    </button>
  </div>
  <div v-if="isReal" class="container e">
    <button type="button" class="btn btn-danger" @click="confirmClicked">
      정말 저장하겠습니까?
    </button>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'
const rd = () => {
  isReal.value = true
}
const isReal = ref(false)

const newName = ref('')
const newTell = ref('')
const newAddress = ref('')
const newUrl = ref('')

const router = useRouter()

const confirmClicked = async () => {
  if (newName.value == '' || newTell.value == '') {
    console.log('none')
    return
  }
  if (newName.value.length == 0 || newTell.value.length == 0) {
    console.log('none2')
    return
  }

  const result = {
    no: Date.now().toString(),
    name: newName.value,
    tel: newTell.value,
    address: newAddress.value,
    photo: newUrl.value,
  }
  await axios.post('/api/contacts', result)
  router.replace('/contacts')
}

const backClicked = () => {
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
