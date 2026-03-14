# Ecommerce Order Service

A robust backend service for managing e-commerce orders, built with **Java 17**, **Spring Boot 4.x**, and **H2 Database**.



## 🚀 Key Features
* **Order Creation:** Supports multi-item order placement.
* **Order Tracking:** Retrieve details or list orders by status.
* **Automatic Processing:** A background scheduler automatically transitions `PENDING` orders to `PROCESSING` every 5 minutes.
* **Safe Cancellation:** Business logic prevents cancellation of orders that are already being processed.
* **Global Error Handling:** Clean, standardized JSON responses for all exceptions.

## 🛠 Tech Stack
* **Language:** Java 17
* **Framework:** Spring Boot 4.x
* **Database:** H2 (In-memory for easy testing)
* **Build Tool:** Maven
* **Logging:** SLF4J

## 🏗 System Design Logic



| Status | Triggered By |
| :--- | :--- |
| **PENDING** | Initial Order Placement |
| **PROCESSING** | Background Scheduler (5 min interval) |
| **SHIPPED** | Manual Update |
| **DELIVERED** | Manual Update |
| **CANCELLED** | User Request (Valid only if PENDING) |

## ⚙️ How to Run

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/niranjana512/ecommerce-order-service.git](https://github.com/niranjana512/ecommerce-order-service.git)

2. **Build and Run:**

Ensure you have atleast JDK 17 installed.

Run the application from your IDE or via terminal: mvn spring-boot:run.

3. **Access API:**

The API will be available at http://localhost:8080/orders.

Access the H2 console at http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:testdb).



## 🧪 Testing the API

You can test the endpoints using Postman :

Create Order:

  ```bash
curl -X POST http://localhost:8080/orders \
     -H "Content-Type: application/json" \
     -d '{"customerName": "John Doe", "items": [{"productName": "Laptop", "quantity": 1, "price": 1200.00}]}'
```
Get All Orders:
  ```bash
GET http://localhost:8080/orders
```

Get Order by ID : 
  ```bash
GET http://localhost:8080/orders/1
```

Update Order Status : 
  ```bash
curl -X PATCH http://localhost:8080/orders/2/status?status=SHIPPED
```

Cancel Order :
  ```bash
curl -X PUT http://localhost:8080/orders/1/cancel
```
