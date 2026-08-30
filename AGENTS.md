# ASM-Recovere — Evidence Archive Agent Rules

## Repository role

This repository is the reverse-engineering evidence and history archive for Aegis System Mod. It is
not the active implementation repository and no longer owns the current roadmap, active work package,
architecture, or build status.

For current engineering work, first read the sibling `Aegis-System-Mod/AGENTS.md`, then its
`ARCHITECTURE.md`, `docs/ROADMAP.md`, `docs/tasks/ACTIVE.md`, and build reports.

## Authority

This repository owns decompiled/reference source, bytecode investigation, reconstruction evidence,
historical agent ledgers, and equipment research. The active code repository owns current decisions
and tasks. Evidence here may prove original behavior but does not authorize present architecture or
product behavior. When evidence conflicts with an accepted ADR or current user instruction, report it.

## Evidence discipline

- Treat decompiler output as untrusted when control flow, inline iterators, default-argument masks, or
  failed methods are involved.
- Verify suspicious semantics with `javap -p -c`, an independent decompiler, or equivalent bytecode
  evidence; distinguish `CONFIRMED`, `INFERENCE`, and `UNCERTAIN`.
- Do not edit `decompile_clean/` reference material.
- Do not invent an explanation to close an uncertainty.
- Validate claimed counts against actual names/files.
- Keep one agent per output file; only the integration owner updates shared ledgers/tables.

## Delegation

Reverse-engineering work packages use the active repository's
`docs/tasks/WORK_PACKAGE_TEMPLATE.md`. Scope must name exact archive inputs and output path. Research
agents do not modify production Kotlin. Production agents may read this repository but write only
active-code paths authorized by their work package.

Legacy `.claude/agents/` files are supporting archive-research role specifications, not the current
chain of command or task list.

## Documentation migration

Read `MIGRATION_TO_AGENT_ORG.md`. Root `TODO.md`, `progress.md`, and `REBUILD_PLAN.md` are historical
deep backlogs/plans. Do not update them for ordinary current progress; promote bounded work into the
active code repository. Update archive documents only when a work package explicitly produces new
evidence there.

## Git and safety

Preserve user changes and unrelated evidence. Commit archive documentation separately from production
code. Do not bulk-format or rewrite research documents without an explicit archival migration package.
