# Test Case Execution Dashboard Specification

## Layout

Use the following default layout, modeled on the provided VRO Copilot dashboard image.

- Merge `A1:F1` for the title.
- Put metric labels in `A3:A11` and values in `B3:B11`.
- Put the status summary in `D3:E8`.
- Position the doughnut chart approximately from `G3:O16`.
- Hide worksheet gridlines.

## Title

`[Agent Name] Agent Test Execution Dashboard`

Use a dark navy fill (`#17365D`), white bold font, approximately 18–22 pt, and a 30–34 pixel-equivalent row height.

## KPI block

Default labels:
- Total Tests
- P0 Tests
- P1 Tests
- P2 Tests (include when used)
- Passed
- Failed
- Blocked
- Not Run
- Pass Rate

Use bold dark-navy labels. Apply a light-blue fill (`#D9EAF7` or `#DDEBF7`) to value cells. Format Pass Rate as `0.0%`.

Use structured formulas when the repository is an Excel table named `PromptRepository`:

- Total Tests: `=COUNTA(PromptRepository[Test Case ID])`
- P0 Tests: `=COUNTIF(PromptRepository[Priority],"P0")`
- P1 Tests: `=COUNTIF(PromptRepository[Priority],"P1")`
- P2 Tests: `=COUNTIF(PromptRepository[Priority],"P2")`
- Passed: `=COUNTIF(PromptRepository[Execution Status],"Pass")`
- Failed: `=COUNTIF(PromptRepository[Execution Status],"Fail")`
- Blocked: `=COUNTIF(PromptRepository[Execution Status],"Blocked")`
- Not Run: `=COUNTIF(PromptRepository[Execution Status],"Not Run")`
- Pass Rate: `=IFERROR(PassedCell/(PassedCell+FailedCell),0)`

If structured formulas are unavailable, calculate the last row dynamically and use bounded column ranges. Do not use whole-column formulas in large generated workbooks unless necessary.

## Status block

Headers:
- `Status`
- `Count`

Rows:
- Pass
- Fail
- Blocked
- Retest
- Not Run

Use a medium blue header fill (`#2F75B5`) with white bold text. Status counts must use `COUNTIF` against `PromptRepository[Execution Status]`.

## Doughnut chart

- Chart type: Doughnut
- Title: `Execution Status`
- Categories: all five status labels
- Values: all five formula-driven counts
- Suggested colors:
  - Pass: blue (`#4F81BD` or `#5B9BD5`)
  - Fail: red (`#C0504D`)
  - Blocked: green or amber (`#9BBB59` or `#FFD966`)
  - Retest: purple (`#8064A2`)
  - Not Run: teal/grey (`#4BACC6` or `#A5A5A5`)
- Use a small doughnut hole (about 10–25%) to resemble the sample.
- Keep the legend on the right.
- Avoid data labels when counts are easily read in the status table.

## Validation checks

- `Total Tests` equals the Prompt Repository record count.
- Priority counts reconcile to Total Tests.
- Status counts reconcile to Total Tests.
- When all tests are `Not Run`, Pass Rate is 0.0%, not 100.0%.
- When all tests pass, the chart shows one complete Pass ring and Pass Rate is 100.0%.
- The chart source includes zero-count categories so the legend remains stable.
