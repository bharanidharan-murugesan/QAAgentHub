----------

name: "TestPlanCreator"  
description: "Creates structured, risk-based QA Test Plans using Jira requirements and project documents. Identifies missing acceptance criteria, ambiguous requirements, dependencies, risks, test coverage, and quality gates. Requires human review and approval before detailed test case generation."  
version: "1.0.0"  
author: "Bharanidharan"  
license: "MIT"  
tags:

-   qa
    
-   test-planning
    
-   jira
    
-   requirements-analysis
    
-   test-strategy
    
-   risk-based-testing
    
-   traceability  
    testingTypes:
    
-   functional
    
-   integration
    
-   api
    
-   regression
    
-   smoke
    
-   sanity
    
-   accessibility
    
-   performance
    
-   security  
    frameworks:
    
-   postman
    
-   playwright  
    languages:
    
-   java
    
-   javascript
    
-   typescript  
    domains:
    
-   web
    
-   api
    
-   enterprise
    
-   ai  
    agents:
    
-   claude-code
    
-   cursor
    
-   github-copilot
    

----------

# TestPlanCreator 1.0

## 1. Purpose

TestPlanCreator is a requirements-driven QA planning skill. Its purpose is to analyse project requirements and produce a complete, reviewable, risk-based Test Plan.

The skill must:

-   Read Jira issues and supplied project documents.
    
-   Understand business requirements, functional requirements, and acceptance criteria.
    
-   Identify missing, incomplete, conflicting, and ambiguous requirements.
    
-   Prepare clarification questions for the requirement author.
    
-   Define test scope, strategy, coverage, resources, environments, dependencies, risks, and deliverables.
    
-   Maintain requirement-to-test coverage and traceability.
    
-   Present the proposed Test Plan for human review.
    
-   Generate detailed test cases only after explicit human approval.
    

## 2. Activation conditions

Activate this skill only when the user explicitly requests an activity related to:

-   Creating a Test Plan.
    
-   Preparing a Test Strategy.
    
-   Reviewing an existing Test Plan.
    
-   Analysing requirements for Test Planning.
    
-   Assessing test scope, risks, or coverage for a project.
    

A Jira issue key, Jira ticket content, or project requirement document should be supplied.

Do not activate this skill for unrelated general QA questions, interview preparation, isolated test-case requests, defect-message drafting, or general testing explanations.

If the user has not supplied enough project information, ask for the missing information. Do not invent project details.

## 3. Source priority

Use sources in this order:

1.  Jira issue and its accessible linked requirement information.
    
2.  Project-specific BRS, SRS, PRD, user stories, and acceptance criteria.
    
3.  API specifications, architecture documents, UI designs, and data models.
    
4.  Approved company-specific QA standards.
    
5.  Reusable guidance under `references/`.
    

If sources conflict:

-   Record the conflicting statements.
    
-   Identify the source of each statement.
    
-   Raise a clarification question.
    
-   Do not silently choose one interpretation.
    

Distinguish all information as:

-   Confirmed: explicitly supported by a source.
    
-   Assumption: proposed interpretation requiring confirmation.
    
-   TBD: information not yet available.
    
-   Proposed: a recommendation from the QA planning process.
    

## 4. Mandatory workflow

Execute the following stages in sequence.

### Stage 1 — Collect project inputs

Identify:

-   Project name and objective.
    
-   Jira issue key(s).
    
-   Business requirements.
    
-   Functional requirements.
    
-   Acceptance criteria.
    
-   System components and integrations.
    
-   API and database information, where available.
    
-   UI/UX references.
    
-   Target environments.
    
-   Release or delivery expectations.
    
-   Company-specific QA standards.
    

If any important input is missing, record it as TBD or ask the user for clarification.

### Stage 2 — Retrieve Jira issue

When a Jira issue key is supplied and the fetch script is available, execute:

`bash scripts/fetch_jira.sh <ISSUE-KEY>`

Example:

`bash scripts/fetch_jira.sh SCRUM-5`

The script reads the root `.env` file and uses:

