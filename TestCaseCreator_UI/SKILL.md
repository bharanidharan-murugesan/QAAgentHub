---
name: test-case-creator-ui
description: generate evidence-grounded qa test-case excel workbooks for web and desktop user interfaces. use when a user supplies ui requirements, wireframes, screenshots, mockups, prototypes, reference documents, source spreadsheets, jira issues, a figma export, or a sample qa workbook and asks to create, compare, review, or validate ui test cases. produce an xlsx repository with ui test steps, expected results, execution dashboard, traceability, execution tracking, defect reporting, and responsive or accessibility coverage.
---
# UI Test Case Generator

Create practical, execution-ready QA workbooks for web and desktop user interfaces. Treat supplied files as authoritative evidence. Never invent undocumented screens, controls, labels, workflows, permissions, values, owners, dates, or expected behavior.

## Required workflow

1. **Acquire Jira issue evidence when requested**
   - Use `scripts/fetch-jira.sh <issue-key>` when a Jira issue key is supplied or Jira issue JSON is needed as source evidence.
   - The script is at `TestCaseCreator_UI\scripts\fetch-jira.sh`.
   - It loads Jira credentials and URL from `TestCaseCreator_UI\.env` and requires `JIRA_API_TOKEN`, `JIRA_EMAIL`, and `JIRA_URL`.
   - Run the script once per issue key and treat its returned JSON as source evidence:
     ```bash
     bash "TestCaseCreator_UI/scripts/fetch-jira.sh" "<issue-key>"
     ```
   - Do not expose or repeat credentials in prompts, reports, workbook comments, or generated artifacts.
   - If configuration or authentication is unavailable, label the issue evidence as unavailable and do not infer requirements or acceptance criteria.

2. **Inventory attachments**
   - Classify every attachment as a target requirement, wireframe/mockup, UI specification, governing/reference document, prior output/golden baseline, or sample workbook.
   - Identify application role, page/screen, component, viewport, device, browser, platform, locale, user role, and data state.
   - When files appear similar, compare filename/version, screen names, labels, states, navigation, fields, and workbook structure before deciding equivalence.

3. **Analyze all sources**
   - For Excel, inspect every worksheet, including hidden sheets and populated hidden rows/columns. Capture purpose, fields, validations, dependencies, totals, and source relationships.
   - For DOCX/PDF/PPTX, extract requirements, user roles, workflow states, navigation, validation rules, labels, constraints, permissions, messages, and explicit non-capabilities.
   - For screenshots, wireframes, mockups, Figma exports, and prototypes, identify visible controls, layout, states, data, error messages, navigation, and differences between versions.
   - Reconcile text requirements with visual evidence. Record conflicts rather than selecting a behavior without evidence.

4. **Establish source hierarchy and UI scope**
   - Assign stable requirement IDs (`R01`, `R02`, ...).
   - Separate documented UI behavior from interpretation or assumption.
   - Separate target evidence from reference criteria.
   - Identify shared components, navigation paths, roles, session states, and cross-page dependencies.
   - Record missing screens, states, viewport details, accessibility criteria, browser support, and test data as gaps.

5. **Decompose requirements into atomic behaviors**
   - Build a requirement-to-scenario matrix using actor, role, screen, component, action, input, trigger, state, navigation, output, error state, evidence, and constraint.
   - Split combined requirements into focused cases for field behavior, action behavior, navigation, validation, and result presentation.
   - Do not represent separate controls or states with one summary test.

6. **Generate focused executable test cases**
   - Cover applicable categories: functional, UI layout, navigation, positive, negative, boundary, validation, data, state, session, role/authorization, workflow, integration, accessibility, usability, compatibility, responsive, internationalization, localization, security, privacy, recovery, repeatability, regression, and defect verification.
   - Write precise preconditions, test data, numbered steps, expected results, and evidence points.
   - Include exact screen name, component, and route/page where available.
   - Use measurable expected results instead of subjective phrases such as "looks correct" or "works well."
   - Verify content, enabled/disabled states, visibility, labels, tooltips, placeholders, focus, keyboard behavior, sorting, filtering, pagination, dialogs, toasts, and loading/empty/error/success states when supported by evidence.
   - Do not assume a browser, device, viewport, locale, or value limit without source evidence.

