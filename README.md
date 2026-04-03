# 🛸 Bloomberg Terminal: Apple ProView Edition

[![Apple Inc](https://img.shields.io/badge/Entity-Apple_Inc-white?logo=apple&logoColor=black)](https://www.apple.com)
[![History](https://img.shields.io/badge/Legacy-Apple_Computer_Co-blue?logo=retroarch&logoColor=white)](https://en.wikipedia.org/wiki/History_of_Apple_Inc.)
[![VisionPro](https://img.shields.io/badge/UI-Spatial_Computing-007AFF)](https://www.apple.com/apple-vision-pro/)

> "The computer is the most remarkable tool that we have ever come up with. It's the equivalent of a bicycle for our minds." — Steve Jobs

## 🍏 Not Just a Computer Company
This terminal traces the trajectory from the **1976 Apple Computer Company** to the world's leader in consumer electronics and spatial computing.

### 🏗 Rebuilt Dashboard Features
* **Legacy Ticker**: Track the original **Apple II** era baseline prices from our HATEOAS history endpoint.
* **Apple Rising Quote**: High-fidelity chart visualization in **Bloomberg Green**, showing the post-2007 pivot into the mobile and services giant we know today.
* **ProView Interface**: A glass-morphism aesthetic designed to mimic the clarity of the **Apple Vision Pro** while maintaining the data density of a Bloomberg Pro subscription.

## ⛓ HATEOAS Navigation (Spatial Links)
Explore the entity through our hypermedia-driven API:
* 📜 `/api/stocks/AAPL/history` — The "Computer Co" legacy data (1976-2007).
* 💰 `/api/stocks/AAPL/dividends` — Modern yield and shareholder returns.
* 🤝 `/api/stocks/AAPL/competitors` — Comparative analysis vs. MSFT, GOOGL.

## 🚀 Deployment on Liberty
Built on **Open Liberty 24.0.0.3**, providing the sub-millisecond response times required for professional-grade financial analysis.

```bash
mvn liberty:dev
```

---
*Created for the next generation of financial pioneers.*
