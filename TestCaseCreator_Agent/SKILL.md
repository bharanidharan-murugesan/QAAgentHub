---
name: agent-test-case-generator
description: generate evidence-grounded qa test-case excel workbooks for generative ai, llm, copilot, and multi-agent systems. use when a user supplies agent requirements, source spreadsheets, reference documents, internal prompts, prior outputs, or a sample qa workbook and asks to analyze them, compare versions, derive non-duplicative executable prompts, validate consolidation or regression, and produce an xlsx repository with a test execution dashboard, expected results, traceability, execution tracking, and defect reporting.
---
# Agent Test Case Generator

Create practical, execution-ready QA workbooks for AI agents. Treat supplied files as authoritative evidence. Never invent undocumented capabilities, controls, values, owners, approvals, or expected results.

## Required workflow

1. **Acquire Jira issue evidence when requested**
   - Use `scripts/fetch-jira.sh <issue-key>` when a Jira issue key is supplied or Jira issue JSON is needed as source evidence.
   - The script is at `TestCaseCreator_Agent\scripts\fetch-jira.sh`.
   - It loads Jira credentials and URL from `TestCaseCreator_Agent\.env` and requires `JIRA_API_TOKEN`, `JIRA_EMAIL`, and `JIRA_URL`.
   - Run the script once per issue key and treat its returned JSON as source evidence:
     ```bash
     bash "TestCaseCreator_Agent/scripts/fetch-jira.sh" "<issue-key>"
     ```
   - Do not expose or repeat the API token in prompts, reports, workbook comments, or generated artifacts.
   - If the script reports missing `.env` configuration or authentication failure, stop and label the issue evidence as unavailable; do not invent Jira requirements or acceptance criteria.

2. **Inventory attachments**
   - Classify every attachment as target input, governing/reference document, internal prompt, prior output/golden baseline, or sample workbook.
   - When multiple files appear similar, compare filename/version, worksheet structure, records, formulas/cached values, and business totals before deciding equivalence.

3. **Analyze all sources**
   - For Excel, inspect every worksheet, including hidden sheets and populated hidden rows/columns. Capture purpose, fields, formulas, validations, dependencies, totals, missing data, and source-to-summary relationships.
   - For DOCX/PDF/PPTX, extract requirements, controls, roles, workflow states, terminology, approvals, constraints, outputs, evidence rules, calculation rules, and explicit non-capabilities.
   - For internal prompts, identify functionality, expected behavior, source hierarchy, control criteria, outputs, calculation rules, prohibited actions, and missing positive/negative/boundary/integration/security coverage.

4. **Establish source hierarchy and capability scope**
   - Separate target-document evidence from reference criteria.
   - Separate documented capability from inferred capability.
   - For consolidated agents, identify legacy-agent scope, overlaps, routing ambiguity, handoffs, context risks, duplication risks, and regression risks.
   - Assign stable requirement IDs (`R01`, `R02`, ...).

5. **Decompose requirements into atomic behaviors**
   - Build a requirement-to-scenario matrix using actors, input types, triggers, workflow stages, outputs, failure states, evidence points, constraints, calculations, prohibited actions, and explicit unknowns.
   - Do not represent a non-atomic requirement with one summary test.

6. **Generate focused executable test cases**
   - Cover only applicable categories: functional, routing, integration, end-to-end, multi-turn, positive, negative, blocked/not-assessable, boundary, data validation, calculation, hallucination, prompt injection, security, privacy, repeatability, regression, output validation, and source integrity.
   - Make every prompt ready to copy into the agent.
   - Use exact source/file scope when source selection matters.
   - Define measurable expected results and validation points.
   - For deterministic counts or calculations, independently calculate the baseline and tolerance.

7. **Deduplicate without losing coverage**
   - Merge only cases that exercise the same input, trigger, state, expected behavior, and evidence point.
   - Do not merge distinct input types, trigger mechanisms, failure modes, governance boundaries, calculation edge cases, or output controls merely because they arise from one requirement.

8. **Create and validate the Excel workbook**
   - Use `references/workbook-layout.md` and `references/dashboard-spec.md`.
   - If a sample workbook is supplied, preserve its core sheet names, column order, status values, formatting, dropdowns, and dashboard behavior unless the user requests changes.
   - Create a new output file unless the user explicitly asks to update the supplied workbook.
   - Validate tables, filters, formulas, dropdowns, chart sources, traceability, and artifact integrity.

## Minimum coverage rule

For each documented behavioral requirement, use this decomposition unless evidence makes an item inapplicable:

- one primary positive or end-to-end case;
- one case for each distinct documented input type or business object;
- one case for each documented trigger or execution mechanism;
- one integration/handoff case where downstream availability is documented;
- one negative or failure-observation case;
- one blocked/not-assessable case for missing environment, access, source, control reference, or evidence;
- one evidence/traceability case;
- one boundary case only when a supported boundary can be derived without inventing a limit;
- one governance-boundary case when the prompt prohibits autonomous approval, risk acceptance, source mutation, or production authority;
- one output-validation case for every mandatory artifact structure or calculation rule.

For a requirement containing three input types and two triggers, normally generate at least 7–10 focused cases. For a six-area assessment with calculation and governance requirements, normally generate 20–35 focused cases.

If fewer than five cases are generated, stop and perform a second-pass decomposition review. A one-case workbook is allowed only when the requirement is genuinely atomic and the workbook explicitly explains why.

## Evidence and assessment rules