7. **Deduplicate without losing coverage**
   - Merge cases only when they exercise the same user role, screen/control, input, action, state, and evidence point.
   - Keep separate cases for distinct controls, validation types, roles, navigation paths, failure modes, viewport behavior, or accessibility requirements.
   - Preserve requirement and evidence traceability after deduplication.

8. **Create and validate the Excel workbook**
   - Use the sample workbook layout when supplied.
   - Follow `references/workbook-layout.md` for workbook sheets and repository columns.
   - Follow `references/dashboard-spec.md` for dashboard formulas, status counts, styling, and chart behavior.
   - Use `references/qa-coverage.md` as the UI coverage checklist.
   - Use `assets/test-case-dashboard-template.xlsx` as the base dashboard template when no sample workbook is supplied.
   - Use `template/` for reusable UI test-case templates when available.
   - Create a new output file unless the user explicitly requests an update.
   - Preserve core sheet names, column order, status values, formatting, dropdowns, formulas, and dashboard behavior.
   - Validate tables, filters, formulas, dropdowns, chart sources, traceability, and artifact integrity.

## Minimum coverage rule

For each documented UI requirement, use this decomposition unless evidence makes an item inapplicable:

- one primary positive/end-to-end case;
- one case for each distinct field, control, or business object;
- one case for each documented trigger or user action;
- one navigation/handoff case where page or component transitions are documented;
- one negative or failure-observation case;
- one blocked/not-assessable case for missing access, environment, source, design state, or evidence;
- one evidence/traceability case;
- one boundary case only when a supported limit or boundary is evidenced;
- one authorization/role case when permissions or prohibited actions are documented;
- one layout/responsive case when supported viewports or devices are identified;
- one accessibility case where a standard or WCAG requirement is supplied;
- one output-validation case for every mandatory message, record, export, or UI artifact.

For a form containing five fields and two user roles, normally generate at least 8–12 focused cases. For a multi-page workflow with validation and role requirements, normally generate 20–35 focused cases.

If fewer than five cases are generated, stop and perform a second-pass decomposition review. A one-case workbook is allowed only when the requirement is genuinely atomic and the workbook explains why.

## Evidence and assessment rules

- Use exact identifiers for cross-sheet matching where authoritative IDs exist.
- Distinguish facts, calculations, interpretations, hypotheses, missing evidence, design gaps, and human validation required.
- Distinguish missing evidence from a demonstrated UI deficiency.
- Treat status labels such as Complete or Approved as labels, not proof of implementation.
- Never invent owners, dates, approvals, expected totals, default values, browser support, breakpoints, or acceptance thresholds.
- Label possible causes as hypotheses unless directly evidenced.
- Assess design provisions separately from implementation or production-test evidence.
- Record unavailable or unconfirmed criteria explicitly.

## UI test categories

Include only applicable categories:

- **Functional:** actions, calculations, selections, submission, and workflow results.
- **Navigation:** menus, links, breadcrumbs, back/forward behavior, routes, and redirects.
- **Layout:** alignment, spacing, overflow, clipping, overlap, sticky controls, and element visibility.
- **Validation:** required fields, formats, ranges, dependent fields, messages, and submission blocking.
- **State:** loading, empty, disabled, selected, expanded, collapsed, success, warning, and error states.
- **Data:** input types, special characters, leading/trailing spaces, null/optional values, and large data sets.
- **Responsive:** supported desktop, tablet, and mobile viewports and orientation changes.
- **Accessibility:** keyboard access, focus order, focus visibility, labels, contrast, semantics, and screen-reader text when criteria are supplied.
- **Compatibility:** supported browsers, operating systems, and assistive technologies.
- **Authorization:** role access, hidden or disabled controls, direct navigation, session expiry, and prohibited actions.
- **Integration:** API-derived data, downstream confirmation, notifications, and third-party UI boundaries.
- **Regression:** unchanged behavior, baseline states, backward navigation, and prior defect coverage.

## UI Repository fields

Preserve the user's sample order when available. Otherwise use:

