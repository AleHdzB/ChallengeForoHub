# ChallengeForoHub

ChallengeForoHub is a **Java-based REST API** developed as part of the **Oracle Next Education (ONE) G8 program**.  
This backend application provides a complete **forum management system** with user authentication, topic creation, and secure data storage in a **PostgreSQL** database.

## 🚀 Features
- User authentication with JWT (JSON Web Tokens)
- Create, list, and delete forum topics
- PostgreSQL integration with Spring Data JPA
- RESTful API ready for testing with **Insomnia** or **Postman**

## 🛠️ Tech Stack
- **Java 17+**
- **Spring Boot 3**
- **PostgreSQL**
- **Maven**
- **JWT Authentication**

## 📌 API Endpoints
- `GET /topics` → List all topics
- `POST /topics` → Create a new topic *(requires authentication)*
- `DELETE /topics/{id}` → Delete a topic *(requires authentication)*

## ▶️ Running the Project
1. Clone this repository:
   ```bash
   git clone https://github.com/your-username/ChallengeForoHub.git
   ```
2. Configure PostgreSQL database in `application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/foro
   spring.datasource.username=postgres
   spring.datasource.password=yourpassword
   spring.jpa.hibernate.ddl-auto=update
   ```
3. Run the project with Maven:
   ```bash
   mvn spring-boot:run
   ```

## 📬 Testing with Insomnia
Use **Insomnia** to test endpoints.  
- Authenticate a user to get a **JWT token**.  
- Pass the token as a **Bearer Token** in your requests.  

## 📖 License
This project is licensed under the MIT License.
