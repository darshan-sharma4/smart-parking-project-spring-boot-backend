# Smart Parking System - Project Context

## Project Overview

This is a Final Year Project called Smart Parking System.

Backend is already fully implemented using:

* Spring Boot
* Spring Security
* JWT Authentication
* Role Based Authorization
* MySQL
* REST APIs

Frontend must be professional, modern, responsive, and production quality.

---

# User Roles

## ADMIN

Admin can:

* Create parking slots
* Create bookings
* Validate exits
* Manage parking system
* View analytics dashboard
* Monitor occupied/free slots

## USER

User can:

* Register/Login
* Save vehicles
* View bookings
* Generate parking tickets
* View parking history

---

# Authentication Flow

Backend uses JWT authentication.

Login API:
POST /auth/login

Request:
{
"email": "[admin@gmail.com](mailto:admin@gmail.com)",
"password": "123456"
}

Response:
{
"token": "JWT_TOKEN",
"message": "Login successful"
}

Frontend Requirements:

* Save token in localStorage
* Attach JWT token using Axios interceptor
* Protected routes
* Role based navigation

---

# Backend APIs

## AUTH APIs

POST /auth/register
POST /auth/login

---

## VEHICLE APIs

POST /vehicle/saveVehicle

Authorization:
USER or ADMIN

---

## PARKING SLOT APIs

POST /parkingslot/register

Authorization:
ADMIN only

---

## BOOKING APIs

POST /booking/book
PUT /booking/exit

Authorization:
ADMIN only

---

## TICKET APIs

GET /api/tickets
POST /api/tickets/entry
POST /api/tickets/exit/{ticketId}

---

# Frontend Tech Stack

Frontend must use:

* React + Vite
* Tailwind CSS
* shadcn/ui
* React Router
* Axios
* Context API

---

# UI Requirements

Frontend should look like a modern smart city dashboard.

Requirements:

* Responsive
* Dark mode
* Dashboard cards
* Charts
* Sidebar navigation
* Loading states
* Toast notifications
* Modern animations
* Glassmorphism cards
* QR code generation
* QR scanner

---

# Pages Required

## Public Pages

* Landing Page
* Login Page
* Register Page

## Admin Pages

* Dashboard
* Parking Slot Management
* Booking Management
* Ticket Scanner
* Analytics

## User Pages

* My Vehicles
* My Tickets
* Parking History

---

# Design Requirements

Design should feel like:

* Enterprise dashboard
* Smart city management system
* Premium SaaS application

Avoid:

* Basic Bootstrap UI
* Plain tables everywhere
* Old fashioned forms

Use:

* Cards
* Charts
* Status indicators
* Responsive layouts
* Interactive UI

---

# Important Coding Rules

* Use reusable components
* Use clean folder structure
* Use Axios instance
* Use environment variables
* Use protected routes
* Use role-based rendering
* Keep components modular
* Use loading and error states
* Use proper form validation

---

# Folder Structure

src/
├── api/
├── components/
├── pages/
├── layouts/
├── routes/
├── context/
├── hooks/
├── utils/
└── services/

---

# Expected Quality

This is a final year engineering project.

The frontend should look production-ready and portfolio-worthy.