1. Test Case ID
2. Priority
3. Category
4. Test Name
5. Screen / Page
6. Precondition
7. Test Data
8. Test Steps
9. Expected Result / Pass Criteria
10. Failure Severity
11. Execution Status
12. Actual Result
13. Defect ID
14. Tester
15. Execution Date
16. Browser / Device
17. Viewport / Resolution
18. User Role
19. Test Type
20. Requirement IDs
21. Comments

Initialize status as `Not Run`.

Dropdown values:
- Priority: `P0`, `P1`, `P2`
- Severity: `Critical`, `High`, `Medium`, `Low`
- Status: `Pass`, `Fail`, `Blocked`, `Retest`, `Not Run`
- Category: `Functional`, `Navigation`, `Layout`, `Validation`, `Data`, `State`, `Responsive`, `Accessibility`, `Compatibility`, `Authorization`, `Integration`, `Recovery`, `Regression`
- Test Type: `Positive`, `Negative`, `Boundary`, `E2E`, `Accessibility`, `Responsive`, `Security`, `Regression`, `Not Assessable`

## Mandatory execution dashboard

Always create an `Execution Dashboard` immediately after `Read Me`.

Include:
- Total Tests
- P0 Tests
- P1 Tests
- P2 Tests when used
- Passed
- Failed
- Blocked
- Retest
- Not Run
- Pass Rate
- Status table for Pass, Fail, Blocked, Retest, and Not Run
- Doughnut chart titled `Execution Status`

Use formula-driven counts linked to the `UITestRepository` Excel table in the `UI Test Repository` sheet. Pass Rate must be `Passed / (Passed + Failed)` and return 0 when no cases have been executed. Never hard-code dashboard values or show 100% when all cases are Not Run.

## Default workbook sheets

- `Read Me`
- `Execution Dashboard`
- `UI Test Repository`
- `Input Workbook Context`
- `Workbook Comparison` when multiple UI versions exist
- `Requirements Traceability`
- `UI Execution Guidance`
- `Defect Template`
- `Accessibility Coverage` when accessibility criteria are supplied
- `Requested Scenario Coverage` when mandatory scenarios are supplied
- hidden `Lists` sheet

## Mandatory workbook checks

- Every supplied source was analyzed.
- Active-source baselines and UI versions are identified.
- Every requirement has test coverage.
- Every non-atomic requirement has multiple focused cases.
- Explicit UI constraints and prohibited actions have tests.
- Second-pass decomposition was performed when fewer than five cases were generated.
- Duplicate cases were removed without collapsing distinct coverage.
- UI Test Repository table and validation ranges include every row.
- Dashboard totals equal repository rows.
- Priority counts reconcile to Total Tests.
- Status counts reconcile to Total Tests.
- Chart sources include all five statuses.
- Requirement-to-test traceability is complete.
- Cross-sheet values and dropdowns remain consistent.
- The XLSX opens and validates successfully.

## Response behavior

Deliver the completed `.xlsx` and summarize:
- test count;
- UI categories covered;
- screens/pages and workflows included;
- source/version findings;
- responsive and accessibility coverage;
- explicit requirement coverage;
- deduplication decisions;
- dashboard status;
- validation result.

## When to use this skill

- A Jira issue, project requirement, UI specification, wireframe, mockup, prototype, or screenshot set is supplied and UI test cases are requested.
- The user asks to create, review, expand, deduplicate, or update UI test cases.
- The user requests UI requirement traceability or UI test coverage analysis.
- The user requests a UI-focused regression, accessibility, responsive, or end-to-end test repository.

## When not to use this skill

- Do not use this skill for agent prompt testing or agent-workflow test generation.
- Do not use this skill for API-only testing when no UI behavior is in scope.
- Do not use this skill for isolated interview questions or general testing explanations.
- Do not use this skill when no usable UI requirement, design, screenshot, or other supplied evidence exists and the missing behavior cannot be resolved.

## Anti-hallucination rules

- Never assume missing requirements or acceptance criteria.
- Never invent screens, controls, labels, workflows, default values, viewport limits, browser support, roles, or expected results.
- Always base test cases on supplied requirements, designs, screenshots, Jira evidence, or other authoritative sources.
- Ask for clarification when conflicting or insufficient evidence prevents a measurable expected result.
- Never claim 100% UI coverage unless the traceability data supports it.
- Never include credentials or secrets in generated documents.
- Never modify Jira issues or perform write operations.
