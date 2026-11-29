# QA Test Plan

## Document Control

| Field | Details |
|---|---|
| Project Name | QA Testing |
| Application / Product | VWO Login Dashboard |
| Jira Issue | SCRUM-5 |
| Issue Type | Story |
| Jira Status | To Do |
| Priority | Medium |
| Parent Epic | SCRUM-6 - VWO Login Dashboard |
| Document Version | 1.0 |
| Prepared By | QA |
| Reviewed By | TBD |
| Approved By | TBD |
| Prepared Date | 2026-11-29 |
| Document Status | Draft - Not Approved |

## 1. Introduction

### 1.1 Purpose

This QA Test Plan defines the proposed testing approach for SCRUM-5, which describes the Product Requirements Document for the VWO Login Dashboard. It provides requirement-driven scope, testing strategy, quality gates, risks, dependencies, and traceability for review.

### 1.2 Project Overview

The Jira requirement defines a login experience for VWO users, including email/password authentication, session management, optional multi-factor authentication, enterprise SSO, password management, responsive UI, accessibility, branding, security, performance, availability, scalability, and platform integrations.

The business objective is to provide secure access to VWO's optimization platform while minimizing login friction and supporting enterprise security requirements.

### 1.3 Testing Objectives

- Validate the confirmed functional requirements described in SCRUM-5.
- Verify requirement-derived test objectives against approved acceptance criteria when available.
- Assess security, accessibility, performance, and compatibility requirements only to the extent supported by approved project details.
- Identify defects, requirement gaps, ambiguities, and unresolved dependencies before release.
- Maintain requirements traceability and communicate release risks and limitations.

## 2. References and Source Documents

| Reference ID | Document / Source | Version / Status | Description |
|---|---|---|---|
| REF-001 | Jira SCRUM-5 | Retrieved 2026-11-29 | Confirmed requirement source for this plan |
| REF-002 | Jira SCRUM-6 | Current issue metadata | Parent Epic: VWO Login Dashboard |
| REF-003 | Requirement checklist | Workspace reference | Used for completeness assessment |
| REF-004 | QA test plan template | Workspace reference | Used for plan structure |
| REF-005 | QA risk assessment guidelines | Workspace reference | Used for risk identification and prioritization |
| REF-006 | Quality gates reference | Workspace reference | Used for entry, exit, and review controls |
| REF-007 | Traceability guide | Workspace reference | Used for RTM expectations |
| REF-008 | Non-functional testing guidelines | Workspace reference | Used for applicable testing guidance |
| REF-009 | API testing guidelines | Workspace reference | Used for pending API applicability and coverage |

No approved acceptance criteria were found in the SCRUM-5 description or Jira fields. No attached files, comments, components, labels, fix versions, or API specifications were available from the retrieved Jira issue.

## 3. Requirement Completeness Assessment

### 3.1 Confirmed Requirements

The following requirements are explicitly described in SCRUM-5:

