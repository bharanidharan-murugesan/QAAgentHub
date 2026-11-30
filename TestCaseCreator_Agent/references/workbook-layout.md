# Workbook Layout

## Prompt Repository

Create an Excel table named `PromptRepository` across all test rows. Use wrapped text, filters, a frozen header row, readable widths, and status conditional formatting.

Columns:
`Test Case ID | Priority | Category | Test Name | Prompt | Expected Result / Pass Criteria | Failure Severity | Execution Status | Actual Result | Defect ID | Tester | Execution Date | Comments | Test Type | Legacy Agent / Module | Requirement IDs`

## Execution Dashboard

Create the formula-driven dashboard defined in `dashboard-spec.md`. Place the sheet immediately after `Read Me`.

## Input Workbook Context

Record file, worksheet, rows, columns, visibility, hidden rows/columns, role/test relevance, and key baseline metrics.

## Requirements Traceability

`Requirement ID | Requirement | Source/Basis | Covered Test Cases`

## Defect Template

`Defect ID | Defect Title | Module/Agent | Test Case ID | Preconditions | Test Prompt | Steps to Reproduce | Expected Result | Actual Result | Severity | Priority | Reproducibility | Defect Type | Supporting Evidence | Source Version | Status`

## Visual style

- Dark navy headers with white bold text
- Light-blue expected-result/evidence fields
- Yellow prompt fields where useful
- P0 red tint and P1 amber tint
- Pass green, Fail red, Blocked amber, Retest purple, Not Run grey
- Avoid decorative or unreconciled charts
