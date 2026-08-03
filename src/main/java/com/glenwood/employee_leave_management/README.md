Employee Leave Management System
A Spring Boot REST API application developed to manage employee leave requests efficiently. 
This project demonstrates CRUD operations, business validations, exception handling, and RESTful API development using Spring Boot and MySQL.

Technologies Used
-Java 17
-Spring Boot
-Spring Data JPA (Hibernate)
-MySQL
-Maven
-Swagger OpenAPI
-Postman
-Lombok

Database:
Database Name
leave_management_db
Table
leave_requests
contains:
-Leave ID
-Employee ID
-Employee Name
-Leave Type
-Start Date
-End Date
-Reason
-Status (Pending, Approved, Rejected)

Features
-Apply for Leave
-View All Leave Requests
-View Leave Requests by Employee ID
-Approve Leave Request
-Reject Leave Request
-Cancel Pending Leave
-Global Exception Handling
-Input Validation

Validations

The application validates the following scenarios:
-Leave start date cannot be after end date.
-Employee cannot apply for overlapping leave.
-Cannot approve an already approved leave.
-Cannot reject an already rejected leave.
-Cancelled leave cannot be approved.
-Invalid Employee IDs are handled.
-Mandatory field validation.
-Global exception handling.

API Endpoints

1.Apply Leave

HTTP Method: POST
Endpoint: /leaves
Purpose: Apply for a new leave request.

2.View All Leave Requests

HTTP Method: GET
Endpoint: /leaves
Purpose: Retrieve all leave requests.

3.View Leave Requests by Employee ID

HTTP Method: GET
Endpoint: /leaves/employee/{employeeId}
Purpose: Retrieve all leave requests for a specific employee.

4.Approve Leave Request

HTTP Method: PUT
Endpoint: /leaves/{id}/approve
Purpose: Approve a pending leave request.

5.Reject Leave Request

HTTP Method: PUT
Endpoint: /leaves/{id}/reject
Purpose: Reject a pending leave request.

6.Cancel Leave Request

HTTP Method: PUT
Endpoint: /leaves/{id}/cancel
Purpose: Cancel a pending leave request.