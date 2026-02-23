# Java Contract-Based Programming (Cofoja) + Unit Tests

This project explores **contract-based programming in Java using Cofoja** (preconditions, postconditions, and invariants) alongside **unit testing** to validate rule-based logic and catch incorrect states early.

The goal is to understand how contracts strengthen correctness by enforcing assumptions at runtime, and how tests confirm expected behaviour across normal and edge cases.

## What this project demonstrates
- **Preconditions (`@Requires`)**: prevent invalid inputs from entering methods
- **Postconditions (`@Ensures`)**: verify method outputs satisfy expected rules
- **Invariants (`@Invariant`)**: maintain a valid object state throughout its lifetime
- **JUnit tests**: automated validation of expected behaviour and boundary conditions
- **Structured debugging**: reproducing contract violations and fixing root causes

## Why Cofoja contracts matter
Contracts make correctness requirements explicit and fail fast when violated.
This improves reliability in systems with strict decision logic (e.g., rule engines, grading/classification logic, finance/risk-style decision pipelines).

## Tech Stack
- Java
- Cofoja (Contracts for Java)
- JUnit (unit testing)

## Project Structure
- `src/main/java/` → core classes with Cofoja contracts and JUnit tests covering normal + edge cases

## How to run
1. Open the project in Eclipse (or any Java IDE)
2. Ensure Cofoja is enabled/attached in the build/run configuration
3. Run the JUnit tests 
4. Optionally run the main/demo classes to intentionally trigger contract violations and observe failure behaviour

## Example scenarios covered
- Input validation (invalid values rejected via preconditions)
- Boundary cases (min/max ranges)
- State consistency enforced by invariants
- Tests verifying correct results for valid inputs
