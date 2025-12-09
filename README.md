# Latest News Microservice

This is a Spring Boot microservice that exposes endpoints for fetching latest news from an external news API and also communicates with a Customer microservice.

##  Microservice Integration
This service is part of a 2-service architecture:
- LatestNews Service (8080)
- Ecommerce Customer Service (9999)

The LatestNews service communicates with Ecommerce_App to create customers via internal REST calls.

##  Features
- Fetch top headlines
- Filter news by country
- REST calls using Spring RestTemplate
- Microservice communication (News Service ➜ Customer Service)
- DTO based request/response

---

##  APIs

###  GET /api/v1/news?country=us`
Fetch latest news based on country.
(Default: India)

###  POST `/api/v1/customer`
Forward customer data to Ecommerce Customer Service.

Example body:
```json
{
  "name":"John",
  "age":30,
  "email":"john@gmail.com",
  "mobile":"99999999",
  "gender":"MALE"
}
