<template>
  <div>
    <audio controls :src="music"></audio>
  </div>
</template>

<script setup>
import music from "@/assets/musicDemo/assets/music.mp3"
</script>

<style scoped>
audio{
  width:450px;
  margin-left: 34%;
}
</style>