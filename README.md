# Spring Boot + Thymeleaf PDF Generator

![Java](https://img.shields.io/badge/Java-11-orange?logo=java) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.x-brightgreen?logo=springboot) ![Thymeleaf](https://img.shields.io/badge/Template-Thymeleaf-green?logo=thymeleaf) ![iText](https://img.shields.io/badge/PDF-iText7-red) ![Maven](https://img.shields.io/badge/Build-Maven-blue?logo=apachemaven)

A Spring Boot application that demonstrates **dynamic PDF generation** using Thymeleaf HTML templates rendered to PDF via the iText7 library. Generates student-specific PDF documents on demand.

---

## Features

- **Dynamic PDF Generation** — Thymeleaf templates converted to downloadable PDFs
- **REST API** — Endpoint to trigger PDF creation per student
- **iText7 Integration** — Full PDF rendering engine with font, layout, and barcodes support
- **Clean Service Layer** — Separation of concerns between controller and PDF logic

---

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 11 | Core language |
| Spring Boot 2.x | Application framework |
| Thymeleaf | HTML template engine for PDF layout |
| iText7 (kernel, layout, forms, pdfa, barcodes) | PDF generation & rendering |
| Lombok | Boilerplate reduction |
| Maven | Build & dependency management |

---

## Project Structure

```
src/main/java/
├── SpringThrymeleafPdfApplication.java   # Entry point
├── controller/
│   └── GetPdfController.java             # REST endpoint — triggers PDF generation
├── service/
│   └── GetPdfFileService.java            # Core PDF generation logic
└── entity/
    └── Student.java                      # Student model (name, ID, course, etc.)
```

---

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/pdf/{studentId}` | Generate and download a student PDF |

---

## How to Run

### Prerequisites
- Java 11+
- Maven 3.6+

### Steps
```bash
git clone <repo-url>
cd spring-thrymeleaf-pdf
mvn spring-boot:run
```

The app starts on **http://localhost:8080**.

---

## How It Works

1. Client sends a GET request with student data
2. `GetPdfController` calls `GetPdfFileService`
3. Service populates a Thymeleaf HTML template with student data
4. iText7 renders the HTML to a PDF byte stream
5. PDF is returned as a downloadable response
