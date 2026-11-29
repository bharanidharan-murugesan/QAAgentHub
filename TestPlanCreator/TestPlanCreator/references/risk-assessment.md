# QA Risk Assessment Guidelines

## 1. Purpose

Identify, evaluate, prioritize, track, and mitigate risks that may affect software quality, test coverage, testing execution, or release readiness.

> Risk assessment must be based on actual project information. Do not present assumptions as confirmed risks.

## 2. Risk Categories

### 2.1 Requirement Risks

- Incomplete requirements
- Ambiguous acceptance criteria
- Conflicting business rules
- Frequent requirement changes
- Missing requirement traceability

### 2.2 Technical Risks

- Complex application architecture
- Unstable application builds
- API contract changes
- Database migration issues
- Third-party integration failures
- Incomplete error handling

### 2.3 Environment Risks

- QA environment unavailable
- Environment configuration mismatch
- Unstable deployments
- Missing integration endpoints
- Access or permission issues

### 2.4 Test Data Risks

- Test data unavailable
- Production-like data restrictions
- Invalid or incomplete data
- Data dependency on external systems
- Data cleanup limitations

### 2.5 Execution Risks

- Limited testing time
- Insufficient QA resources
- Delayed defect fixes
- Incomplete regression coverage
- Parallel development changes

### 2.6 Non-Functional Risks

- Performance expectations not defined
- Security requirements not available
- Accessibility requirements missing
- Browser or device compatibility gaps
- Reliability and recovery expectations unclear

### 2.7 AI and LLM Risks (When Applicable)

- Hallucinated responses
- Inaccurate or incomplete answers
- Missing source grounding
- Prompt injection
- Sensitive information disclosure
- Inconsistent responses
- Model or prompt version changes
- Evaluation dataset limitations
- Bias or unsafe responses

## 3. Risk Assessment Method

Evaluate each risk using:

**Risk Score = Likelihood × Impact**

Use a 1–5 scale for both dimensions.

### 3.1 Likelihood

| Score | Rating | Description |
|---:|---|---|
| 1 | Rare | Very unlikely to occur |
| 2 | Unlikely | Could occur, but not expected |
| 3 | Possible | May occur under normal project conditions |
| 4 | Likely | Expected to occur in some circumstances |
| 5 | Almost Certain | Highly likely or already occurring |

### 3.2 Impact

| Score | Rating | Description |
|---:|---|---|
| 1 | Insignificant | Minimal impact on testing |
| 2 | Minor | Limited testing disruption |
| 3 | Moderate | Noticeable impact on coverage or schedule |
| 4 | Major | Significant impact on quality or delivery |
| 5 | Critical | Release, business, security, or data integrity impact |

### 3.3 Risk Priority

| Risk Score | Priority |
|---:|---|
| 1–4 | Low |
| 5–9 | Medium |
| 10–16 | High |
| 17–25 | Critical |

> These are suggested scoring bands. Replace them if the organization has an approved risk model.

## 4. Risk Register Template

| Risk ID | Category | Risk Description | Likelihood | Impact | Score | Priority | Mitigation | Contingency | Owner | Status |
|---|---|---|---:|---:|---:|---|---|---|---|---|
| RISK-001 | Environment | QA environment may not be available on time | 3 | 4 | 12 | High | Confirm deployment schedule | Use an approved alternative environment if available | TBD | Open |
| RISK-002 | Requirement | Acceptance criteria are incomplete | 4 | 4 | 16 | High | Conduct requirement review | Record limitations and seek approval | TBD | Open |

> The examples are illustrative and must not be copied as actual project findings without validation.


## 5. AI-Specific Risk Considerations

Apply the following additional risk considerations when the project involves AI/ML models, Generative AI, Large Language Models (LLMs), RAG-based applications, chatbots, or AI agents.

AI-specific risks should be assessed based on the solution architecture, business impact, intended use, and applicable governance requirements.

### 5.1 AI Risk Assessment Areas

