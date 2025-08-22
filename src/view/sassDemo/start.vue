<template>
  <div>
    <div class="layer1"></div>
    <div class="layer2"></div>
    <div class="layer3"></div>
    <div class="layer4"></div>
    <div class="layer5"></div>
    <div class="title">星空</div>
  </div>
</template>

<style lang="scss" scoped>
.title{
  position: absolute;
  top:50%;
  left: 0;
  right: 0;
  color: #fff;
  text-align: center;
  font-family: 'lato',sans-serif;
  font-weight: 300;
  font-size: 50px;
  letter-spacing: 10px;
  margin-top: -60px;
  padding-left: 10px;
  //渐变颜色字设置
  background: linear-gradient(white,#38395a);
  background-clip: text;
  -webkit-background-clip: text;
  color: transparent;
}

@function createShadow($n){
  $shadow: '10vw 10vh #fff';
  @for $i from 2 through $n {
    $shadow: '#{$shadow}, #{random(100)}vw #{random(100)}vh #fff';
  }
  @return unquote($shadow);
}
$count:1000;
$duration:400s;
@for $i from 1 through 3 {
  $count: floor(calc($count /2));
  $duration: floor(calc($duration /2));
  .layer#{$i}{
    $size:#{$i}px;
    position: fixed;
    width: $size;
    height: $size;
    border-radius:50%;
    left: 0;
    top: 0;
    box-shadow: createShadow($count);
    animation: moveUp $duration linear infinite;
    &::after{
      content: '';
      position: fixed;
      left: 0;
      top:100vh;
      width: inherit;
      height: inherit;
      border-radius: inherit;
      box-shadow: inherit;
    }
  }
}


@keyframes moveUp {
  100%{
    transform: translateY(-100vh);
  }
}
</style>
