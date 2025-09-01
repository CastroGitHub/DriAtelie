<template>
  <div>
    <h1>{{ mensagem }}</h1>
  </div>
</template>

<script>

export default {
  name: "HelloMessage",
  data() {
    return {
      mensagem: "",
    };
  },

  mounted() {
    fetch("http://localhost:8080/api/hello")
      .then(response => response.text()) // como o Spring retorna String simples
      .then(data => {
        this.mensagem = data;
      })
      .catch(error => {
        console.error("Erro ao buscar mensagem:", error);
      });
  }
};

</script>
