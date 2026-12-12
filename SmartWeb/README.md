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

```bash
cd backend
mvn spring-boot:run
# or: ./mvnw spring-boot:run
```

API runs at http://localhost:8080

### Frontend

```bash
cd frontend
npm install
npm run dev
```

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
