✨ Sobre o Projeto

Este projeto foi criado com os objetivos de:

Aprender o básico de APIs REST

Entender como funciona o Spring Boot

Criar endpoints reais

Praticar lógica com rotas simples

Conhecer conceitos essenciais do backend

Usar Git e GitHub como um desenvolvedor profissional

Tudo isso fazendo na unha, com digitação manual, pra evoluir tua prática e responsabilidade no código. ✍️🔥

🛠 Tecnologias Utilizadas

Java 17

Spring Boot

Maven

Spring Web

Git + GitHub

Eclipse IDE

📌 Endpoints Implementados
1️⃣ GET /hello

Retorna um texto simples confirmando que a API está funcionando.

Exemplo de resposta:

Olá Marcelo, tua primeira API está funcionando 😎🔥

2️⃣ GET /somar?a=10&b=5

Recebe dois números como parâmetros e retorna a soma.

Exemplo:

Requisição:

http://localhost:8080/somar?a=10&b=5


Resposta:

A soma de 10 + 5 é = 15

3️⃣ GET /info

Retorna um JSON com informações sobre a API.

Exemplo de resposta:

{
  "nome": "Marcelo",
  "status": "API funcionando",
  "versao": "1.0"
}

📂 Estrutura do Projeto
📦 primeira-api-spring
 ┣ 📂 src/main/java
 ┃ ┗ 📂 com.marcelo.primeiraapi
 ┃   ┣ 📄 PrimeiraapiApplication.java
 ┃   ┗ 📄 HelloController.java
 ┣ 📂 src/main/resources
 ┃ ┗ 📄 application.properties
 ┣ 📄 pom.xml
 ┣ 📄 mvnw / mvnw.cmd
 ┗ 📄 README.md

🚀 Como Rodar o Projeto
1️⃣ Clonar o repositório
git clone https://github.com/marcelcamargo-cloud/primeira-api-spring.git

2️⃣ Entrar na pasta
cd primeira-api-spring

3️⃣ Rodar a aplicação
./mvnw spring-boot:run


Ou no Windows:

mvnw.cmd spring-boot:run


Depois é só abrir no navegador:

http://localhost:8080/hello

http://localhost:8080/somar?a=10&b=5

http://localhost:8080/info

📘 O que você aprendeu aqui

✔ Criar um projeto Spring Boot
✔ Controladores (Controllers)
✔ Endpoints com @GetMapping
✔ Receber parâmetros com @RequestParam
✔ Retornar texto e JSON
✔ Estrutura de pastas Spring
✔ Git init, commits, branches e push
✔ Subir projetos reais no GitHub como dev 💥

🔥 Próximos Passos

Nos próximos projetos, vamos começar a explorar:

Rotas POST

Receber dados via RequestBody

Criar classes de modelo

Simular um mini-banco de dados

Começar um CRUD completo

Criar teu primeiro projeto com camadas (Controller → Service → Repository)

Tu tá entrando de verdade no mundo backend, Marcelo.
E tu tá indo MUITO BEM. 😎🚀

💙 Autor

Marcelo Camargo Siqueira
Desenvolvedor em formação — Back-end (Java)
Apaixonado por tecnologia, evolução e café com programação ☕💻
GitHub: https://github.com/marcelcamargo-cloud
