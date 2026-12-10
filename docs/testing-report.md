# Secure IT Asset API
## Testing Report

**Project:** Secure IT Asset API  
**Version:** 0.0.1-SNAPSHOT  
**Testing Environment:** Local Development  
**API Base URL:** http://localhost:8080  
**Database:** Oracle Database  
**Testing Tool:** Postman

---

## 1. Testing Overview

This report documents the manual API testing performed on Secure IT Asset API.

The testing focuses on:

- Authentication
- Role-based authorization
- Asset creation
- Asset update
- Input validation
- Database persistence
- Asset deletion
- HTTP response handling

All recorded scenarios below were executed manually using Postman, with database persistence verified through Oracle SQL Developer.

## 2. Test Environment

| Component | Configuration |
|---|---|
| Java | 17 |
| Spring Boot | 4.2.0 |
| Application Port | 8080 |
| Database | Oracle Database |
| Database Schema | ITOPS |
| Main Table | IT_ASSET |
| API Testing | Postman |
| Database Verification | Oracle SQL Developer |

## 3. Test Scenarios and Results

### TC-01: Admin Authentication

**Objective:** Verify that an administrator can authenticate successfully.

**Request:**
- Method: POST
- Endpoint: `/api/auth/login`

**Test Account:** ADMIN

**Expected Result:** HTTP 200 OK and JWT response.

**Actual Result:** HTTP 200 OK.

**Status:** PASS

### TC-02: Create IT Asset

**Objective:** Verify that an administrator can create a new IT asset.

**Request:**
- Method: POST
- Endpoint: `/api/assets`
- Authorization: ADMIN

**Test Data:**
- Asset Code: AST-REG-001
- Asset Name: Regression Network Switch
- Category: NETWORK
- Brand: Cisco
- Serial Number: SN-REG-001
- Location: Network Room
- Status: UP

**Expected Result:** HTTP 201 Created and the asset is returned in the response.

**Actual Result:** HTTP 201 Created.

**Database ID:** 105

**Additional Verification:** The response retained category NETWORK, confirming that the service accepts the category provided in the request.

**Status:** PASS

### TC-03: Update IT Asset

**Objective:** Verify that an administrator can update an existing asset.

**Request:**
- Method: PUT
- Endpoint: `/api/assets/105`
- Authorization: ADMIN

**Updated Data:**
- Asset Name: Regression Security Server
- Category: SERVER
- Status: DOWN

**Expected Result:** HTTP 200 OK and updated asset information.

**Actual Result:** HTTP 200 OK.

**Additional Verification:**
- Asset name was updated.
- Category changed from NETWORK to SERVER.
- Status changed from UP to DOWN.
- UPDATED_AT timestamp changed.

**Status:** PASS

### TC-04: Input Validation

**Objective:** Verify that invalid asset status values are rejected.

**Request:**
- Method: POST
- Endpoint: `/api/assets`
- Authorization: ADMIN

**Test Data:**
- Asset Code: AST-REG-002
- Asset Name: Invalid Status Test
- Category: SERVER
- Status: INVALID

**Expected Result:** HTTP 400 Bad Request.

**Actual Result:** HTTP 400 Bad Request.

**Validation Rule:** Status must be UP or DOWN.

**Status:** PASS

### TC-05: Database Persistence Verification

**Objective:** Verify that data created and updated through the API is persisted in Oracle Database.

**Verification Query:**

```sql
SELECT
    ID,
    ASSET_CODE,
    ASSET_NAME,
    CATEGORY,
    STATUS
FROM IT_ASSET
WHERE ASSET_CODE = 'AST-REG-001';
```

**Expected Result:** The asset record exists with the latest updated values.

**Actual Result:**
- ID: 105
- Asset Code: AST-REG-001
- Asset Name: Regression Security Server
- Category: SERVER
- Status: DOWN

**Database Tool:** Oracle SQL Developer.

**Status:** PASS

### TC-06: Delete IT Asset

**Objective:** Verify that an administrator can delete an existing test asset.

**Request:**
- Method: DELETE
- Endpoint: `/api/assets/105`
- Authorization: ADMIN

**Expected Result:** HTTP 204 No Content.

**Actual Result:** HTTP 204 No Content.

**Status:** PASS

### TC-07: Authentication Enforcement

**Objective:** Verify that unauthenticated requests are rejected.

**Request:**
- Method: GET
- Endpoint: `/api/assets`
- Authorization: No Auth

**Expected Result:** HTTP 401 Unauthorized.

**Actual Result:** HTTP 401 Unauthorized.

**Status:** PASS

### TC-08: Role-Based Authorization

**Objective:** Verify that a VIEWER cannot create IT assets.

**Request:**
- Method: POST
- Endpoint: `/api/assets`
- Authorization: Bearer Token belonging to VIEWER

**Expected Result:** HTTP 403 Forbidden.

**Actual Result:** HTTP 403 Forbidden.

**Status:** PASS

## 4. Test Summary

| Test ID | Scenario | Expected HTTP | Actual HTTP | Result |
|---|---|---:|---:|---|
| TC-01 | Admin Authentication | 200 | 200 | PASS |
| TC-02 | Create IT Asset | 201 | 201 | PASS |
| TC-03 | Update IT Asset | 200 | 200 | PASS |
| TC-04 | Input Validation | 400 | 400 | PASS |
| TC-05 | Database Persistence | Record found | Record found | PASS |
| TC-06 | Delete IT Asset | 204 | 204 | PASS |
| TC-07 | Authentication Enforcement | 401 | 401 | PASS |
| TC-08 | Role-Based Authorization | 403 | 403 | PASS |

**Total Test Scenarios:** 8  
**Passed:** 8  
**Failed:** 0

**Overall Result:** All recorded manual test scenarios passed.

## 5. Testing Limitations

The following testing activities have not yet been established as completed:

- Automated integration testing of REST endpoints.
- Automated security testing.
- Load and performance testing.
- External Identity Provider integration testing.
- JWT issuer and audience validation testing.

The current automated Spring Boot test class only verifies application context loading.

## 6. Conclusion

The manual testing results demonstrate that the main asset management operations, database persistence, input validation, authentication, and role-based authorization behave as expected in the local development environment.

Further automated, security, performance, and external Identity Provider testing is recommended before production deployment.