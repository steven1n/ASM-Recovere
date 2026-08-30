# Migration to the Agent Organization Workflow

## Purpose

The project now uses the active `Aegis-System-Mod` repository as its engineering system of record.
This prevents chat history, old counters, and two repositories from competing as current truth. No
historical evidence is deleted.

## Authority split

| Concern | Authoritative location |
|---|---|
| Agent organization and startup rules | `Aegis-System-Mod/AGENTS.md` |
| Current architecture and accepted decisions | `Aegis-System-Mod/ARCHITECTURE.md`, `docs/decisions/` |
| Current milestone and work packages | `Aegis-System-Mod/docs/ROADMAP.md`, `docs/tasks/` |
| Build/runtime status and known issues | `Aegis-System-Mod/docs/reports/` |
| Current subsystem contracts | `Aegis-System-Mod/docs/specifications/` |
| Decompiled sources and bytecode evidence | this repository's `decompile_clean/`, `reading_material/`, `docs/` |
| Historical reconstruction progress | this repository's root plans and agent ledger |

## New session startup

1. Open the active code repository.
2. Read its root `AGENTS.md` and required startup documents.
3. Read the nearest subsystem `AGENTS.md` and specification.
4. Select or create a bounded work package.
5. Read this archive only for evidence named in that package.

## General Contractor mode

The main agent maintains dependencies, assigns roles, protects file ownership, integrates accepted
work, and reports status. Routine implementation should be delegated when agent/worktree capability is
available. Architecture questions go to an Architect package; implementation begins after the contract
is accepted; QA verifies without broad repair.

When only one agent is available, retain planning, implementation, and QA phase separation and report
that review was not independent.

## Worktree policy

- Prefer one implementation package per worktree.
- Research-only archive packages may share no write paths.
- If the runtime forces a shared checkout, run concurrent agents only with disjoint file ownership.
- One integration owner updates `ACTIVE.md`, `COMPLETED.md`, shared archive tables, and final status.

## Legacy document policy

- `AI_ONBOARDING.md` remains the deep project-domain onboarding document.
- `TODO.md`, `progress.md`, and `REBUILD_PLAN.md` remain detailed reconstruction history/backlogs.
- `.claude/agents/` remains a catalog of specialist reverse-engineering roles.
- New active work is tracked only after promotion to a complete work package in the code repository.
- Evidence fixes may update the exact archive document that owns that evidence.

## Migration readiness checklist

- [x] Active repository has root `AGENTS.md`.
- [x] Architecture, roadmap, task protocol, active/backlog/completed lists exist.
- [x] Build status and known issues are explicit.
- [x] Repository/thread/protocol decisions have ADRs.
- [x] Network, GUI, rendering, and radar directories have local rules.
- [x] Archive repository has evidence-only `AGENTS.md`.
- [x] Legacy documents point to the new authority model.
- [ ] Start the first General Contractor session and assign `WP-M1-ARCH-001`.