| Requirement ID | Requirement Summary | Source |
|---|---|---|
| SCRUM-5-FR-001 | Email and password-based login with secure validation | SCRUM-5 |
| SCRUM-5-FR-002 | Secure session handling with configurable timeout periods | SCRUM-5 |
| SCRUM-5-FR-003 | Optional multi-factor authentication | SCRUM-5 |
| SCRUM-5-FR-004 | Enterprise SSO integration | SCRUM-5 |
| SCRUM-5-FR-005 | Real-time field validation on blur | SCRUM-5 |
| SCRUM-5-FR-006 | Automatic email format validation | SCRUM-5 |
| SCRUM-5-FR-007 | Password strength visual feedback | SCRUM-5 |
| SCRUM-5-FR-008 | Clear, actionable authentication failure messages | SCRUM-5 |
| SCRUM-5-FR-009 | Forgot password flow with secure token generation | SCRUM-5 |
| SCRUM-5-FR-010 | Email-based password recovery | SCRUM-5 |
| SCRUM-5-FR-011 | Enforced password complexity standards | SCRUM-5 |
| SCRUM-5-FR-012 | Responsive, mobile-optimized interface | SCRUM-5 |
| SCRUM-5-FR-013 | Automatic focus on the first input field | SCRUM-5 |
| SCRUM-5-FR-014 | Clickable form labels | SCRUM-5 |
| SCRUM-5-FR-015 | Clear loading feedback during authentication | SCRUM-5 |
| SCRUM-5-FR-016 | Screen-reader support and keyboard navigation | SCRUM-5 |
| SCRUM-5-FR-017 | High-contrast accessibility options | SCRUM-5 |
| SCRUM-5-FR-018 | Light and Dark Mode support | SCRUM-5 |
| SCRUM-5-FR-019 | End-to-end encrypted authentication transmission | SCRUM-5 |
| SCRUM-5-FR-020 | Encrypted password storage using industry-standard hashing | SCRUM-5 |
| SCRUM-5-FR-021 | Secure session token generation and management | SCRUM-5 |
| SCRUM-5-FR-022 | HTTPS enforcement for login communications | SCRUM-5 |
| SCRUM-5-FR-023 | GDPR compliance for user data handling | SCRUM-5 |
| SCRUM-5-FR-024 | Enterprise security policy and audit support | SCRUM-5 |
| SCRUM-5-FR-025 | Brute-force protection through rate limiting | SCRUM-5 |
| SCRUM-5-FR-026 | Login page loads within 2 seconds on standard connections | SCRUM-5 |
| SCRUM-5-FR-027 | Compressed images and minified CSS/JavaScript | SCRUM-5 |
| SCRUM-5-FR-028 | CDN utilization | SCRUM-5 |
| SCRUM-5-FR-029 | 99.9% high availability | SCRUM-5 |
| SCRUM-5-FR-030 | Support for thousands of simultaneous login attempts | SCRUM-5 |
| SCRUM-5-FR-031 | Multi-region deployment | SCRUM-5 |
| SCRUM-5-FR-032 | Transition to the VWO core platform after successful authentication | SCRUM-5 |
| SCRUM-5-FR-033 | Login success/failure analytics integration | SCRUM-5 |
| SCRUM-5-FR-034 | Customer support system integration | SCRUM-5 |
| SCRUM-5-FR-035 | Enterprise SSO protocols, including SAML and OAuth | SCRUM-5 |
| SCRUM-5-FR-036 | Optional social login with Google, Microsoft, and other providers | SCRUM-5 |
| SCRUM-5-FR-037 | WCAG 2.1 AA compliance | SCRUM-5 |

### 3.2 Requirement Testability

| Status | Requirements | Reason |
|---|---|---|
| Testable at a high level | SCRUM-5-FR-001, 005-018, 022, 026, 032-034 | A behavioral testing objective is stated but detailed acceptance criteria and expected outputs may still be needed |
| Partially Testable | SCRUM-5-FR-002-004, 008-011, 019-025, 027-031, 035-037 | The requirement is stated but implementation details, thresholds, formats, protocols, or validation rules are missing or insufficient |
| Not Testable until clarified | No dedicated acceptance criteria field or measurable implementation rules are present for the story | No source-defined expected result can be confirmed for acceptance testing |

No acceptance criteria are assumed or added for requirements that lack verification details.

### 3.3 Clarification Log

