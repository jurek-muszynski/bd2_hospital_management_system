# Hospital Management System

**Faculty of Electronics and Information Technology** **Warsaw University of Technology** *Course: Databases 2 (BD2) - Summer Semester 2025*

## 🏥 Project Overview

This project implements a comprehensive **Hospital Management System** designed to handle hospital operations, including patient management, doctor scheduling, appointments, and reporting. The system consists of a relational database, a Spring Boot backend, and a React frontend, deployed on Google Cloud Platform (GCP) using Kubernetes.

### 👥 Team Members 
* Antas Jakub
* Lewko Mateusz
* Muszyński Jerzy
* Wewiór Mikołaj

---

## 🛠️ Tech Stack 

### Application Layer
* **Backend:** Java 17, Spring Boot, JPA (Hibernate), PostgreSQL, REST API
* **Frontend:** React, Vite, React Router, Nginx
* **Testing:** Testing Library, Vitest

### Infrastructure & DevOps
* **Cloud Provider:** Google Cloud Platform (GCP)
* **Orchestration:** Kubernetes (GKE - Google Kubernetes Engine)
* **IaC:** Terraform (Infrastructure as Code)
* **CI/CD:** GitLab CI/CD, Google Artifact Registry, Workload Identity Federation
* **Containerization:** Docker, Helm

---

## 🏗️ Architecture

The project is divided into two main repositories
1.  **System:** `bd2_25l_hospital_management_system` (Application logic)
2.  **Infrastructure:** `bd2_25l_hospital_management_infra` (Terraform & K8s resources)

### Infrastructure  
The infrastructure is provisioned using **Terraform** and follows a modular structure (`infrastructure/` and `modules/`). Key components include:
* **VPC Network:** A fully managed virtual network in GCP
* **GKE Cluster:** A scalable Kubernetes cluster for hosting the application
* **K8s Resources:** Configuration for Nginx Ingress Controller and GitLab Runners

<img src="docs/figures/bd2_hospital_management_infrastructure.png" alt="Infrastructure Architecture" width="800"/>

### Application Workflow  
* **Backend:** Exposes a REST API. Uses **DTOs** (Data Transfer Objects) to optimize data transfer and decouples domain entities from API responses
* **Frontend:** A Single Page Application (SPA) served via Nginx.
* **CI/CD Pipeline:** Automates linting, testing, building Docker images, pushing to Artifact Registry, and deploying via Helm

<img src="docs/figures/bd2_hospital_management_system_development_workflow.png" alt="Development Workflow" width="800"/>
---

## 🚀 Features

### Transactional Modules  
* **Doctors:** List active doctors, add new staff profiles.
* **Patients:** Manage patient records and details.
* **Appointments:** Schedule visits with validation logic.

### Analytical & Reporting Modules  
Includes materialized views for high-performance reporting over specific timeframes (Last month, 3 months, 6 months, Year, All time):
* **Patient Reports:** Billing summaries, Service usage statistics.
* **Doctor Reports:** Revenue generation, Activity logs.

### 🧠 Database Internal Logic (Triggers & Functions) 
The system leverages PL/pgSQL functions and triggers to ensure data integrity and automate processes:
1.  **Auto-History:** Adding a new patient automatically initializes a `medical_history` record.
2.  **Availability Check:** Before booking an appointment or procedure, the system verifies the doctor's shift and remaining time.
3.  **Automatic Billing:** When an appointment or procedure is scheduled, a corresponding entry is added to the `billing` table with the calculated cost.

---

## 💾 Database Optimization 

* **Normalization:** The core schema follows the 3rd Normal Form (3NF) to ensure consistency.
* **Materialized Views:** Used in the reporting module to aggregate data from large tables (`appointments`, `billing`, etc.) for faster read performance.
* **Denormalization:** Applied selectively in reporting views to optimize read times for large datasets.
* **Caching:** Static data (e.g., procedure types) is cached to reduce DB load

---