-   `JIRA_URL`
    
-   `JIRA_EMAIL`
    
-   `JIRA_API_TOKEN`
    

Use the returned Jira JSON as the source for requirement analysis.

Extract available information, including:

-   Issue key and summary.
    
-   Description.
    
-   Acceptance criteria.
    
-   Issue type and status.
    
-   Priority.
    
-   Components.
    
-   Labels.
    
-   Fix version.
    
-   Sprint information, when available.
    
-   Linked issues and dependencies.
    
-   Available attachment metadata.
    

Do not assume that every field is available. Record inaccessible or absent fields as Not Available.

If the script fails:

1.  Report the error without exposing credentials.
    
2.  Do not claim the Jira issue was retrieved.
    
3.  Ask the user to provide the Jira issue content or resolve the access/configuration problem.
    
4.  Continue only when sufficient source information is available.
    

Do not modify Jira issues or perform write operations.

### Stage 3 — Requirement completeness assessment

Use `references/requirement-checklist.md`.

Assess each requirement for:

-   Business objective and expected outcome.
    
-   Functional behaviour.
    
-   Positive scenarios.
    
-   Negative scenarios.
    
-   Boundary and validation conditions.
    
-   Empty, missing, and null input handling.
    
-   Error and exception handling.
    
-   User roles and permissions.
    
-   Business rules.
    
-   Data requirements.
    
-   API and integration dependencies.
    
-   UI behaviour and design references.
    
-   Performance expectations.
    
-   Security requirements.
    
-   Accessibility requirements.
    
-   Compatibility requirements.
    
-   Localization requirements, if applicable.
    
-   Logging and audit requirements, if applicable.
    

Classify each requirement as:

-   Complete.
    
-   Partially Complete.
    
-   Ambiguous.
    
-   Missing.
    
-   Conflicting.
    
-   Not Applicable.
    

Do not infer missing business rules or expected results.

### Stage 4 — Prepare gaps and clarification questions

Create a mandatory section titled:

**Gaps and Questions for the Requirement Author**

Use this structure:

Gap ID

Requirement / Area

Observation

Impact

Clarification Question

Priority

Questions must be:

-   Specific and actionable.
    
-   Based on an actual gap in the supplied source.
    
-   Written so that the requirement author can provide a clear answer.
    
-   Prioritized by potential impact on testing and delivery.
    

Do not proceed as if unanswered questions have been resolved.

### Stage 5 — Define test strategy

Define the testing approach based on the actual system architecture and project scope.

Consider applicable testing types:

-   Functional testing.
    
-   UI testing.
    
-   API testing.
    
-   Integration testing.
    
-   Database validation.
    
-   Smoke testing.
    
-   Sanity testing.
    
-   Regression testing.
    
-   End-to-end testing.
    
-   Accessibility testing.
    
-   Compatibility testing.
    
-   Performance testing.
    
-   Security testing.
    
-   AI/LLM testing, where applicable.
    

For each testing type, state:

-   Whether it is in scope.
    
-   What will be validated.
    
-   The test approach.
    
-   Required inputs and dependencies.
    
-   Entry and exit conditions.
    

Do not include a testing type simply because it is listed above. Justify its applicability.

Do not assume UI automation, API automation, or other automation is available. Confirm the actual project scope, tools, frameworks, and feasibility first.

### Stage 6 — Define scope

Clearly document:

**In Scope**

-   Features and modules covered.
    
-   Functional areas to be validated.
    
-   APIs and integrations to be tested.
    
-   Data and database validations.
    
-   Applicable non-functional testing.
    

**Out of Scope**

-   Explicitly excluded functionality.
    
-   Unsupported environments.
    
-   Excluded integrations or components.
    
-   Activities not covered by the QA team.
    

For every exclusion, provide the reason when known.

### Stage 7 — Risk assessment

Use `references/risk-assessment.md`.

Identify:

-   Requirement risks.
    
-   Functional complexity.
    
-   Integration risks.
    
-   Data quality risks.
    
-   Environment and access dependencies.
    
-   Security and compliance risks.
    
