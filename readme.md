# 🎵 Void Music

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-brightgreen)
![Maven](https://img.shields.io/badge/Maven-Build-blue)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-Template-darkgreen)
![Last.fm API](https://img.shields.io/badge/API-Last.fm-red)
![License](https://img.shields.io/badge/License-MIT-purple)

Aplicação web feita com Java + Spring Boot para buscar músicas utilizando a API do Last.fm.

O projeto permite pesquisar músicas por nome/artista, visualizar capas dos álbuns e navegar entre páginas de resultados.

---

# 🚀 Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring MVC
- WebClient
- Thymeleaf
- Lombok
- Jackson
- Last.fm API

---

# 📂 Estrutura do Projeto

```bash
src/
 └── main/
     ├── java/
     │    └── com/br/music/void_music/
     │         ├── controller/
     │         │     └── MusicController.java
     │         ├── dto/
     │         │     └── TrackPage.java
     │         ├── model/
     │         │     └── Track.java
     │         └── service/
     │               └── MusicService.java
     │
     └── resources/
           ├── templates/
           │     ├── index.html
           │     └── result.html
           │
           └── application.properties
```

---

# ⚙️ Configuração

## 1. Clonar o projeto

```bash
git clone https://github.com/seu-usuario/void-music.git
```

---

## 2. Entrar na pasta

```bash
cd void-music
```

---

## 3. Configurar API KEY do Last.fm

Crie uma conta em:

- https://www.last.fm/api

Depois adicione sua chave no arquivo:

```properties
src/main/resources/application.properties
```

```properties
lastfm.api.key=SUA_API_KEY
```

---

# ▶️ Executando o Projeto

## Usando Maven

```bash
./mvnw spring-boot:run
```

ou

```bash
mvn spring-boot:run
```

---

# 🌐 Acessar no navegador

```bash
http://localhost:8080
```

---

# ⚙️ Funcionalidades

- Buscar músicas
- Buscar capas de álbuns
- Paginação de resultados
- Interface simples
- Integração com API Last.fm

---

# 🔍 Exemplo de Busca

Pesquisar:

```text
Linkin Park
```

Resultado:

- Nome da música
- Nome do artista
- Capa do álbum
- Link da música no Last.fm

---

# 🧠 Como Funciona

## MusicController

Responsável pelas rotas da aplicação.

### Rotas:

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/` | Página inicial |
| GET | `/search` | Busca músicas |

---

## MusicService

Responsável pela comunicação com a API do Last.fm.

### Métodos principais:

| Método | Função |
|---|---|
| `searchTracks()` | Busca músicas |
| `fetchAlbumCover()` | Busca capa do álbum |
| `fallbackImage()` | Retorna imagem padrão |

---

# 📦 Modelo Track

Representa uma música.

```java
private String name;
private String artist;
private String imageUrl;
private String artistImageUrl;
private String url;
```

---

# 📄 DTO TrackPage

Usado para paginação.

```java
private List<Track> tracks;
private int page;
private int totalPages;
```

---

# 🛠 Melhorias Futuras

- Sistema de login
- Favoritar músicas
- Player de preview
- Tema dark mode
- Busca por álbum
- Busca por artista
- Cache de imagens
- Infinite scroll

---
# 📷 Fotos

![Void-music-home.png](src/main/java/com/br/music/void_music/img/Void-music-home.png)
![Void-music-result.png](src/main/java/com/br/music/void_music/img/Void-music-result.png)

# 👨‍💻 Autor

Projeto desenvolvido por Breno Dario.

---

# 📜 Licença

Este projeto está sob a licença MIT.