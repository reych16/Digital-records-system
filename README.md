# Digital Records Management System

A full-stack enterprise-style system designed to manage sensitive digital records and case files for a real-world institutional environment.

This project was developed as a complete backend-driven solution, focusing on domain complexity, data integrity, role-based access, and real operational workflows rather than demo-level CRUD functionality.

---

## 🚀 Overview

The system manages **digital case records** including:
- User and role management
- Secure authentication and password recovery
- Creation and tracking of records (expedientes)
- Associated documents, events, and addendums
- Controlled access based on user roles
- Audit-style record visualization

It was built to reflect **real institutional constraints**, not academic simplifications.

---

## 🧠 Key Engineering Focus

- **High ownership**: system architecture, backend logic, data modeling, and controllers were fully implemented by me.
- **Real-world domain modeling**: entities, services, and workflows mirror actual operational processes.
- **Backend-first design**: business logic lives in the backend, not in the UI.
- **Separation of concerns**: DAO, service, controller, and presentation layers are clearly defined.
- **Security-aware development**: authentication flows, password hashing, and role validation are handled server-side.

---

## 🏗 Architecture

### Backend (Java – Eclipse)
- Java
- JPA / Hibernate
- DAO pattern
- Service layer abstraction
- Relational database integration
- Domain-driven entity modeling

### Web Layer (Java – NetBeans)
- Java EE
- JSF
- PrimeFaces
- MVC-style controllers
- Secure session handling

The backend and web layers are intentionally separated to keep business logic independent from presentation concerns.

---

## 🔐 Features

- Role-based access control
- User registration and authentication
- Password reset and recovery flows
- Full record lifecycle management
- File and document association
- Event and addendum tracking
- Controlled visualization of complete records

---

## 🧪 Why This Project Matters

This is **not** a tutorial project.

It demonstrates:
- The ability to design and implement a **complex backend system**
- Comfort working with **large codebases**
- Understanding of **enterprise application structure**
- Ownership over architecture and technical decisions
- Experience working with **real constraints and domain complexity**

---

## 📌 Notes

Build artifacts and compiled files are intentionally excluded from version control.  
This repository contains only source code and configuration relevant to development and review.

---

## 👩‍💻 Author

Developed and maintained by **Reychel Vargas**  
Software Engineering background with a focus on backend systems and real-world applications.

