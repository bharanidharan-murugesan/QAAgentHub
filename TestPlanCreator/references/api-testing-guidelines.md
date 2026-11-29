# API Testing Guidelines

## 1. Purpose

Define a consistent approach for analyzing, designing, executing, and reporting API tests as part of the QA Test Plan.

These guidelines apply to REST APIs and may be adapted for other API protocols where appropriate.

## 2. API Requirement Analysis

Review the available API documentation, including:

- Swagger / OpenAPI specification
- API contracts
- Endpoint documentation
- Request and response examples
- Authentication and authorization requirements
- Integration architecture
- Error-handling specifications
- Rate limits and timeout requirements

Capture the following information for each endpoint:

| Field | Description |
|---|---|
| API ID | Unique API reference |
| API Name | Endpoint or operation name |
| Endpoint | API URL or path |
| HTTP Method | GET, POST, PUT, PATCH, DELETE |
| Authentication | Required authentication mechanism |
| Headers | Required request headers |
| Path Parameters | Parameters in the endpoint path |
| Query Parameters | Parameters in the query string |
| Request Body | Request schema |
| Response Body | Expected response schema |
| Success Codes | Documented success status codes |
| Error Codes | Documented error status codes |
| Dependencies | Upstream and downstream systems |

## 3. API Test Coverage Areas

### 3.1 HTTP Method Validation

Validate the supported HTTP methods:

- [ ] GET
- [ ] POST
- [ ] PUT
- [ ] PATCH
- [ ] DELETE
- [ ] Unsupported methods are handled as specified.

### 3.2 Request Validation

Validate:

- [ ] Mandatory fields
- [ ] Optional fields
- [ ] Missing fields
- [ ] Null values
- [ ] Empty strings
- [ ] Invalid data types
- [ ] Invalid formats
- [ ] Boundary values
- [ ] Unexpected fields
- [ ] Invalid enumerations
- [ ] Malformed JSON
- [ ] Invalid parameter values

> Do not assume that unknown fields must always be rejected. Follow the API contract.

### 3.3 Response Validation

Validate:

- [ ] HTTP status code
- [ ] Response body structure
- [ ] Mandatory response fields
- [ ] Field data types
- [ ] Field values
- [ ] Nullability
- [ ] Error response structure
- [ ] Response headers
- [ ] Content type
- [ ] Response schema compliance

### 3.4 Authentication and Authorization

Where applicable, validate:

- [ ] Missing credentials
- [ ] Invalid credentials
- [ ] Expired credentials
- [ ] Valid credentials
- [ ] Role-based access
- [ ] Access to unauthorized resources
- [ ] Token and session handling

> Use approved test accounts and non-production credentials.

### 3.5 Business Logic

Validate:

- [ ] Business rules
- [ ] Conditional processing
- [ ] Calculations
- [ ] Data transformation
- [ ] Duplicate request handling
- [ ] State transitions
- [ ] Business validation errors
- [ ] Idempotency where required

### 3.6 Data Integrity

Validate:

- [ ] Data persistence
- [ ] Data retrieval
- [ ] Data updates
- [ ] Data deletion
- [ ] Duplicate records
- [ ] Referential integrity
- [ ] Consistency between API and database
- [ ] Consistency across integrated systems

> Database checks must be limited to authorized access and documented expectations.

### 3.7 Error Handling

Validate documented behavior for:

- [ ] 400 Bad Request
- [ ] 401 Unauthorized
- [ ] 403 Forbidden
- [ ] 404 Not Found
- [ ] 405 Method Not Allowed
- [ ] 409 Conflict
- [ ] 415 Unsupported Media Type
- [ ] 422 Unprocessable Entity
- [ ] 429 Too Many Requests
- [ ] 500 Internal Server Error
- [ ] 502 Bad Gateway
- [ ] 503 Service Unavailable
- [ ] 504 Gateway Timeout

> These are common HTTP status codes, not a requirement that every API must return all of them.

### 3.8 Integration Testing

Validate:

- [ ] Request and response mapping
- [ ] Downstream service behavior
- [ ] Upstream dependencies
- [ ] Data transformation
- [ ] Error propagation
- [ ] Timeout handling
- [ ] Retry behavior
- [ ] Partial failure handling
- [ ] Duplicate event handling where applicable