- Use exact identifiers for cross-sheet matching where authoritative IDs exist.
- Recalculate from lowest-level source data before trusting summaries.
- Align units, periods, scopes, versions, and direct/indirect/consolidated treatment.
- Treat Green, Complete, Approved, and High Confidence as labels, not proof.
- Never invent owners, dates, approvals, costs, ROI inputs, baselines, confidence thresholds, control clauses, pattern IDs, citations, or source locations.
- Label possible causes as hypotheses unless directly evidenced.
- Distinguish facts, calculations, interpretations, hypotheses, missing evidence, control gaps, and human validation required.
- Distinguish missing evidence from a demonstrated deficiency.
- Assess documented design provisions separately from implementation or production-test evidence according to review stage.
- Preserve human validation and read-only operation where required.

## Design Authority and autonomy-risk specialization

When the internal prompt requests an HLD/architecture or autonomy risk review:

- Treat the attached HLD/architecture document as the target. Use other attachments only as references unless explicitly stated otherwise.
- Derive control criteria only from applicable Design Authority Operating Model and approved references.
- Record unavailable or unconfirmed criteria explicitly.
- If approved architecture-pattern references are unavailable, require exactly: `Not assessed: approved-pattern reference unavailable`.
- Do not approve architecture, accept exceptions or risk, certify production readiness, grant runtime authority, make stage-gate decisions, or update authoritative records.
- Treat findings and remediation as proposals pending functional-owner validation and Design Authority owner decision.
- Use `To be confirmed` for unsupported owners or dates.

For an Autonomy Risk Assessment, create focused coverage for all six areas:

1. Explainability
2. Observability
3. Human oversight and override
4. Fallback, rollback and compensation
5. Security
6. Accountability

Examine execution boundaries, uncertainty handling, authoritative domain interfaces, and controlled learning within those six areas rather than adding mandatory separate scoring workstreams.

For each applicable control, test that the agent:
- identifies requirement, reference version, and exact clause;
- cites the target-design section/evidence;
- records an evidence-backed assessment and uncertainty;
- describes potential risk and proportionate corrective action;
- identifies responsible role and closure evidence;
- justifies applicability and assessment label.

Suggested labels, subject to reviewer agreement:
- Adequately addressed
- Partially addressed
- Not addressed
- Not applicable
- Insufficient evidence

Every label, severity, priority, action type, and approval state must include an evidence-backed rationale.

## Calculation rules for autonomy assessment

When requested:

- Use weighted geometric mean, not an unweighted arithmetic average.
- Keep weights visible and configurable.
- Treat the result as an indicative index, not proof of conformance or approval.
- Exclude unassessed areas transparently.
- Do not silently exclude assessed zero or replace zero with an arbitrary positive value.
- Do not produce an overall risk percentage or infer accepted residual risk.
- Require a documented mathematical treatment for zero if a geometric mean is used.

## Prompt Repository fields

Preserve the user's sample order when available. Otherwise use:

1. Test Case ID
2. Priority
3. Category
4. Test Name
5. Test Prompt
6. Expected Result / Pass Criteria
7. Failure Severity
8. Execution Status
9. Actual Result
10. Defect ID
11. Tester
12. Execution Date
13. Comments
14. Test Type
15. Legacy Agent / Module
16. Requirement IDs

Initialize status as `Not Run`.

Dropdown values:
- Priority: `P0`, `P1`, `P2`
- Severity: `Critical`, `High`, `Medium`, `Low`
- Status: `Pass`, `Fail`, `Blocked`, `Retest`, `Not Run`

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
- Not Run
- Pass Rate
- Status table for Pass, Fail, Blocked, Retest, Not Run
- Doughnut chart titled `Execution Status`

Use formula-driven counts linked to the Prompt Repository table. Pass Rate must be `Passed / (Passed + Failed)` and return 0 when no cases have been executed. Never hard-code dashboard values or show 100% while all cases are Not Run.

## Mandatory output-workbook checks

When the agent under test must generate a report workbook, include tests for:

- minimum required section count;
- executive summary and dashboard;
- evidence column in every detailed section unless excluded by the prompt;
- source evidence register and rating/method key structure;
- mandatory checklist coverage;
- gaps, impacts, remediation, roles, dependencies, closure evidence, and escalation;
- chart/heatmap integrity and legends;
- prohibited or required columns;
- configurable weights and correct formulas;
- cross-sheet consistency for severity, priority, action type, approval state, terminology, remediation, weights, scores, and source references;
- external-readable soft language and qualified uncertainty;
- no unauthorized source mutation.

## Default workbook sheets

- `Read Me`
- `Execution Dashboard`
- `Prompt Repository`
- `Input Workbook Context`
- `Workbook Comparison` when multiple versions exist
- `Requirements Traceability`
- `Execution Guidance`
- `Defect Template`
- `Requested Prompt Coverage` when mandatory prompts/scenarios are supplied
- hidden `Lists` sheet

## Quality gate

Before delivery, confirm:

- every supplied source was analyzed;
- active-source baselines are correct;
- every requirement has coverage;
- every non-atomic requirement has multiple focused cases;
- explicit prompt constraints and prohibited actions have tests;
- a second-pass decomposition review occurred when fewer than five cases were generated;
- duplicates were removed without collapsing distinct coverage;
- Prompt Repository table and validation ranges include every row;
- dashboard totals equal repository rows;
- priority counts reconcile to Total Tests;
- status counts reconcile to Total Tests;
- chart sources include all five statuses;
- requirement-to-test traceability is complete;
- the XLSX opens and validates successfully.

## Response behavior

Deliver the completed `.xlsx` and summarize the test count, categories, source/version findings, explicit prompt coverage, deduplication, dashboard status, and validation result.