| Gap ID | Requirement ID | Area | Observation / Gap | Impact on Testing | Clarification Question | Priority | Status |
|---|---|---|---|---|---|---|---|
| GAP-001 | SCRUM-5 | Acceptance Criteria | No explicit acceptance criteria are present | Acceptance pass/fail conditions cannot be finalized | Which acceptance criteria are approved for SCRUM-5? | Critical | Open |
| GAP-002 | SCRUM-5-FR-001 | Authentication | Valid credential behavior and failure behavior are not fully specified | Expected outcomes and login success behavior require confirmation | What is the approved login success response and exact authentication failure behavior? | High | Open |
| GAP-003 | SCRUM-5-FR-002 | Session Management | Session timeout duration and timeout behavior are not specified | Timeout testing cannot be designed with a defined threshold | What session timeout duration and behavior are required? | High | Open |
| GAP-004 | SCRUM-5-FR-003 | Multi-Factor Authentication | MFA enrollment, methods, recovery, and fallback behavior are not specified | MFA coverage cannot be finalized | Which MFA methods and recovery flows are in scope for this release? | High | Open |
| GAP-005 | SCRUM-5-FR-004, 035 | SSO | Provider, protocol configurations, role mapping, and error behavior are not specified | SSO end-to-end testing cannot be finalized | Which SSO providers and protocol versions are in scope, and what are the approved success and error behaviors? | High | Open |
| GAP-006 | SCRUM-5-FR-006, 011 | Validation | Email validation rules and password complexity standards are not defined | Boundary and negative test data cannot be finalized | What exact email format rules and password complexity requirements apply? | High | Open |
| GAP-007 | SCRUM-5-FR-009 | Password Reset | Token lifetime, reuse, invalidation, and delivery behavior are not specified | Reset security and negative testing cannot be finalized | What are the approved password reset token and error-handling requirements? | High | Open |
| GAP-008 | SCRUM-5-FR-019-022 | Security | Encryption protocols, hashing algorithms, and certificate expectations are not named | Security validation has no approved implementation baseline | Which approved cryptographic algorithms and TLS configuration standards must be validated? | High | Open |
| GAP-009 | SCRUM-5-FR-023 | Compliance | Applicable GDPR implementation details and audit evidence are not provided | Compliance testing scope is unresolved | Which GDPR controls and evidence are required for release? | High | Open |
| GAP-010 | SCRUM-5-FR-024-025 | Security | Audit requirements and rate-limit thresholds are not specified | Authorization, audit, and brute-force testing cannot be finalized | What audit events and rate-limit thresholds are approved? | High | Open |
| GAP-011 | SCRUM-5-FR-026 | Performance | Standard connection profile and measurement conditions are not defined | Sub-2-second target cannot be measured reliably | What device, network, browser, warm/cold cache, and measurement method define compliance? | High | Open |
| GAP-012 | SCRUM-5-FR-030-031 | Scalability | Expected concurrent-login count, workload profile, and test duration are not specified | Load and scalability thresholds cannot be set | What workload profile and regional deployment requirements are approved? | High | Open |
| GAP-013 | SCRUM-5-FR-033-034 | Integrations | Integration endpoints, contracts, and failure behavior are not available | Integration test scope cannot be finalized | Provide API specifications and approved success/failure behavior for analytics and support integrations | High | Open |
| GAP-014 | SCRUM-5-FR-036 | Social Login | Supported providers and account-linking rules are not fully specified | Social authentication scenarios cannot be finalized | Which social providers and account-linking behaviors are in scope? | Medium | Open |
| GAP-015 | SCRUM-5-FR-037 | Accessibility | Testing scope and supported assistive technologies are not specified | Accessibility validation scope is incomplete | Which WCAG version and assistive technologies/browsers are required for this release? | High | Open |
| GAP-016 | SCRUM-5 | Environment | Environment URLs, deployments, test accounts, and access are not available | Execution cannot be scheduled or initiated | Which environments, credentials, and owners are approved for testing? | High | Open |
| GAP-017 | SCRUM-5 | API/Data | API specifications, schemas, database access, and test data policies are not available | API and data testing cannot be finalized | Provide API contracts and authorized test-data arrangements | High | Open |

## 4. Scope of Testing

### 4.1 In Scope

| Module | Feature | Testing Scope | Requirement Reference |
|---|---|---|---|
| Authentication | Login form | Email/password authentication behavior and error handling where requirements permit | SCRUM-5-FR-001, 005-008 |
| Session Management | Session lifecycle | Secure session handling and configurable timeout behavior after timeout requirements are clarified | SCRUM-5-FR-002, 021 |
| Identity | MFA and SSO | MFA and enterprise SSO behavior after methods/providers and expected flows are clarified | SCRUM-5-FR-003-004, 035 |
| Password Management | Reset and recovery | Password reset, recovery, and password-complexity behavior after rules are clarified | SCRUM-5-FR-009-011 |
| UI / UX | Responsive login interface | Responsive behavior, labels, focus, loading states, branding, themes | SCRUM-5-FR-012-018 |
| Accessibility | WCAG validation | Screen-reader, keyboard, high contrast, and WCAG 2.1 AA scope after confirmation | SCRUM-5-FR-016-017, 037 |
| Security | Login protection | Transport security, password protection, session security, rate limiting, and approved compliance controls | SCRUM-5-FR-019-025 |
| Performance | Login page | Page-load validation against 2 seconds under an approved test profile | SCRUM-5-FR-026 |
| Scalability | Login capacity | Capacity and availability validation after workload/SLOs are approved | SCRUM-5-FR-029-031 |
| Integrations | Platform transition | Core-platform transition and analytics/support integrations after contracts are available | SCRUM-5-FR-032-034 |
| Social Login | Social authentication | Optional providers and account-linking behavior after scope is clarified | SCRUM-5-FR-036 |

