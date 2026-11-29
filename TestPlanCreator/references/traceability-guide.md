# Requirements Traceability Guide

Connect requirements to planned coverage, execution evidence, defects, and release decisions.

Recommended fields: requirement/story ID, source document/section, summary, module, risk, scenario ID, test case ID, test type, execution status, defect ID, and notes.

Rules:
1. Preserve original requirement identifiers.
2. Link each in-scope requirement to one or more scenarios.
3. Identify requirements with no planned coverage.
4. Identify tests without an agreed requirement, risk, or documented testing objective.
   Exploratory and risk-based tests may not require a direct requirement ID.
5. Update affected coverage when requirements change.
6. Report planned, executed, and passed coverage separately:
   - Planned coverage: In-scope requirements mapped to test scenarios or test cases.
   - Execution coverage: Planned test cases for which execution results are recorded.
   - Passed coverage: Test cases that have passed execution.
   - Uncovered requirements: In-scope requirements without planned test coverage.