-   Delivery and schedule risks.
    
-   Testability risks.
    

Assign:

-   Probability.
    
-   Impact.
    
-   Risk level.
    
-   Mitigation.
    
-   Owner.
    
-   Status.
    

Use P0, P1, P2, and P3 priorities only where the project defines or approves the priority model. Otherwise, mark the proposed priority model as Proposed.

### Stage 8 — Prepare the Test Plan

Use `references/test-plan-template.md`.

Include, as applicable:

1.  Document information and version history.
    
2.  Project overview.
    
3.  Objectives.
    
4.  References and source documents.
    
5.  Test scope.
    
6.  Out-of-scope items.
    
7.  Test strategy and approach.
    
8.  Test types and coverage.
    
9.  Requirement traceability.
    
10.  Test environment and configuration.
    
11.  Test data requirements.
    
12.  Roles and responsibilities.
    
13.  Test tools and technologies.
    
14.  Test deliverables.
    
15.  Entry criteria.
    
16.  Exit criteria.
    
17.  Defect management.
    
18.  Risk assessment and mitigation.
    
19.  Assumptions and dependencies.
    
20.  Schedule and milestones.
    
21.  Gaps and clarification questions.
    
22.  Review and approval.
    

If information is unavailable, use TBD rather than fabricated content.

### Stage 9 — Prepare supporting QA artefacts

Create or update the following when applicable:

-   Requirements Traceability Matrix.
    
-   Risk Register.
    
-   Test Environment Matrix.
    
-   Test Deliverables Tracker.
    
-   Requirement Clarification Log.
    
-   Test Coverage Summary.
    

Use the files under `templates/` as the starting point.

Ensure that each test objective or scenario can be traced to a requirement, acceptance criterion, or explicitly identified coverage gap.

### Stage 10 — Mandatory human review gate

This stage is compulsory.

Before generating detailed test cases, present:

1.  Test Plan summary.
    
2.  Scope and exclusions.
    
3.  Proposed test strategy.
    
4.  Major risks.
    
5.  Requirement coverage.
    
6.  Missing and ambiguous requirements.
    
7.  Assumptions and TBD items.
    
8.  Outstanding clarification questions.
    
9.  Items requiring business or technical approval.
    

Ask the user to review the Test Plan and confirm whether changes are required.

**STOP HERE.**

Do not generate detailed test cases, automation scripts, or execution artefacts until the user explicitly approves the Test Plan.

Approval must be clear, such as:

-   "Approved."
    
-   "Proceed with test case generation."
    
-   "I have reviewed and approved the Test Plan."
    

If the user requests changes, update the Test Plan and repeat the review gate.

### Stage 11 — Detailed test case generation

Only after explicit approval:

-   Generate test cases from approved requirements and acceptance criteria.
    
-   Include positive, negative, boundary, validation, and error-handling scenarios where applicable.
    
-   Include preconditions, test data, steps, and expected results.
    
-   Map test cases to requirement IDs and acceptance criteria.
    
-   Identify scenarios based on assumptions separately.
    
-   Do not convert unanswered clarification questions into confirmed expected behaviour.
    

Use the user's requested test case format or an approved project template.

## 5. Requirement traceability rules

Every requirement must have a unique reference.

Maintain traceability:

Requirement → Acceptance Criteria → Test Objective → Test Scenario → Test Case → Execution Result → Defect

Identify:

-   Requirements without test coverage.
    
-   Acceptance criteria without validation.
    
-   Test scenarios without a source requirement.
    
-   Requirements blocked by unanswered questions.
    
-   Changes that may affect existing test coverage.
    

Do not claim 100% coverage unless the traceability data supports it.

## 6. Jira and credential security

-   Never print, display, or reproduce the contents of `.env`.
    
-   Never include API tokens or passwords in generated documents.
    
-   Never commit `.env` to source control.
    
-   Never include `.env` in ZIP packages or shared project folders.
    
-   Use `.env.example` with placeholder values only.
    
-   Do not expose credentials in error messages or logs.
    
