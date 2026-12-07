# 🛒 Smart Marketplace Search and Real-Time Analytics System

A full-stack Smart Marketplace application designed to simplify product discovery through category-based search, price filtering, product listings, and an analytics dashboard.

The system combines a modern React frontend with a Spring Boot backend to provide a user-friendly marketplace experience and marketplace performance insights.

---

## 📌 Project Overview

The **Smart Marketplace Search and Real-Time Analytics System** is a web-based application that allows users to explore products, search by category, filter products based on price, and view marketplace analytics.

The project focuses on applying software engineering concepts, search functionality, algorithm engineering, and advanced data structures to build an interactive marketplace platform.

## 🎯 Project Objectives

- Develop a user-friendly online marketplace.
- Implement category-based product search.
- Apply price-based product filtering.
- Display product information in an organized catalogue.
- Provide marketplace metrics and analytics.
- Integrate frontend and backend services.
- Demonstrate practical application of algorithm engineering and advanced data structures.

## ✨ Key Features

### 1. Product Catalogue
- Display available marketplace products.
- Organize products by category.
- Show product details and pricing.
- Display product availability and stock information.

### 2. Smart Search
- Search products using category-based queries.
- Support marketplace product discovery.
- Display matching product results.

### 3. Price Filtering
- Filter products using a maximum price.
- Search within selected product categories.
- Reset filters to view the complete catalogue.

### 4. Analytics Dashboard
- Display marketplace analytics.
- Present search performance metrics.
- Provide insights through an analytics panel.

### 5. User Interface
- Modern React-based interface.
- Responsive marketplace layout.
- Product cards and category navigation.
- Integrated search bar and navigation controls.

## 🛠️ Technology Stack

| Component | Technology |
|---|---|
| Frontend | React.js, TypeScript |
| Build Tool | Vite |
| Backend | Java, Spring Boot |
| Build Management | Maven |
| Database | H2 Database |
| Styling | CSS |
| Development Environment | Visual Studio Code |

## 🏗️ System Architecture

The application follows a frontend-backend architecture.

```text
              USER
                |
                v
       REACT FRONTEND
       (React + TypeScript)
                |
                v
          SEARCH REQUEST
                |
                v
       SPRING BOOT BACKEND
                |
                v
          PRODUCT SERVICE
                |
                v
          H2 DATABASE
                |
                v
       SEARCH & ANALYTICS
                |
                v
        JSON RESPONSE
                |
                v
       REACT DASHBOARD
```

## 📂 Project Structure

```text
Smart-Marketplace-Search-and-Real-Time-Analytics-System/
│
└── SmartWeb/
    │
    ├── frontend/
    │   ├── src/
    │   │   ├── components/
    │   │   ├── services/
    │   │   ├── types/
    │   │   └── App.tsx
    │   ├── index.html
    │   ├── package.json
    │   └── vite.config.ts
    │
    └── backend/
        ├── src/
        │   └── main/
        │       ├── java/
        │       └── resources/
        └── pom.xml
```

## ⚙️ Installation and Setup

### Prerequisites

Install the following:

- Node.js and npm
- Java JDK 21
- Apache Maven 3.9+
- Visual Studio Code

### 1. Clone the Repository

```bash
git clone https://github.com/majjisairoshan/Smart-Marketplace-Search-and-Real-Time-Analytics-System.git
```

### 2. Open the Project

```bash
cd Smart-Marketplace-Search-and-Real-Time-Analytics-System/SmartWeb
```

### 3. Start the Backend

Open a terminal:

```bash
cd backend
mvn spring-boot:run
```

The backend runs at:

http://localhost:8080

### 4. Start the Frontend

Open another terminal:

```bash
cd frontend
npm install
npm run dev
```

The frontend runs at:

http://localhost:5173

### 5. Access the Application

Open your browser and visit:

http://localhost:5173

Make sure both frontend and backend servers are running.

## 🗄️ Database

The application currently uses an H2 in-memory database.

- Database: H2
- JDBC URL: `jdbc:h2:mem:smartwebdb`
- H2 Console: `http://localhost:8080/h2-console`

**Note:** Since the database is configured in memory, its data is reset when the backend application restarts.

## 📊 Project Modules

| Module | Description |
|---|---|
| Product Management | Manages marketplace products |
| Search Module | Handles category-based product searches |
| Filtering Module | Filters products using maximum price |
| Metrics Panel | Displays search-related metrics |
| Analytics Panel | Presents marketplace analytics |
| Frontend Integration | Connects the user interface with backend services |

## 🔬 Academic Relevance

This project demonstrates practical implementation of:

- Full-stack application development
- Algorithm Engineering
- Advanced Data Structures
- Search and filtering techniques
- Database integration
- Software testing and evaluation
- Analytics-driven application development

## 🚀 Future Enhancements

- User registration and authentication.
- Shopping cart and order management.
- Advanced search and ranking algorithms.
- Personalized product recommendations.
- Persistent database integration.
- Enhanced real-time analytics and visualizations.
- Cloud deployment and performance optimization.

## 👨‍💻 Developer

**Majji Sai Roshan**

M.Tech – Artificial Intelligence and Data Science  
KL University  
Academic Year: 2026–2027

### Connect With Me

- **GitHub:** https://github.com/majjisairoshan
- **LinkedIn:** https://www.linkedin.com/in/majji-sai-roshan-237947261/
- **Portfolio:** https://majji-sai-roshan.netlify.app/

---

## 📌 Project Repository

[Smart Marketplace Search and Real-Time Analytics System](https://github.com/majjisairoshan/Smart-Marketplace-Search-and-Real-Time-Analytics-System)

⭐ If you find this project interesting, consider giving the repository a star.

---

*Developed as an academic project to explore full-stack development, marketplace search, algorithm engineering, and real-time analytics.*