## 4. API Test Scenario Template

| Test Case ID | API ID | Scenario | Test Data | Expected Status Code | Expected Result | Priority |
|---|---|---|---|---|---|---|
| API-TC-001 | API-001 | Valid request | Valid payload | As documented | Successful response | High |
| API-TC-002 | API-001 | Mandatory field missing | Payload without mandatory field | As documented | Validation error | High |
| API-TC-003 | API-001 | Invalid data type | Incorrect field type | As documented | Validation error | Medium |
| API-TC-004 | API-001 | Unauthorized request | No valid credentials | As documented | Access denied | High |

> These are generic scenario examples. Derive actual expected values and status codes from the API specification.

## 5. API Test Execution with Postman

Recommended execution approach:

- [ ] Import the Swagger/OpenAPI specification or configure requests manually.
- [ ] Create a Postman Collection.
- [ ] Configure environment variables.
- [ ] Configure authentication.
- [ ] Create positive and negative test scenarios.
- [ ] Add request pre-scripts only when needed.
- [ ] Add response assertions.
- [ ] Execute the collection.
- [ ] Review failures and response details.
- [ ] Export or retain execution results as project evidence.

### 5.1 Suggested Postman Assertions

Examples:

```javascript
pm.test("Response status is successful", function () {
    pm.expect(pm.response.code).to.be.oneOf([200, 201]);
});
```

```javascript
pm.test("Response content type is JSON", function () {
    pm.expect(pm.response.headers.get("Content-Type"))
        .to.include("application/json");
});
```

```javascript
pm.test("Response time is within the agreed threshold", function () {
    pm.expect(pm.response.responseTime).to.be.below(2000);
});
```

> The response status and response-time threshold must be adjusted to the API contract and approved non-functional requirements.

### 5.2 Collection Runner and Newman

Where supported by the project:

- [ ] Execute collections using Postman Collection Runner.
- [ ] Use Newman for command-line execution.
- [ ] Integrate Newman into CI/CD only when pipeline access and project approval are available.
- [ ] Retain execution reports.
- [ ] Avoid hardcoding credentials in collection files.

## 6. API Automation Considerations

Document the actual automation implementation:

| Area | Consideration |
|---|---|
| Framework | Postman, Newman, Rest Assured, or approved framework |
| Authentication | Secure credential management |
| Test Data | Reusable and controlled data |
| Assertions | Status, schema, business logic, and data |
| Execution | Local or CI/CD |
| Reporting | Execution summary and failure details |
| Maintenance | API contract and test updates |

> Do not claim an API automation framework is implemented simply because it is mentioned in the Test Plan.

## 7. API Security Considerations

Where authorized and in scope, consider:

- [ ] Authentication validation
- [ ] Authorization validation
- [ ] Sensitive data exposure
- [ ] Input validation
- [ ] Injection risks
- [ ] Excessive data exposure
- [ ] Rate limiting
- [ ] Transport security
- [ ] Error message information leakage

> Security penetration testing should only be performed under appropriate authorization and scope.

## 8. API Performance Considerations

Where performance testing is required, define:

- [ ] Expected response time
- [ ] Throughput
- [ ] Concurrent users or requests
- [ ] Payload size
- [ ] Rate limits
- [ ] Error-rate expectations
- [ ] Test duration
- [ ] Monitoring requirements

> Do not treat an individual Postman response-time assertion as a substitute for a formal load or performance test.

## 9. API Defect Reporting

Include:

- [ ] API endpoint and HTTP method
- [ ] Environment
- [ ] Request headers with secrets redacted
- [ ] Request payload with sensitive data masked
- [ ] Actual response
- [ ] Expected response
- [ ] HTTP status code
- [ ] Reproduction steps
- [ ] Correlation or trace ID, if available
- [ ] Evidence

> Never include API tokens, passwords, or other secrets in defect reports.

## 10. Mandatory Rules

- Base assertions on the API contract.
- Do not invent undocumented response codes.
- Validate positive and negative behavior.
- Include boundary and invalid input scenarios where applicable.
- Verify authorization independently from authentication.
- Mask sensitive data.
- Record environment and API version.
- Keep test results traceable to requirements.