### 4.2 Out of Scope

| Area | Exclusion | Reason |
|---|---|---|
| Detailed test case creation | Deferred | User requested a Test Plan only; detailed test cases require approval |
| Biometric and adaptive authentication | TBD | Future-enhancement items are mentioned in SCRUM-5 but are not identified as current release requirements |
| PWA and advanced personalization | TBD | Mentioned as future enhancements, not confirmed in-scope implementation |
| API testing | TBD | No API specifications or endpoints are available |
| Database testing | TBD | No database schema or authorized validation rules are available |
| Arbitrary performance thresholds | Excluded | Beyond the stated 2-second target and 99.9% uptime, no measured thresholds or workload profiles are defined |
| Arbitrary security standards | Excluded | Industry guidance does not replace approved project requirements |

### 4.3 Scope Assumptions and Constraints

- SCRUM-5 is the authorized source for this Test Plan.
- The Jira description is treated as a confirmed requirement source, but it does not contain explicit acceptance criteria.
- The current release scope for all future-enhancement statements is TBD.
- No environment, build, test account, API contract, browser matrix, or test-data source is confirmed.
- No project-specific defect severity definitions or quality targets are confirmed.
- Security testing must remain authorized and within the approved test environment.
- No assumption should be treated as an acceptance criterion.

## 5. Test Strategy

### 5.1 Testing Approach

Testing will follow requirement-based and risk-based planning:

1. Clarify critical requirements and acceptance criteria.
2. Review approved UI designs, API specifications, security rules, and environment details.
3. Design high-level scenarios mapped to confirmed requirements.
4. Obtain test-design review and approvals.
5. Prepare test data and environment readiness evidence.
6. Execute approved tests in controlled environments.
7. Log defects and link them to requirements or approved testing objectives.
8. Perform agreed regression, retest, and release-readiness checks.

### 5.2 Testing Types

| Testing Type | Applicability | Planned Coverage |
|---|---|---|
| Functional Testing | Yes | Login, validation, password recovery, MFA, SSO, session behavior, and platform transition |
| UI Testing | Yes | Layout, labels, focus, loading, themes, responsive behavior, and visual consistency |
| API Testing | TBD | Applicable only after API contracts and endpoints are available |
| Integration Testing | TBD | SSO, core platform, analytics, support, and social integrations after dependencies are known |
| Database Testing | TBD | Only if data entities, access, and authorized validation rules are provided |
| Smoke Testing | Proposed | Core login and platform-transition flow after a build is deployed |
| Sanity Testing | Proposed | Targeted validation of fixes and configuration changes |
| Regression Testing | Proposed | Impacted authentication and login flows after approved regression scope is agreed |
| Accessibility Testing | Yes | Keyboard navigation, screen readers, labels, high contrast, and WCAG 2.1 AA scope after confirmation |
| Performance Testing | Yes / Threshold TBD | 2-second login page target and approved workload profile |
| Security Testing | Yes / Scope TBD | Authentication, session, transport, password storage, rate limiting, and compliance controls |
| Compatibility Testing | TBD | Browser/device matrix must be approved |
| AI / LLM Testing | Not Applicable | SCRUM-5 does not describe AI or LLM functionality |

### 5.3 Test Design Techniques

- Positive and negative testing
- Equivalence partitioning
- Boundary value analysis
- State transition testing
- Error and exception scenario analysis
- Decision-table testing for authentication rules when approved
- Risk-based prioritization
- Exploratory testing for approved usability risks

Detailed expected results and test data will remain TBD until the related acceptance criteria and specifications are approved.

### 5.4 Test Execution Approach

- Execute only from an approved build and environment.
- Record test status as Pass, Fail, Blocked, or Not Run.
- Attach evidence according to project guidelines.
- Link defects to requirement IDs and approved test objectives.
- Retest fixes and evaluate impacted regression areas.
- Escalate blocked critical requirements to the requirement owner.
- Maintain the traceability matrix throughout execution.

### 5.5 Automation Approach

