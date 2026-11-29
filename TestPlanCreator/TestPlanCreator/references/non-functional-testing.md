# Non-Functional Testing Guidelines

## 1. Purpose

Define the approach for identifying, planning, and validating non-functional requirements.

Non-functional testing must be included only when applicable to the project and supported by requirements, risk assessment, or an approved stakeholder decision.

## 2. Performance Testing

### Objective

Evaluate application performance against defined response-time, throughput, concurrency, and resource-utilization expectations.

### Coverage Areas

- [ ] Response time
- [ ] Throughput
- [ ] Concurrent users
- [ ] Load handling
- [ ] Stress behavior
- [ ] Spike handling
- [ ] Endurance behavior
- [ ] Resource utilization
- [ ] Database performance
- [ ] API performance

### Requirement Information Needed

| Requirement | Expected Information |
|---|---|
| Response Time | Maximum or target response time |
| Throughput | Expected transactions per second |
| Concurrency | Expected concurrent users or requests |
| Load Profile | Normal and peak workload |
| Duration | Test duration |
| Resource Limits | CPU, memory, and other thresholds |
| Failure Criteria | Acceptable error rate and failure behavior |

### Suggested Tools

- JMeter
- Gatling
- k6
- LoadRunner

> Tool selection depends on project standards and availability. Do not invent performance thresholds.

## 3. Security Testing

### Objective

Assess whether the application protects information, resources, and operations according to defined security requirements.

### Coverage Areas

- [ ] Authentication
- [ ] Authorization
- [ ] Role-based access control
- [ ] Session management
- [ ] Input validation
- [ ] Sensitive data exposure
- [ ] Encryption requirements
- [ ] Error handling
- [ ] Audit logging
- [ ] API access control
- [ ] Configuration security

### Reference Frameworks

Where applicable, consider:

- OWASP Application Security Verification Standard (ASVS)
- OWASP Top 10
- OWASP API Security Top 10

> Use the versions adopted by the organization. Security testing beyond normal functional validation must be authorized and performed within the approved scope.

## 4. Accessibility Testing

### Objective

Evaluate whether users with disabilities can access and interact with the application according to the applicable accessibility requirements.

### Coverage Areas

- [ ] Keyboard navigation
- [ ] Visible focus indicators
- [ ] Screen-reader compatibility
- [ ] Semantic structure
- [ ] Form labels
- [ ] Alternative text
- [ ] Color contrast
- [ ] Error identification
- [ ] Accessible names and roles
- [ ] Zoom and text resizing
- [ ] Focus order

### Reference Standards

- WCAG 2.2, where adopted
- Applicable organizational accessibility standards
- Applicable legal or regulatory requirements

### Suggested Tools

- axe DevTools
- WAVE
- Lighthouse
- Screen readers such as NVDA or VoiceOver

> Automated accessibility tools do not replace manual accessibility validation.

## 5. Compatibility Testing

### Objective

Verify that the application works across the supported browsers, operating systems, devices, and screen sizes.

### Coverage Areas

- [ ] Browser compatibility
- [ ] Operating system compatibility
- [ ] Mobile and desktop layouts
- [ ] Responsive behavior
- [ ] Screen resolution
- [ ] Device-specific functionality
- [ ] Browser-specific rendering
- [ ] API client compatibility where relevant

### Compatibility Matrix

| Browser / Platform | Version | Device Type | Testing Required |
|---|---|---|---|
| Chrome | TBD | Desktop | TBD |
| Edge | TBD | Desktop | TBD |
| Firefox | TBD | Desktop | TBD |
| Safari | TBD | Desktop / Mobile | TBD |
| Android | TBD | Mobile | TBD |
| iOS | TBD | Mobile | TBD |

> Only include platforms supported by the project.

## 6. Reliability and Availability Testing

### Objective

Evaluate whether the application remains operational and behaves correctly under expected operating conditions.

### Coverage Areas

- [ ] Service availability
- [ ] Failure handling
- [ ] Recovery behavior
- [ ] Retry mechanisms
- [ ] Fault tolerance
- [ ] Session recovery
- [ ] Data consistency after failure
- [ ] Graceful degradation

> Capture the actual service-level objectives and recovery expectations if defined.

## 7. Scalability Testing

### Objective

Evaluate the application's ability to support increasing workload while meeting agreed performance and capacity expectations.

### Coverage Areas

- [ ] Increasing user load
- [ ] Increasing transaction volume
- [ ] Data growth
- [ ] Resource scaling
- [ ] Database scalability
- [ ] Integration capacity
- [ ] Response-time degradation

## 8. Usability Testing

### Objective

Evaluate whether the application is understandable and usable for its intended audience.

### Coverage Areas

- [ ] Navigation clarity
- [ ] Consistency
- [ ] Form usability
- [ ] Error message clarity
- [ ] User workflow efficiency
- [ ] Information presentation
- [ ] Feedback and confirmation messages

> Usability acceptance criteria should be agreed with relevant stakeholders.

## 9. Localization and Internationalization

Where applicable, validate:

- [ ] Supported languages
- [ ] Date and time formats
- [ ] Currency formats
- [ ] Number formats
- [ ] Time zones
- [ ] Character encoding
- [ ] Translated labels
- [ ] Text expansion
- [ ] Locale-specific validation
- [ ] Regional business rules

## 10. Logging and Monitoring

Where applicable, validate:

- [ ] Application error logging
- [ ] API error logging
- [ ] Correlation IDs
- [ ] Audit events
- [ ] Monitoring alerts
- [ ] Sensitive information masking
- [ ] Log retention expectations
- [ ] Operational diagnostics

> Do not expect secrets or unnecessary sensitive data to appear in logs.

## 11. AI and LLM Non-Functional Testing

For AI-enabled applications, consider the following where applicable.

### Response Performance

- [ ] Response latency
- [ ] Token generation time
- [ ] Throughput
- [ ] Concurrent request handling
- [ ] Timeout behavior

### Reliability

- [ ] Consistency across repeated prompts
- [ ] Handling of service failures
- [ ] Retry and fallback behavior
- [ ] Model availability

### Safety and Security

- [ ] Prompt injection resistance
- [ ] Sensitive information disclosure
- [ ] Unsafe content handling
- [ ] Unauthorized knowledge access
- [ ] Data isolation

### Output Quality

- [ ] Relevance
- [ ] Factual accuracy
- [ ] Completeness
- [ ] Groundedness
- [ ] Source attribution
- [ ] Consistency with approved policies

> AI output evaluation must use agreed evaluation criteria. Exact string matching is not always appropriate for generative responses.

## 12. Non-Functional Test Planning Matrix

| Test Type | Applicable? | Requirement Available? | Tool | Owner | Status |
|---|---|---|---|---|---|
| Performance | TBD | TBD | TBD | TBD | TBD |
| Security | TBD | TBD | TBD | TBD | TBD |
| Accessibility | TBD | TBD | TBD | TBD | TBD |
| Compatibility | TBD | TBD | TBD | TBD | TBD |
| Reliability | TBD | TBD | TBD | TBD | TBD |
| Scalability | TBD | TBD | TBD | TBD | TBD |
| Usability | TBD | TBD | TBD | TBD | TBD |
| AI Quality | TBD | TBD | TBD | TBD | TBD |

## 13. Mandatory Rules

- Do not assume all non-functional test types apply.
- Obtain measurable acceptance criteria wherever possible.
- Do not invent thresholds or service-level objectives.
- Document unavailable tools and environments.
- Identify specialist testing dependencies.
- Record risks where non-functional requirements are missing.
- Distinguish functional validation from formal non-functional testing.
