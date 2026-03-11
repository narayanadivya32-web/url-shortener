# URL Shortener API

## Project Overview

This project is a backend URL Shortener service built using **Java Spring Boot**.
It converts long URLs into short links and redirects users to the original URL when the short link is accessed.

Example:

Long URL
https://google.com

Short URL
http://localhost:8080/b

When the short URL is opened in the browser, the application redirects to the original URL.

---

## Tech Stack

* Java
* Spring Boot
* Spring Data JPA
* MySQL
* Maven
* REST API

---

## Features

* Generate short URL from long URL
* Store URL mappings in MySQL database
* Redirect to original URL using short code
* Simple REST API implementation
* Base62 encoding for generating short URLs

---

## API Endpoints

### Create Short URL

GET /shorten?originalUrl={longUrl}

Example:
http://localhost:8080/shorten?originalUrl=https://google.com

Response:
http://localhost:8080/b

---

### Redirect to Original URL

GET /{shortCode}

Example:
http://localhost:8080/b

This will redirect to:
https://google.com

---

## Project Structure

src
├── controller
├── service
├── repository
├── entity
└── config

---

## How to Run the Project

1. Clone the repository
2. Open the project in IntelliJ IDEA
3. Configure MySQL database in application.properties
4. Run the Spring Boot application

The application will start at:
http://localhost:8080

---

## Future Improvements

* Add Redis caching
* Add URL analytics (click count)
* Add expiration for short URLs
* Deploy using Docker and Kubernetes
* Add frontend using React

---

## Author

Divya
Java Backend Developer