| Area | Approach | Tool / Framework | Status |
|---|---|---|---|
| UI Automation | TBD after stable selectors and environment are confirmed | TBD | TBD |
| API Automation | TBD after API contracts are available | TBD | TBD |
| Regression Automation | TBD after stable approved smoke/regression scope | TBD | TBD |
| Security Automation | TBD; manual and approved specialist testing may be required | TBD | TBD |
| Accessibility Automation | TBD; automated checks do not replace manual validation | TBD | TBD |

No automation coverage or tool availability is confirmed.

## 6. Test Environment

| Environment | Purpose | URL / Endpoint | Availability | Owner |
|---|---|---|---|---|
| DEV | Development validation | TBD | TBD | TBD |
| QA | QA execution | TBD | TBD | TBD |
| UAT | Business acceptance | TBD | TBD | TBD |
| PROD | Production validation / monitoring | TBD | TBD | TBD |

### 6.1 Environment Dependencies

- Application build and deployment confirmation
- Authentication services
- MFA provider, if in scope
- Enterprise SSO provider, if in scope
- Social identity providers, if in scope
- Password reset email service
- VWO core platform
- Analytics integration
- Customer support integration
- Database access, if authorized
- Test accounts and role permissions
- HTTPS certificates
- CDN and regional deployment configuration
- Monitoring and logging access

All environment dependencies are TBD until ownership and availability are confirmed.

## 7. Test Data Strategy

- Test data must be approved for use and comply with organizational privacy requirements.
- The data strategy must include valid, invalid, empty, and missing inputs after field rules are approved.
- Password-reset test data must use authorized non-production accounts.
- Identity-provider test accounts must be approved and isolated from production data.
- Sensitive values and real credentials must not be stored in this Test Plan or test evidence.
- Data setup, masking, retention, and cleanup rules are TBD.
- No personal or production data may be used unless explicitly authorized.

## 8. Test Deliverables

| Deliverable | Description | Owner | Target Date | Status |
|---|---|---|---|---|
| Test Plan | This requirement-driven QA plan | QA | TBD | Draft |
| Requirement Clarification Log | Open questions and requirement gaps | QA / BA / PO | TBD | Open |
| Test Scenarios | High-level scenarios after requirements are clarified | QA | TBD | Not Started |
| Test Cases | Detailed executable cases only after plan approval | QA | TBD | Deferred |
| RTM | Requirement-to-scenario and requirement-to-case traceability | QA | TBD | TBD |
| Risk Register | Testing risks and mitigations | QA | TBD | TBD |
| Defect Report | Logged defects and status | QA | TBD | TBD |
| Test Summary Report | Execution evidence and release quality summary | QA | TBD | TBD |

### 8.1 Requirements Traceability Matrix

| Requirement ID | Requirement Summary | Test Objective | Scenario ID | Test Case ID | Execution Status | Defect ID |
|---|---|---|---|---|---|---|
| SCRUM-5-FR-001 | Email/password login | Verify approved login behavior | TBD | TBD | Not Started | TBD |
| SCRUM-5-FR-002 | Session handling | Verify approved timeout and session behavior | TBD | TBD | Not Started | TBD |
| SCRUM-5-FR-003 | MFA | Verify approved MFA behavior | TBD | TBD | Not Started | TBD |
| SCRUM-5-FR-004 | Enterprise SSO | Verify approved SSO behavior | TBD | TBD | Not Started | TBD |
| SCRUM-5-FR-005 to 008 | Input and authentication feedback | Verify approved validation and failure behavior | TBD | TBD | Not Started | TBD |
| SCRUM-5-FR-009 to 011 | Password management | Verify approved reset, recovery, and complexity behavior | TBD | TBD | Not Started | TBD |
| SCRUM-5-FR-012 to 018 | Responsive UI and UX | Verify approved interface behavior and themes | TBD | TBD | Not Started | TBD |
| SCRUM-5-FR-019 to 025 | Security and compliance | Verify approved security controls and rate limiting | TBD | TBD | Not Started | TBD |
| SCRUM-5-FR-026 to 031 | Performance and scalability | Verify approved page performance and capacity targets | TBD | TBD | Not Started | TBD |
| SCRUM-5-FR-032 to 034 | Platform and support integrations | Verify approved integration behavior | TBD | TBD | Not Started | TBD |
| SCRUM-5-FR-035 to 036 | SSO/social identity | Verify approved provider behavior | TBD | TBD | Not Started | TBD |
| SCRUM-5-FR-037 | Accessibility | Verify approved WCAG 2.1 AA scope | TBD | TBD | Not Started | TBD |

