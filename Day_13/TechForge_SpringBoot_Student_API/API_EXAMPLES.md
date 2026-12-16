# API Quick Reference

Base URL: `http://localhost:8080/api/students`

## GET all
`GET /api/students`

## GET by ID
`GET /api/students/3`

## Search
`GET /api/students?keyword=java`

## POST create
`POST /api/students`
Header: `Content-Type: application/json`
```json
{
  "fullName": "Neha Patil",
  "email": "neha.patil@example.com",
  "age": 22,
  "course": "Spring Boot"
}
```

## PUT update
`PUT /api/students/3`
```json
{
  "fullName": "Rohan Deshmukh",
  "email": "rohan.updated@example.com",
  "age": 21,
  "course": "Spring Boot"
}
```

## DELETE
`DELETE /api/students/3`

Expected success: GET 200, POST 201, PUT 200, DELETE 204.