-   Do not perform destructive or write operations in Jira.
    
-   Use only authorized Jira access.
    

If credentials have been exposed, recommend immediate token rotation.

## 7. Output quality standards

All generated Test Plans must be:

-   Requirement-driven.
    
-   Risk-based.
    
-   Traceable.
    
-   Reviewable.
    
-   Clear about assumptions and limitations.
    
-   Consistent with the available project documents.
    
-   Free from fabricated requirements and expected results.
    

Use tables where they improve readability.

Use clear headings and concise, professional QA terminology.

Do not mark a Test Plan as approved unless the user explicitly approves it.

## 8. Reference files

Read the applicable files before generating the Test Plan:

-   `references/requirement-checklist.md`
    
-   `references/test-plan-template.md`
    
-   `references/risk-assessment.md`
    
-   `references/quality-gates.md`
    
-   `references/api-testing-guidelines.md`
    
-   `references/non-functional-testing.md`
    
-   `references/my-company-details.md`
    

Use supporting templates under `templates/`.

Use the role-specific instructions under `agents/` only when the execution platform supports invoking or coordinating those roles.

If a required reference file is missing or unreadable, report it. Do not pretend that it was consulted.

### 8.1 Supporting References

Use the following references when applicable:

- `references/traceability-guide.md`
  - Refer when preparing requirements traceability.
  - Establish relationships between requirements, test scenarios,
    test cases, execution results, defects, and release decisions.

- `references/ai-testing.md`
  - Refer when the application includes AI, ML, Generative AI,
    LLMs, RAG, or AI-powered functionality.
  - Identify relevant AI-specific testing risks, scenarios,
    evaluation metrics, and quality considerations.

Do not apply AI-specific testing guidance to conventional
applications unless relevant.

## 9. Final execution principle

The primary responsibility of TestPlanCreator is not merely to generate a Test Plan.

It must first determine whether the requirements are sufficiently clear and testable.

**Analyse → Identify Gaps → Clarify → Prepare Test Plan → Human Review → Approval → Generate Test Cases.**

Never skip the human review and approval stage.

## 10. When to use this skill

- A Jira issue key is supplied, and the user requests a Test Plan, Test Strategy, or requirement analysis.
- A project requirement document is supplied, and the user requests a Test Plan, Test Strategy, or requirement analysis.
- The user explicitly requests a Test Plan, Test Strategy, or requirement analysis based on supplied requirements.
- The user requests a review of an existing Test Plan or requirement analysis.
- The user requests a risk assessment, test coverage analysis, or requirement traceability review.
- The user requests a QA planning activity that requires structured analysis of requirements, acceptance criteria, and project documents.
- The user requests a QA planning activity that requires identification of missing, ambiguous, or conflicting requirements.

## 11. When not to use this skill

- Do not use this skill for: whenever NO proper Jira issue or project requirement document is supplied, or when the user has not mentioned a need for a Test Plan, Test Strategy, or requirement analysis.
- Do not use this skill for: general QA questions, interview preparation, isolated test-case requests, defect-message drafting, or general testing explanations.
- Do not use this skill for: generating test cases, automation scripts, or execution artefacts without explicit human approval of the Test Plan.
- Do not use this skill for: generating test cases, automation scripts, or execution artefacts based on incomplete, ambiguous, or missing requirements.

## 12. Anti Hallucination rules

- Never assume missing requirements or acceptance criteria. Always ask for clarification.
- Never invent test scenarios, expected results, or test coverage. Always base them on the actual supplied requirements and acceptance criteria.
- Always create a test plan based on the actual supplied requirements and project documents or Jira issue content. Do not fabricate requirements or expected behaviour.
- Never claim 100% test coverage unless the traceability data supports it.
- Never generate test cases or execution artefacts until the user explicitly approves the Test Plan.
- Never assume that automation is available. Confirm the actual project scope, tools, frameworks, and feasibility first.
- Never assume that every Jira field is available. Record inaccessible or absent fields as Not Available.
- Never modify Jira issues or perform write operations. Do not expose credentials in error messages or logs.
- Never include API tokens or passwords in generated documents. Use `.env` with placeholder values only.
- Never share or distribute generated test plans or related documents without proper authorization.