The RTM will be maintained in the approved test management repository or tool.

## 9. Roles and Responsibilities

| Role | Responsibility |
|---|---|
| QA Lead | Own Test Plan, risks, quality gates, and reporting |
| QA Engineer | Clarify testing feasibility, prepare scenarios/cases, execute tests, and report evidence |
| Developer | Resolve defects and provide implementation details |
| Business Analyst / Requirement Author | Resolve requirement gaps and confirm acceptance criteria |
| Product Owner | Confirm scope, acceptance criteria, and business priorities |
| Security Owner | Approve security testing scope and controls |
| Performance Owner | Approve workload, thresholds, and test profile |
| Environment Owner | Provide build, environment, access, and integrations |

## 10. Defect Management

### 10.1 Lifecycle

New -> Assigned -> In Progress -> Fixed -> Retest -> Closed

Rejected, Deferred, Duplicate, and Reopened statuses may be used if supported by the project defect process.

### 10.2 Severity Definitions

| Severity | Description |
|---|---|
| Critical | Confirmed release-blocking failure or severe security/data impact |
| High | Major functionality is broken without an acceptable workaround |
| Medium | Functionality is affected with a workaround |
| Low | Minor functional or cosmetic issue |

Project-approved severity and defect-assignment rules are TBD.

## 11. Entry Criteria

- SCRUM-5 requirement gaps have been reviewed.
- Critical clarification questions have owners and target resolution dates.
- Acceptance criteria are available for in-scope critical requirements.
- A deployable build is available.
- Test environment and access are confirmed.
- Required test accounts and approved test data are available.
- Required integrations or approved substitutes are available.
- Test data, environment, and test-design reviews are complete.
- Any unresolved entry exception has documented approval.

## 12. Exit Criteria

- Agreed test scope has been executed or formally deferred.
- Critical scenarios have associated approved expected results.
- Project-approved execution and pass-rate targets have been met or exceptions documented.
- Critical and high-severity defects have been reviewed.
- No unresolved release-critical risk lacks an accountable owner.
- Requirement traceability is updated.
- Regression scope is complete or explicitly deferred.
- Execution evidence is complete and reportable.
- Outstanding risks and limitations have been communicated.
- Quality targets remain TBD until approved by stakeholders.

## 13. Risks and Mitigation

| Risk ID | Risk | Likelihood | Impact | Mitigation | Contingency | Owner | Status |
|---|---|---|---|---|---|---|---|
| RISK-001 | No explicit acceptance criteria | TBD | TBD | Obtain approved acceptance criteria before test design | Mark affected requirements as blocked/partially testable | Product Owner / BA | Open |
| RISK-002 | Authentication thresholds and validation rules are incomplete | TBD | TBD | Clarify password, email, MFA, SSO, reset, and timeout requirements | Defer affected scenarios; document limitations | Requirement Owner | Open |
| RISK-003 | Security implementation and compliance details are unspecified | TBD | TBD | Obtain approved cryptography, audit, rate-limit, and privacy controls | Conduct only authorized high-level and approved security validation | Security Owner | Open |
| RISK-004 | Performance and scalability profiles are missing | TBD | TBD | Confirm connection profile, concurrency, workload, and uptime evidence | Do not claim performance or scalability pass status | Performance Owner | Open |
| RISK-005 | API and integration contracts are unavailable | TBD | TBD | Provide API specifications and integration dependencies | Limit testing to available UI flows | Technical Owner | Open |
| RISK-006 | Environment, test accounts, and test data are unavailable | TBD | TBD | Confirm environment and access owners | Use approved substitutes only if available | Environment Owner | Open |
| RISK-007 | Accessibility scope and supported platforms are not confirmed | TBD | TBD | Confirm WCAG interpretation, assistive technologies, browsers, and devices | Record coverage limitations | PO / Accessibility Owner | Open |
| RISK-008 | Browser/device compatibility matrix is missing | TBD | TBD | Obtain approved supported platforms | Use no unsupported platform assumptions | Product Owner | Open |
| RISK-009 | Future-enhancement statements may be misinterpreted as current scope | TBD | TBD | Confirm release scope explicitly | Exclude until approved as in scope | Product Owner | Open |

