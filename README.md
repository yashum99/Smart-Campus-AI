# 🚀 SmartCampusAI

### 🧠 AI-Powered Smart Campus Backend System

> A production-style backend system built using **Spring Boot**, integrating **Kafka (event-driven architecture)**, **Redis (caching)**, and **Local AI (Ollama)** to generate intelligent student performance insights.

---

# ✨ Project Overview

SmartCampusAI is designed to simulate a **real-world campus management system**, focusing on scalability, performance, and intelligent decision-making.

It goes beyond CRUD by incorporating:

* **Event-driven workflows**
* **Caching for performance optimization**
* **AI-powered analytics based on real data**

---

# 🔥 Key Highlights

* ⚡ Built with **clean layered architecture** (Controller → Service → Repository)
* 📡 Implemented **Kafka-based event publishing & consumption**
* ⚡ Integrated **Redis caching** to reduce DB load
* 🤖 Developed **AI-powered student performance insights**
* 🧠 Applied **prompt engineering** for meaningful AI responses
* 🛡️ Implemented **global exception handling & logging**
* 🔄 Designed with **scalability and modularity in mind**

---

# 🏗️ Architecture

```id="h1r3x9"
Client → Controller → Service → Repository → Database
                      ↓
                  Kafka (Events)
                      ↓
                 Consumer Logs

GET APIs → Redis Cache → Faster Response

AI Module → Ollama (Local LLM) → Smart Insights
```

---

# 🧠 Core Modules

## 🎓 Student Service

* Create and manage student records
* Email uniqueness validation
* DTO-based data transfer

## 📚 Course Service

* Manage course lifecycle
* Unique course code validation

## 🔗 Enrollment Service

* Enroll students into courses
* Prevent duplicate enrollments
* Maintain relationships using JPA

## 📊 Attendance Management

* Track attendance per course
* Validate range (0–100%)

---

# ⚡ Event-Driven System (Kafka)

Implemented asynchronous communication:

### Events Published:

* 📌 Student Enrollment Event
* 📌 Attendance Update Event

### Benefits:

* Loose coupling
* Scalable design
* Real-time processing

---

# ⚡ Caching Layer (Redis)

* Cached frequently accessed data (Student, Course)
* Reduced database hits
* Improved API response time

---

# 🤖 AI Integration (Ollama - Local LLM)

### Feature:

Generate **student performance summaries** using real data.

### AI Inputs:

* Student details
* Course enrollments
* Attendance percentage

### AI Output:

* Performance summary
* Risk classification (LOW / MEDIUM / HIGH)

### Example:

```json id="t4u1pd"
{
  "studentId": 2,
  "summary": "Yaswant's average attendance is 92.5%, indicating strong academic consistency and engagement.",
  "riskLevel": "LOW"
}
```

👉 Runs locally using **Ollama (Gemma/Mistral)** — no API cost.

---

# 🛠️ Tech Stack

| Layer      | Technology         |
| ---------- | ------------------ |
| Backend    | Spring Boot, Java  |
| Database   | MySQL / H2         |
| Messaging  | Apache Kafka       |
| Caching    | Redis              |
| AI         | Ollama (Local LLM) |
| Build Tool | Maven              |

---

# 📁 Project Structure

```id="n3t9k1"
controller/
service/
service/impl/
repository/
entity/
dto/
exception/
config/
ai/
```

---

# 🔌 REST API Endpoints

### Student APIs

* `POST /students`
* `GET /students/{id}`
* `GET /students`

### Course APIs

* `POST /courses`
* `GET /courses/{id}`
* `GET /courses`

### Enrollment APIs

* `POST /enrollments`
* `GET /enrollments`
* `GET /enrollments/student/{id}`
* `GET /enrollments/course/{id}`

### Attendance API

* `PUT /enrollments/attendance`

### AI API

* `GET /ai/students/{id}/summary`

---

# ⚙️ Setup Guide

## 1️⃣ Clone Repository

```bash id="c6h7vr"
git clone https://github.com/your-username/SmartCampusAI.git
cd SmartCampusAI
```

---

## 2️⃣ Start Services

### Kafka

```bash id="1kghm1"
zookeeper-server-start.sh config/zookeeper.properties
kafka-server-start.sh config/server.properties
```

### Redis

```bash id="0b5y7x"
redis-server
```

---

## 3️⃣ Setup AI (Ollama)

Install:
👉 https://ollama.com

Download model:

```bash id="z8zjhg"
ollama pull gemma:2b
```

---

## 4️⃣ Configure Properties

```properties id="0mp2yx"
spring.datasource.url=jdbc:mysql://localhost:3306/smartcampus
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update

spring.kafka.bootstrap-servers=localhost:9092

spring.data.redis.host=localhost
spring.data.redis.port=6379

ai.api.url=http://localhost:11434/api/generate
ai.model=gemma:2b
```

---

## 5️⃣ Run Application

```bash id="hht9bn"
mvn spring-boot:run
```

---

# 💡 What Makes This Project Stand Out?

* Not just CRUD — includes **distributed system concepts**
* Demonstrates **real-world backend patterns**
* Combines **AI + Kafka + Redis in one system**
* Shows ability to design **scalable architecture**
* Uses **local AI for cost-free intelligent features**

---

# 🚀 Future Enhancements

* 🔐 Spring Security + JWT Authentication
* 📄 Swagger API Documentation
* 🤖 AI Chatbot for student queries
* 📊 Admin dashboard with analytics
* 📩 Notification system (Email/SMS)

---

# 👨‍💻 Author

**YASHWANT MISHRA**

---

# ⭐ Show Your Support

If you found this project helpful, give it a ⭐ on GitHub!
