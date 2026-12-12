<<<<<<< HEAD
# Smart Marketplace Search and Real-Time Analytics System

Project-based implementation for **26CS5206E** (Algorithm Engineering & Advanced Data Structures) covering Sessions 1–12.

## Title

**Smart Marketplace Search and Real-Time Analytics System**

## Capabilities Implemented

| Session | Topic | Implementation |
|---------|-------|----------------|
| L1/T1 | Catalogue ingestion & baseline linear scan | Product fixture, exact in-stock scan, operation counts, metrics panel |
| L2/T2 | Hardware performance bottlenecks | Contiguous vs indirect access comparison, cache/branch/SIMD notes |
| L3/T3 | Amortised analysis of growing event storage | DoublingBuffer with copy accounting & potential explanation |
| L4/T4 | Expected complexity & fingerprints | CRC fingerprint index, collision demo, exact verification |
| L5/T5 | Profiling-driven optimisation | Profile harness comparing scan vs access patterns |
| L6/T6 | Choosing a computational model | M1-style benchmark notes & crossover guidance |
| L7/T7 | Range queries & lazy updates | FenwickTree (point update / range sum), LazySegmentTree (range-add / range-sum) |
| L8/T8 | Persistent catalogue snapshots | Path-copying PersistentTree with versioned stock queries |
| L9/T9 | Suffix arrays & LCP | SuffixArray construction + substring search with document separators |
| L10/T10 | Suffix automata | SuffixAutomaton with clone handling & membership queries |
| L11/T11 | Category tree queries | Hierarchy path aggregates + cycle-safe category move |
| L12/T12 | Offline query processing | Mo's algorithm for range-distinct on view events |

## Tech Stack

| Layer     | Technology                  |
|-----------|-----------------------------|
| Backend   | Spring Boot 3, JPA, H2      |
| Frontend  | React 18 + TypeScript, Vite |
| Database  | H2 (in-memory)              |

## Quick Start

### Backend
=======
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
>>>>>>> 9735c853e0a8bf7fca317b79b2931e867b650b7b

```bash
cd backend
mvn spring-boot:run
<<<<<<< HEAD
# or: ./mvnw spring-boot:run
```

API runs at http://localhost:8080

### Frontend
=======
```

The backend runs at:

http://localhost:8080

### 4. Start the Frontend

Open another terminal:
>>>>>>> 9735c853e0a8bf7fca317b79b2931e867b650b7b

```bash
cd frontend
npm install
npm run dev
```

<<<<<<< HEAD
App runs at http://localhost:5173

## Key API Endpoints

### Baseline (Session 1)
- `GET /api/products/search/baseline?category=Laptops&maxPrice=60000`
- `GET /api/products/metrics/baseline`

### Analytics (Sessions 2–12)
- `GET  /api/analytics/status`
- `GET  /api/analytics/access-patterns`
- `GET  /api/analytics/event-buffer`
- `POST /api/analytics/event-buffer/append?count=20`
- `GET  /api/analytics/fingerprint/collision-demo`
- `GET  /api/analytics/profile`
- `GET  /api/analytics/sales/range?left=3&right=9`
- `GET  /api/analytics/inventory/range-sum?left=0&right=9`
- `POST /api/analytics/inventory/range-add?left=0&right=5&delta=10`
- `POST /api/analytics/versions/update?productKey=1&stock=99`
- `GET  /api/analytics/versions/query?version=1&productKey=1`
- `GET  /api/analytics/substring?pattern=laptop`
- `GET  /api/analytics/category/path?category=Laptops`
- `POST /api/analytics/offline/distinct`  body: `[[0,50],[10,80]]`

## Project Structure

```
SmartWeb/
├── backend/
│   └── src/main/java/com/smartweb/
│       ├── algo/           # HardwareAwareScan, FingerprintIndex
│       ├── structure/      # Fenwick, LazySegment, DoublingBuffer,
│       │                   # SuffixArray, SuffixAutomaton, PersistentTree, MosAlgorithm
│       ├── service/        # ProductService, AnalyticsService
│       ├── controller/     # ProductController, AnalyticsController
│       ├── model/          # Product, SaleEvent
│       └── config/         # DataLoader
└── frontend/
    └── src/
        ├── components/     # Header, Filters, ProductGrid, MetricsPanel, AnalyticsPanel
        └── services/api.ts
```

## Acceptance Evidence

Each session artifact can be exercised via the Analytics panel in the UI or the REST endpoints above. Deliverables include:

- Profiling logs and bottleneck explanations (L2/L5)
- Amortised derivations + empirical copy counts (L3)
- Collision experiments proving fingerprint ≠ equality (L4)
- Randomised oracle tests for Fenwick / segment trees (L7)
- Version-consistency tests (L8)
- Suffix/LCP and automaton membership tests (L9/L10)
- Path aggregates and cycle rejection (L11)
- Mo movement counts vs naïve distinct (L12)

## Evaluation & Reproducibility

All scans and structure operations expose deterministic seeds / fixed fixtures where applicable so repeated runs produce identical logical results (timing may vary). Metrics panels record comparisons, block transfers, durations, and structural statistics.
=======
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
>>>>>>> 9735c853e0a8bf7fca317b79b2931e867b650b7b