| Risk Area | Risk Considerations |
|---|---|
| Accuracy and Reliability | Incorrect, inconsistent, or unreliable AI-generated responses and predictions. |
| Hallucination | AI-generated information that is factually incorrect or unsupported by source documents. |
| Data Privacy and Security | Exposure of sensitive information, data leakage, or unauthorized access. |
| Bias and Fairness | Biased outputs or inconsistent treatment across different inputs or user groups. |
| Prompt Injection | Malicious or manipulated prompts that cause unintended agent behavior. |
| RAG and Knowledge Retrieval | Missing, irrelevant, outdated, or incorrectly retrieved information from knowledge sources. |
| AI Agent Behavior | Incorrect tool selection, unauthorized actions, unexpected workflow execution, or failure to follow instructions. |
| Consistency and Repeatability | Variations in responses for identical or similar inputs. |
| Performance and Scalability | Increased response time, resource consumption, or failures under load. |
| Governance and Compliance | Non-compliance with organizational AI policies, regulatory requirements, or responsible AI principles. |

### 5.2 Risk Assessment Guidelines

- Identify applicable AI-specific risks based on the AI solution and its intended functionality.
- Evaluate the likelihood, business impact, and severity of identified risks.
- Define appropriate testing controls, mitigation actions, and acceptance criteria.
- Include AI-specific risks in the overall project risk register when applicable.
- Prioritize high-impact risks such as data leakage, security vulnerabilities, misleading outputs, and unauthorized agent actions.
- Reassess risks when prompts, models, knowledge sources, configurations, or agent workflows change.

### 5.3 Reference

Refer to `references/ai-testing.md` for detailed AI testing considerations, risk-based testing approaches, validation scenarios, and AI-specific quality checks.

### 5.4 Applicability

This section is applicable only when AI/ML functionality is included in the project scope. For non-AI projects, these considerations can be excluded.

## 6. Risk Mitigation Guidelines

### 6.1 Requirement Risks

- [ ] Review requirements before test design.
- [ ] Identify missing acceptance criteria.
- [ ] Maintain a clarification log.
- [ ] Obtain business confirmation for ambiguous rules.
- [ ] Track requirement changes.

### 6.2 Technical Risks

- [ ] Review architecture and integration dependencies.
- [ ] Validate API contracts.
- [ ] Prioritize critical business workflows.
- [ ] Include error and recovery scenarios where specified.

### 6.3 Environment Risks

- [ ] Confirm environment readiness before execution.
- [ ] Validate access and connectivity.
- [ ] Track environment issues separately.
- [ ] Agree on escalation and fallback arrangements.

### 6.4 Test Data Risks

- [ ] Identify data requirements early.
- [ ] Prepare positive, negative, and boundary data.
- [ ] Validate data availability and permissions.
- [ ] Follow approved masking and privacy practices.

### 6.5 Execution Risks

- [ ] Prioritize high-risk functionality.
- [ ] Track daily progress.
- [ ] Escalate blockers promptly.
- [ ] Reserve time for defect retesting and regression.

### 6.6 AI and LLM Risks

- [ ] Use approved evaluation datasets.
- [ ] Validate response grounding and factual accuracy.
- [ ] Test unsafe and adversarial inputs.
- [ ] Assess response consistency against agreed acceptance criteria.
- [ ] Record model, prompt, and configuration versions.
- [ ] Do not rely only on exact text matching when semantic evaluation is required.

## 7. Risk-Based Testing Prioritization

Prioritize testing based on:

- Business criticality
- Probability of failure
- Impact of failure
- Complexity of implementation
- Frequency of usage
- Integration dependencies
- History of defects or changes
- Data sensitivity and security impact

Suggested priority:

| Priority | Testing Focus |
|---|---|
| P0 | Critical business flows, severe security or data risks |
| P1 | High-impact features and key integrations |
| P2 | Standard functional scenarios |
| P3 | Low-impact or lower-frequency scenarios |

> The priority labels should align with the project's approved conventions.

## 8. Risk Review and Monitoring

Review risks:

- [ ] During requirement analysis
- [ ] During test planning
- [ ] Before test execution
- [ ] During execution and defect triage
- [ ] Before release sign-off

Update the register whenever likelihood, impact, mitigation, ownership, or status changes.

## 9. Risk Closure

A risk can be closed when:

- [ ] The risk no longer exists.
- [ ] The mitigation has been implemented and verified.
- [ ] The relevant stakeholder accepts the residual risk.
- [ ] The risk is no longer applicable.

Document the reason for closure and any remaining exposure.

## 10. Mandatory Rules

- Every High or Critical risk must have an owner.
- Every significant risk must have a mitigation or documented acceptance.
- Do not hide unresolved risks in the Test Plan.
- Do not reduce risk scores without supporting evidence.
- Distinguish project risks from defects and issues.
- Escalate release-critical risks to the appropriate stakeholders.
