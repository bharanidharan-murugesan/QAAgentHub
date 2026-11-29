# AI / LLM Test Planning

Use when the product includes AI, ML, RAG, agents, or probabilistic model behavior.

## Define intended behavior
Users, tasks, supported/unsupported topics, grounding sources, permitted tools/actions, human approval, and safety boundaries.

## Evaluation dimensions
Correctness, factuality, relevance, completeness, grounding/citation fidelity, instruction following, robustness, hallucination, privacy/leakage, prompt injection, bias/fairness where relevant, latency, and cost where required.

## Evaluation design
- Build a representative, versioned evaluation dataset.
- Include positive, negative, edge, ambiguous, and adversarial inputs.
- Define expected behavior or a rubric for each case.
- Use human review for subjective/high-impact outcomes.
- Use semantic evaluation/tolerances where exact matching is unsuitable.
- Record model, prompt, knowledge-base, and tool configuration versions.
- Re-run evaluations after model, prompt, retrieval, or source-data changes.

## Agent-specific checks
Verify tool permissions, inputs, failure handling, retries, timeouts, human handoff, source freshness, and output-file completeness. Ensure the agent does not claim an action succeeded without confirmation.

| Test ID | Capability | Scenario/input | Expected behavior/rubric | Actual result | Outcome/score | Evidence |
|---|---|---|---|---|---|---|
