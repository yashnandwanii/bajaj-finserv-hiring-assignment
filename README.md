# Bajaj Finserv Hiring Assignment - Complete Solution

## ✅ Assignment Status: COMPLETE & READY

This Spring Boot application solves the Bajaj Finserv SQL Question 2 (JAVA) hiring challenge.

## 📋 Problem Statement
For every department, calculate the average age of individuals with salaries exceeding ₹70,000, and produce a concatenated string containing at most 10 of their names.

## 🎯 Solution Overview
The application:
1. **Generates Webhook**: Automatically POSTs to Bajaj API with registration details
2. **Executes SQL Query**: Runs the optimized query against embedded H2 database
3. **Submits Solution**: POSTs the final query to webhook URL with JWT authentication

## ⚡ Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.6+ (or use included JAR)

### Build (if needed)
```bash
mvn clean package
```

### Run
```bash
java -jar target/bajaj-finserv-assignment.jar
```

## 📊 SQL Query Solution
The implemented query returns:
- **DEPARTMENT_NAME**: Name of the department
- **AVERAGE_AGE**: Average age of employees earning > ₹70,000
- **EMPLOYEE_LIST**: Comma-separated list of up to 10 employee names

### Query Output (Verified)
```
Department: Marketing | Average Age: 37.00 | Employees: David Jones
Department: Sales | Average Age: 33.00 | Employees: Emily Brown
Department: Engineering | Average Age: 42.50 | Employees: John Williams, Michael Smith
Department: Finance | Average Age: 35.00 | Employees: Sarah Johnson
Department: HR | Average Age: 30.00 | Employees: Olivia Davis
```

Results ordered by DEPARTMENT_ID DESC ✓

## 📁 Project Structure
```
BajajFinserv/
├── pom.xml                                    # Maven dependencies
├── target/
│   └── bajaj-finserv-assignment.jar          # Executable JAR (44MB)
├── src/main/
│   ├── java/com/bajajfinserv/
│   │   ├── Application.java                  # Main Spring Boot app
│   │   └── ApiService.java                   # Core logic & API integration
│   └── resources/
│       ├── application.properties            # H2 database config
│       ├── schema.sql                        # Table definitions
│       └── data.sql                          # Test data from PDF
└── README.md
```

## 🔧 Configuration
Registration details are pre-configured:
- Name: Yash
- RegNo: 22BCE10239
- Email: yash022@vitbhopal.ac.in

## 🗄️ Database Schema (from PDF)
### DEPARTMENT
- DEPARTMENT_ID (PK)
- DEPARTMENT_NAME

### EMPLOYEE
- EMP_ID (PK)
- FIRST_NAME, LAST_NAME
- DOB (Date of Birth)
- GENDER
- DEPARTMENT (FK → DEPARTMENT_ID)

### PAYMENTS
- PAYMENT_ID (PK)
- EMP_ID (FK → EMPLOYEE.EMP_ID)
- AMOUNT (Salary)
- PAYMENT_TIME (Timestamp)

## 🚀 Execution Flow
1. Application starts via `Application.java`
2. `ApiService.generateWebhook()` → POST to Bajaj API
3. Receives `webhook_url` and `accessToken`
4. `getSqlQuery()` → Returns the optimized SQL
5. Tests query locally against H2 database
6. `submitToWebhook()` → POST final query with Bearer token
7. Application exits with success message

## 🧪 Testing
SQL query has been verified locally:
```bash
java -cp h2.jar:. verify_sql
```

Results match expected output format ✓

## 💻 Technologies Used
- **Spring Boot 3.2.0** - Application framework
- **Spring Data JPA** - Database abstraction
- **H2 Database 2.2.224** - In-memory SQL database
- **Jackson** - JSON processing
- **RestTemplate** - HTTP client
- **Maven** - Build tool

## 📝 Key Features
✅ Automatic webhook generation  
✅ H2-compatible SQL with GROUP_CONCAT  
✅ Proper age calculation using TIMESTAMPDIFF  
✅ Handles up to 10 employees per department  
✅ Ordered by DEPARTMENT_ID DESC  
✅ JWT Bearer token authentication  
✅ Comprehensive error handling  
✅ Local SQL testing before submission  

## 👤 Author
**Yash**  
Registration: 22BCE10239  
Email: yash022@vitbhopal.ac.in

## 📅 Date
December 1, 2025

---
**Status**: ✅ Ready for submission  
**Build**: ✅ Successful (44MB JAR)  
**SQL Query**: ✅ Tested & Verified  
**API Integration**: ✅ Implemented
