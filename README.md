# 📚 EduList — Exercise Generator

API REST para geração automática de exercícios educacionais com Inteligência Artificial. Utilizando o modelo **LLaMA 3.3 70B** via [Groq](https://groq.com), a aplicação recebe um tema, matéria e nível de dificuldade e retorna uma lista de exercícios prontos para uso.

---

## ✨ Funcionalidades

- Geração de exercícios via IA (LLaMA 3.3 70B)
- Configuração de matéria, tema, dificuldade e quantidade
- Endpoint REST simples para integração com qualquer frontend ou serviço
- Respostas rápidas graças à infraestrutura de inferência da Groq

---

## 🛠️ Tecnologias

- **Java 17**
- **Spring Boot 4.0.3**
- **Spring WebFlux** (WebClient para chamadas reativas à API Groq)
- **Spring Web MVC**
- **Lombok**
- **Maven**

---

## ⚙️ Pré-requisitos

- Java 17+
- Maven
- Conta e chave de API na [Groq](https://console.groq.com)

---

## 🔧 Configuração

Adicione sua chave de API do Groq no arquivo `src/main/resources/application.properties`:

```properties
spring.application.name=exercise-generator
groq.api.key=sua_chave_aqui
```

Ou configure via variável de ambiente e referencie no `application.properties`:

```properties
groq.api.key=${GROQ_API_KEY}
```

```bash
export GROQ_API_KEY=sua_chave_aqui
```

---

## ▶️ Como executar

Clone o repositório e navegue até a pasta do projeto:

```bash
git clone https://github.com/seu-usuario/EduList.git
cd EduList/exercise-generator
```

Execute com o Maven Wrapper:

```bash
./mvnw spring-boot:run
```

Ou no Windows:

```bash
mvnw.cmd spring-boot:run
```

A aplicação sobe por padrão em `http://localhost:8080`.

---

## 📡 Endpoints

### `POST /exercises/generate`

Gera uma lista de exercícios com base nos parâmetros enviados.

**Request Body (JSON):**

```json
{
  "subject": "Matemática",
  "topic": "Equações do 2º grau",
  "difficulty": "médio",
  "quantity": 5
}
```

| Campo        | Tipo    | Descrição                                        |
|--------------|---------|--------------------------------------------------|
| `subject`    | String  | Matéria (ex: Matemática, Português, História)    |
| `topic`      | String  | Tópico específico dentro da matéria              |
| `difficulty` | String  | Nível de dificuldade (ex: fácil, médio, difícil) |
| `quantity`   | Integer | Número de exercícios a serem gerados             |

**Response (JSON):**

```json
{
  "content": "1. Resolva a equação x² - 5x + 6 = 0...\n2. ..."
}
```

**Exemplo com cURL:**

```bash
curl -X POST http://localhost:8080/exercises/generate \
  -H "Content-Type: application/json" \
  -d '{
    "subject": "Matemática",
    "topic": "Equações do 2º grau",
    "difficulty": "médio",
    "quantity": 5
  }'
```

---

## 📁 Estrutura do Projeto

```
exercise-generator/
├── src/
│   └── main/
│       ├── java/com/edulist/exercise_generator/
│       │   ├── config/
│       │   │   └── AIConfig.java            # Bean do WebClient
│       │   ├── controller/
│       │   │   └── ExerciseController.java  # Endpoint REST
│       │   ├── model/
│       │   │   ├── ExerciseRequest.java     # DTO da requisição
│       │   │   ├── ExerciseResponse.java    # DTO da resposta
│       │   │   ├── ResponseDTO.java         # Mapeamento da resposta Groq
│       │   │   ├── ChoiceDTO.java           # Choice da API Groq
│       │   │   └── MessageDTO.java          # Mensagem da API Groq
│       │   └── service/
│       │       └── AIExerciseService.java   # Lógica de geração via IA
│       └── resources/
│           └── application.properties
└── pom.xml
```

---

## 🤖 Modelo de IA

A aplicação utiliza o modelo **`llama-3.3-70b-versatile`** via API da Groq, que oferece inferência de alta velocidade. Os exercícios são gerados em português com base no prompt montado dinamicamente a partir dos parâmetros da requisição.
