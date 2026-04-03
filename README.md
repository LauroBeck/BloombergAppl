# 🍏 Bloomberg Terminal Pro: Spatial AAPL Edition

[![Java](https://img.shields.io/badge/Java-17%2B-orange)](https://www.oracle.com/java/)
[![Liberty](https://img.shields.io/badge/Open%20Liberty-24.0.0.3-blueviolet)](https://openliberty.io/)
[![VisionOS](https://img.shields.io/badge/UI-Vision_Pro_Aesthetic-black)](https://www.apple.com/apple-vision-pro/)

A high-density financial dashboard built on **Jakarta EE** and **Open Liberty**, featuring a "Spatial Computing" inspired interface for real-time Apple Inc. (AAPL) market analysis.

## 🚀 Key Features

* **Apple Rising Quote**: Dynamic PrimeFaces visualization mapping historical API data (Mar 31 - Apr 01) to live session highs of **255.92**.
* **HATEOAS Driven**: Full RESTful maturity with a hypermedia-driven backend. Navigate through `self`, `history`, `dividends`, and `competitors` directly from the terminal sidebar.
* **Pro UI/UX**: High-contrast, monospaced "Bloomberg Amber & Green" color palette designed for maximum readability on high-resolution displays.
* **Spatial Architecture**: Built with Open Liberty for cloud-native performance and sub-millisecond response times.

## 🛠 Tech Stack

* **Runtime**: Open Liberty 24.0.0.3
* **Backend**: Jakarta RESTful Web Services (JAX-RS)
* **Frontend**: JSF 4.0 + PrimeFaces 12.0 (Jakarta Edition)
* **Architecture**: HATEOAS (Hypermedia as the Engine of Application State)

## 📸 Dashboard Preview

> **AAPL:US Equity**
> *Intraday Performance: ▲ 255.92 (+0.11%)*
> 
> * **[HISTORY]**: Serves 178.50 -> 180.00 trend lines.
> * **[DIVIDENDS]**: Yield 0.45% | Last: 0.25 USD.
> * **[COMPETITORS]**: Live peer comparison links (MSFT, GOOGL).

## ⚡ Quick Start

1.  **Clone the repo**:
    ```bash
    git clone https://github.com/LauroBeck/BloombergAppl.git
    ```
2.  **Run in Dev Mode**:
    ```bash
    mvn liberty:dev
    ```
3.  **Access the Terminal**:
    Open `http://localhost:9080/index.xhtml`

---
*Built for the next generation of spatial finance.*