Likelihood, impact, and risk scores will be set only after stakeholders approve the applicable risk model and project context.

## 14. Dependencies

| Dependency ID | Dependency | Owner | Required By | Impact if Unavailable | Status |
|---|---|---|---|---|---|
| DEP-001 | Approved acceptance criteria | Product Owner / BA | Before test design | Acceptance testing cannot be finalized | Open |
| DEP-002 | UI/UX designs | UX / Product | Before UI test design | Layout and interaction expected results cannot be confirmed | TBD |
| DEP-003 | API specifications | Engineering | Before API/integration design | API and integration coverage blocked | TBD |
| DEP-004 | Environment and build | Environment Owner | Before execution | Test execution blocked | TBD |
| DEP-005 | Test accounts and permissions | Environment / Security Owner | Before execution | Authentication and authorization testing blocked | TBD |
| DEP-006 | Identity-provider configuration | SSO / MFA Owner | Before identity testing | MFA/SSO/social login testing blocked | TBD |
| DEP-007 | Test-data and privacy rules | Data / Privacy Owner | Before test preparation | Invalid or unauthorized test data use risk | TBD |
| DEP-008 | Approved browser/device matrix | Product / Engineering | Before compatibility design | Compatibility scope unresolved | TBD |
| DEP-009 | Performance workload and thresholds | Performance / Architecture Owner | Before load testing | Performance testing not measurable | TBD |

## 15. Test Schedule

| Activity | Planned Start | Planned End | Owner | Status |
|---|---|---|---|---|
| Requirement clarification | TBD | TBD | QA / BA / PO | In Progress |
| Test Plan review | TBD | TBD | QA / Stakeholders | Draft |
| Test design | TBD | TBD | QA | Not Started |
| Environment readiness | TBD | TBD | Environment Owner | TBD |
| Test data readiness | TBD | TBD | QA / Data Owner | TBD |
| Test execution | TBD | TBD | QA | Not Started |
| Defect retesting | TBD | TBD | QA / Development | Not Started |
| Regression testing | TBD | TBD | QA | TBD |
| Test closure | TBD | TBD | QA | Not Started |

## 16. Test Metrics and Reporting

- Requirements in scope
- Requirements with approved acceptance criteria
- Requirements partially testable or not testable
- Planned, executed, and passed requirement coverage
- Planned, executed, passed, failed, blocked, and not-run tests
- Defects by severity and status
- Open risks and blockers
- Environment readiness
- Entry and exit criteria status
- Test design and execution evidence

Metric formulas and reporting frequency require project approval.

## 17. Approval and Sign-Off

| Role | Name | Decision | Date | Comments |
|---|---|---|---|---|
| QA Lead | TBD | Pending | TBD | |
| Product Owner | TBD | Pending | TBD | |
| Business Analyst / Requirement Author | TBD | Pending | TBD | |
| Engineering Lead | TBD | Pending | TBD | |
| Security Owner | TBD | Pending | TBD | |
| Project Manager | TBD | Pending | TBD | |

This document is not approved and must not be treated as approved scope or release criteria.

## 18. Revision History

| Version | Date | Author | Description |
|---|---|---|---|
| 1.0 | 2026-11-29 | QA | Initial draft based on Jira SCRUM-5 |

## Appendix A - Source Requirement Inventory

The source Jira issue contains the following product areas:

- Executive summary and project overview
- Target users and business objectives
- Existing login features
- Authentication and session management
- Field validation and password management
- Responsive UI and accessibility
- Branding and theme support
- Security and compliance
- Performance, availability, and scalability
- Integrations
- User journeys and error recovery
- Success metrics
- Implementation phases
- Risk mitigation
- Future enhancements

Success metrics in SCRUM-5 include:

- Target 95%+ login success rate
- Sub-2-second login page loading
- 90%+ user satisfaction
- Zero successful brute-force attacks or unauthorized access
- 100% compliance with security audit requirements
- No unauthorized session hijacking incidents
- 20% reduction in login-related support tickets

These values are recorded as source statements but are not converted into approved Test Plan targets until the requirement owner confirms their applicability and test method.