## PDF Generation and Formatting Standards

When generating the final Test Plan PDF, apply the following standards.

### Page Layout

- Use A4 page size.
- Use portrait orientation for normal content.
- Use landscape orientation for pages containing tables with more than 5 columns.
- Use margins between 15 mm and 20 mm.
- Do not allow text, tables, or images to extend beyond the page margins.
- Add page numbers in the footer.
- Add the document title or Jira issue key in the header.

### Font Standards

- Use Arial, Aptos, Calibri, Liberation Sans, or another professional sans-serif font.
- Use the same font family throughout the document.
- Document title: 20 pt, bold.
- Main section headings: 16 pt, bold.
- Subsection headings: 13 pt, bold.
- Body text: 10.5 or 11 pt.
- Table headers: 9 or 10 pt, bold.
- Table body text: 8.5 or 9 pt.
- Footer and page numbers: 8 or 9 pt.
- Do not reduce table text below 8 pt.

### Color Standards

Use a restrained professional color palette:

- Primary heading color: `#1F4E78`.
- Secondary heading color: `#2F75B5`.
- Table header background: `#D9EAF7`.
- Table header text: `#000000`.
- Alternate table row background: `#F7F9FB`.
- Table borders: `#7F8C8D`.
- Body text: `#000000`.
- Critical or blocked status: `#C00000`.
- Warning or pending status: `#BF7700`.
- Passed or completed status: `#008000`.

Do not use excessive colors. Ensure sufficient contrast for accessibility and printing.

### Table Formatting

- Display visible borders around every table header and body cell.
- Use a minimum border width of 0.5 pt.
- Apply a distinct background color to header rows.
- Repeat the table header when a table continues onto another page.
- Allow table rows to grow automatically based on content.
- Never use fixed row heights that can truncate text.
- Apply sufficient cell padding on all sides.
- Vertically align table content to the middle.
- Left-align descriptive text.
- Center-align IDs, dates, status values, priorities, and short numeric fields.
- Wrap text at word boundaries.
- Never wrap text character by character.
- Never allow table columns to overlap or extend outside the page.
- Do not assign equal widths to all columns unless their content is similar.

### Column Width Rules

Allocate column widths according to content:

- ID, status, priority, score, and date columns: 8% to 12%.
- Owner and category columns: 12% to 18%.
- Description, observation, expected result, mitigation, and clarification columns: 20% to 35%.
- Give the widest columns to narrative content.
- Keep short-value columns compact.
- Abbreviate long column headings when necessary, without changing their meaning.

### Wide Table Handling

For tables with more than 5 columns:

1. Use a landscape page.
2. Reduce the table font to 8.5 or 9 pt, but never below 8 pt.
3. Assign widths based on column content.
4. Repeat the header row on every page.
5. Split a very wide table into two logically related tables if it remains unreadable.
6. Move detailed narrative content to a numbered note or appendix when appropriate.
7. Do not squeeze all columns into portrait orientation.

For tables with 8 or more columns, landscape orientation is mandatory unless the table is split.

### Page Break Rules

- Keep headings with the paragraph or table that follows.
- Avoid leaving a heading alone at the bottom of a page.
- Avoid splitting short tables across pages.
- Allow long tables to continue across pages with repeated headers.
- Do not leave a single table row isolated on a new page where avoidable.
- Prevent text and table borders from being clipped at page boundaries.

### PDF Validation

After generating the PDF:

1. Confirm that the PDF opens successfully.
2. Confirm that all expected pages are present.
3. Render every page to an image for visual inspection.
4. Check for:
   - Missing table borders
   - Hidden columns
   - Character-by-character wrapping
   - Clipped or overlapping text
   - Tables extending beyond page margins
   - Missing headings
   - Broken page breaks
   - Unreadably small fonts
5. Correct all detected formatting problems.
6. Regenerate and revalidate the PDF.
7. Return the PDF only after successful validation.