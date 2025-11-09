# 📝 Secure Notes App

## 🔒 Overview
The **Secure Notes App** is a personal note-taking application designed to keep user data private and protected.  
It allows users to create, update, and delete notes securely using authentication and encryption mechanisms.  
The app ensures that sensitive information is stored safely and accessible only to authorized users.

---

## 🚀 Features
- 🔐 **User authentication** (Register/Login)
- 🧩 **JWT-based authorization** for secure API access
- ✍️ **Create, read, update, and delete** notes
- 🗝️ **Encryption** of note content for data privacy
- 💾 **Persistent storage** using a relational database
- 🌐 **RESTful API** architecture
- 🧪 **Tested endpoints** using Postman

---

## 🛠️ Tech Stack

| Category  | Technology |
|------------|-------------|
| Backend | Java, Spring Boot |
| Security | Spring Security, JWT |
| Database | H2 |
| Tools | Eclipse IDE, Git, Postman |
| Build Tool | Maven  |

---

## ⚙️ How to Run the Project

1. **Clone the repository**
   ```bash
   git clone https://github.com/sai1026/secure-notes-app.git

   
2. Open the project in Eclipse or your preferred IDE.

3. Configure your database in application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/securenotes
spring.datasource.username=your-username
spring.datasource.password=your-password

4. Run the application

From Eclipse: Right-click → Run As → Spring Boot App

Or from the command line:

mvn spring-boot:run


5. Test the endpoints using Postman or any REST client.
6. Sample API Endpoints
Method	Endpoint	Description
POST	/api/auth/register	Register a new user
POST	/api/auth/login	Login and receive JWT token
GET	/api/notes	Get all notes for logged-in user
POST	/api/notes	Create a new note
PUT	/api/notes/{id}	Update a note
DELETE	/api/notes/{id}	Delete a note

Future Enhancements

🧠 Add password reset functionality

☁️ Deploy on AWS or Render

📱 Add a frontend using React or Angular

🔔 Implement reminder notifications for notes




