# Workbook Layout

## UI Test Repository

Create an Excel table named `UITestRepository` across all test rows. Use wrapped text, filters, a frozen header row, readable widths, and status conditional formatting.

Columns:
`Test Case ID | Priority | Category | Test Name | Screen / Page | Precondition | Test Data | Test Steps | Expected Result / Pass Criteria | Failure Severity | Execution Status | Actual Result | Defect ID | Tester | Execution Date | Browser / Device | Viewport / Resolution | User Role | Test Type | Requirement IDs | Comments`

## Execution Dashboard

Create the formula-driven dashboard defined in `dashboard-spec.md`. Place the sheet immediately after `Read Me`.

## Input Workbook Context

Record file, worksheet, rows, columns, visibility, hidden rows/columns, role/test relevance, and key baseline metrics.

## Requirements Traceability

`Requirement ID | Requirement | Source/Basis | Covered Test Cases`

## Defect Template

`Defect ID | Defect Title | Screen / Page | Test Case ID | Preconditions | Steps to Reproduce | Expected Result | Actual Result | Severity | Priority | Reproducibility | Defect Type | Supporting Evidence | Source / Build | Status`

## Visual style

- Dark navy headers with white bold text
- Light-blue expected-result/evidence fields
- Light-yellow precondition/test-data/test-step fields where useful
- P0 red tint and P1 amber tint
- Pass green, Fail red, Blocked amber, Retest purple, Not Run grey
- Avoid decorative or unreconciled charts
