# Requirement Analysis Checklist

## 1. Purpose

Use this checklist to assess the completeness, clarity, testability, and traceability of project requirements before preparing the QA Test Plan.

Requirements may come from:

- Jira Epics, Stories, Tasks, and Bugs
- Business Requirements Specification (BRS)
- Software Requirements Specification (SRS)
- Functional specification documents
- User stories and acceptance criteria
- API specifications, Swagger/OpenAPI documentation
- UI/UX designs and Figma references
- Architecture and integration documents
- Approved business rules and process documents

## 2. Requirement Source Information

Capture the following details for each requirement:

| Field | Description |
|---|---|
| Requirement ID | Jira issue key or document reference |
| Requirement Title | Requirement or feature name |
| Requirement Description | Business or functional requirement |
| Requirement Type | Functional, non-functional, technical, integration, etc. |
| Priority | Critical, High, Medium, Low |
| Acceptance Criteria | Expected behavior and measurable outcomes |
| Dependencies | Related stories, systems, APIs, or external services |
| Source | Jira, BRS, SRS, API document, etc. |
| Status | Draft, Approved, In Progress, Completed |
| Owner | Business analyst, product owner, or requirement author |

## 3. Requirement Completeness Checklist

### 3.1 Business Understanding

- [ ] Is the business objective clearly defined?
- [ ] Is the problem being solved explained?
- [ ] Are the expected business outcomes documented?
- [ ] Are the intended users or stakeholders identified?
- [ ] Are business workflows and process boundaries documented?
- [ ] Are assumptions and constraints identified?

### 3.2 Functional Requirements

- [ ] Is each feature clearly described?
- [ ] Are expected inputs and outputs defined?
- [ ] Are business rules documented?
- [ ] Are user roles and permissions defined?
- [ ] Are mandatory and optional fields identified?
- [ ] Are field validations and error messages specified?
- [ ] Are positive scenarios covered?
- [ ] Are negative scenarios covered?
- [ ] Are boundary and limit conditions specified?
- [ ] Are empty, null, and invalid input behaviors defined?
- [ ] Are state transitions and workflow conditions documented?
- [ ] Are exception-handling expectations defined?

### 3.3 Acceptance Criteria

- [ ] Does each story have acceptance criteria?
- [ ] Are acceptance criteria specific and measurable?
- [ ] Can each criterion be verified through testing?
- [ ] Are expected results clearly defined?
- [ ] Are negative and boundary conditions addressed?
- [ ] Are dependencies and preconditions identified?
- [ ] Are ambiguous terms clarified?
- [ ] Are acceptance criteria consistent with the requirement description?

### 3.4 UI and User Experience

- [ ] Are UI designs or wireframes available?
- [ ] Are screen layouts and navigation flows documented?
- [ ] Are field labels, placeholders, and mandatory indicators specified?
- [ ] Are validation messages defined?
- [ ] Are loading, empty, success, and error states covered?
- [ ] Are responsive layout expectations documented?
- [ ] Are browser and device requirements defined?
- [ ] Are accessibility expectations documented?

### 3.5 API and Integration

- [ ] Are API endpoints documented?
- [ ] Are HTTP methods defined?
- [ ] Are request and response schemas available?
- [ ] Are mandatory headers and authentication requirements specified?
- [ ] Are success and error response codes documented?
- [ ] Are field-level validation rules defined?
- [ ] Are timeout and retry behaviors specified?
- [ ] Are integration dependencies identified?
- [ ] Are downstream and upstream systems identified?
- [ ] Are API versioning and backward compatibility expectations documented?

### 3.6 Data and Database

- [ ] Are data entities and relationships documented?
- [ ] Are mandatory and optional fields identified?
- [ ] Are data types and constraints specified?
- [ ] Are data migration requirements identified?
- [ ] Are data integrity rules documented?
- [ ] Are duplicate and conflicting data scenarios addressed?
- [ ] Are data retention and deletion requirements specified?
- [ ] Is test data availability confirmed?

### 3.7 Non-Functional Requirements

Check applicability and requirement availability for:

- [ ] Performance and response time
- [ ] Scalability and capacity
- [ ] Security and authorization
- [ ] Accessibility
- [ ] Compatibility
- [ ] Reliability and availability
- [ ] Recovery and resilience
- [ ] Usability
- [ ] Localization and internationalization
- [ ] Logging and monitoring
- [ ] Auditability
- [ ] Data privacy

> Do not invent performance thresholds, security standards, or availability targets when they are not documented.

### 3.8 AI and LLM Requirements (When Applicable)

- [ ] Is the AI use case clearly defined?
- [ ] Are supported inputs and expected outputs documented?
- [ ] Are reference documents or knowledge sources identified?
- [ ] Are hallucination and unsupported-answer expectations defined?
- [ ] Are grounding and source attribution requirements specified?
- [ ] Are prompt injection and unsafe-input risks considered?
- [ ] Are refusal and fallback behaviors defined?
- [ ] Are response relevance and completeness measurable?
- [ ] Are acceptable variations in generated responses defined?
- [ ] Are evaluation datasets and expected evaluation methods available?
- [ ] Are model version and configuration dependencies documented?

## 4. Requirement Testability Assessment

Assign one status to each requirement:

| Status | Meaning |
|---|---|
| Testable | Sufficient information exists to design meaningful tests |
| Partially Testable | Some details are available, but clarification is needed |
| Not Testable | Requirement is too ambiguous or lacks expected behavior |
| Not Applicable | Requirement does not apply to the project or feature |

> Record the reason for each partially testable or not-testable requirement.

## 5. Requirement Clarification Log

Use the following format to capture gaps and questions:

| Gap ID | Requirement ID | Area | Observation / Gap | Impact on Testing | Clarification Question | Priority | Status |
|---|---|---|---|---|---|---|---|
| GAP-001 | STORY-101 | Acceptance Criteria | Error behavior is not defined | Negative testing cannot be finalized | What error should be displayed for invalid input? | High | Open |
| GAP-002 | STORY-102 | API | Timeout expectation is missing | API timeout validation cannot be finalized | What is the expected timeout threshold? | Medium | Open |

> The examples above are illustrative. Replace them with actual project findings.

## 6. Requirement Quality Rating

Evaluate requirements using the following dimensions:

| Dimension | Description |
|---|---|
| Completeness | All necessary details are available |
| Clarity | Wording is understandable and unambiguous |
| Consistency | No conflicting requirements exist |
| Testability | Expected results can be verified |
| Traceability | Requirement has a unique identifier and source |
| Feasibility | Requirement can reasonably be implemented and tested |

> Use qualitative ratings such as Good, Needs Clarification, or Poor unless the project defines a scoring model.

## 7. Requirement Analysis Outputs

The analysis must produce:

- [ ] Requirement inventory
- [ ] Requirement completeness assessment
- [ ] Testability assessment
- [ ] Gaps and questions for the requirement author
- [ ] Requirement dependencies
- [ ] Initial testing considerations
- [ ] Requirement risk observations
- [ ] Requirements requiring stakeholder clarification

## 8. Mandatory Rules

- Never invent missing acceptance criteria.
- Never assume undocumented business rules.
- Do not treat an assumption as an approved requirement.
- Clearly label missing information as **TBD**.
- Clearly label proposed behavior as **Proposed**.
- Preserve the original requirement meaning.
- Reference the source requirement ID wherever possible.
- Escalate ambiguous or conflicting requirements for clarification.
- Do not finalize test coverage for unresolved critical requirements without documenting the limitation.
