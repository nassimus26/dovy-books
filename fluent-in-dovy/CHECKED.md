# What was checked

Every program of this folder was built from the manuscript of *Fluent in Dovy* and checked with `dovy 0.4.0`, one at a time, each as the book runs it: a single program as `src/main.dovy` of a project, a project in its own folder.

## Totals

| | Programs |
|---|---:|
| Run, and the output is the one the book prints | 102 |
| Does not compile on purpose, and the compiler's message is the one the book prints | 30 |
| Stops with a failure, an error or a failing test on purpose, as the book prints | 18 |
| Run, and the output is the one the book prints, apart from numbers that depend on the machine or the run (timings, dates, allocation counts, object identities) | 2 |
| Run to its end; the book prints no output for it | 2 |
| A library without `main`: checked with `dovy check` | 1 |
| A server, or a program that draws random numbers: checked with `dovy check`, and its tests run with `dovy test` | 2 |
| Checked with `dovy check`, not run: the program needs something this check does not provide (named in its row) | 5 |
| Included, not run: needs what its row names | 4 |
| **Programs and projects** | **166** |

25 listings in other languages are kept beside the programs as the originals the book prints. They are not run by this package.

## Remarks

- Chapter 13 writes a test with a wrong expectation on purpose, shows its failure, then says to delete it. `project-billing-wrong-expectation` is the project at that point, with the failing test; `project-billing` is the project as the chapter leaves it, without that test.
- `ch16-data-and-databases/project-crm` holds `migrations/0002_add_deal_owner.sql` with the lines the chapter shows `dovy db diff` writing.
- The programs of chapter 17 call C, Python, Go, Rust and Java code. The C example uses the system's C library and was run; the others were checked with `dovy check` where the check needs no other toolchain.
- The servers of chapter 14 were checked with `dovy check` and their tests were run with `dovy test`. No server was started.


## ch00-preface

| Program | Checked with | Result |
|---|---|---|
| `examples/01-a-first-taste` | dovy run | output matches |
| `examples/02-conventions` | dovy run | output matches |

## ch01-the-toolchain

| Program | Checked with | Result |
|---|---|---|
| `examples/01-checking-formatting-and-fixing` | dovy run | compiler message matches |
| `project-hello` | dovy test | output matches |
| `project-wordcount` | dovy run | runs to its end |

## ch02-a-syntax-tour

| Program | Checked with | Result |
|---|---|---|
| `examples/01-one-program-three-languages` | dovy run | output matches |
| `examples/02-lines-comments-and-blocks` | dovy run | output matches |
| `examples/03-lines-comments-and-blocks` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/04-lines-comments-and-blocks` | dovy run | output matches |
| `examples/05-at-the-top-level-const-and-lazy-let` | dovy run | output matches |
| `examples/06-functions-and-calls` | dovy run | output matches |
| `examples/07-and-or-not` | dovy run | output matches |
| `examples/08-if-is-an-expression-there-is-no-ternary` | dovy run | output matches |
| `examples/09-string-templates` | dovy run | output matches |
| `project-shop` | dovy run | compiler message matches: the book prints the start of the message |

## ch03-types-and-numbers

| Program | Checked with | Result |
|---|---|---|
| `examples/01-type-inference` | dovy run | output matches |
| `examples/02-no-implicit-conversions` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/03-conversions-that-would-lose-the-value-fail` | dovy run | failure matches |
| `examples/04-overflow-is-a-bug` | dovy run | failure matches |
| `examples/05-overflow-is-a-bug` | dovy run | failure matches |
| `examples/06-big-numbers-and-money` | dovy run | output matches |
| `examples/07-strings-and-characters` | dovy run | output matches |
| `examples/08-building-strings` | dovy run | output matches |
| `examples/09-durations` | dovy run | output matches |

## ch04-null-safety

| Program | Checked with | Result |
|---|---|---|
| `examples/01-t-and-t` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/02-safe-calls-and` | dovy run | output matches |
| `examples/03-binds-tighter-than-anything-else` | dovy run | output matches |
| `examples/04-checks-and-narrowing` | dovy run | output matches |
| `examples/05-what-narrows-and-what-does-not` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/06-leaving-early` | dovy run | failure matches |
| `examples/07-nulls-in-collections` | dovy run | failure matches |

## ch05-errors-without-exceptions

| Program | Checked with | Result |
|---|---|---|
| `examples/01-result-and` | dovy run | output matches |
| `examples/02-handling-a-result` | dovy run | failure matches |
| `examples/03-transforming-a-result` | dovy run | output matches |
| `examples/04-transforming-a-result` | dovy run | output matches |
| `examples/05-error-types` | dovy run | output matches |
| `examples/06-precise-errors-or-any-error` | dovy run | output matches |
| `examples/07-failures-bugs-stop-the-program` | dovy run | failure matches |
| `examples/08-main-and-exit-codes` | dovy run | failure matches |
| `examples/09-cleanup-without-finally` | dovy run | output matches |
| `examples/10-porting-exception-heavy-code` | dovy run | output matches |

## ch06-functions-and-lambdas

| Program | Checked with | Result |
|---|---|---|
| `examples/01-named-and-default-arguments` | dovy run | output matches |
| `examples/02-no-overloading` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/03-lambdas` | dovy run | output matches |
| `examples/04-return-leaves-the-lambda` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/05-closures` | dovy run | output matches |
| `examples/06-closures` | dovy run | output matches |
| `examples/07-extension-functions` | dovy run | output matches |
| `examples/08-higher-order-functions` | dovy run | output matches |

## ch07-values-classes-and-memory

| Program | Checked with | Result |
|---|---|---|
| `examples/01-values-are-copied` | dovy run | output matches |
| `examples/02-classes-are-shared` | dovy run | output matches |
| `examples/03-passing-arguments-and-inout` | dovy run | output matches |
| `examples/04-cycles-and-weak` | dovy run | output matches |
| `examples/05-cycles-and-weak` | dovy run | output matches |
| `examples/06-what-this-means-for-performance-and-design` | dovy run | output matches |

## ch08-traits-and-generics

| Program | Checked with | Result |
|---|---|---|
| `examples/01-declaring-and-implementing-traits` | dovy run | output matches |
| `examples/02-retrofitting-extend-and-delegation` | dovy run | output matches |
| `examples/03-class-inheritance` | dovy run | output matches, machine-dependent numbers aside |
| `examples/04-abstract-classes-and-traits-with-state` | dovy run | output matches |
| `examples/05-generics` | dovy run | output matches |
| `examples/06-no-erasure` | dovy run | output matches |
| `examples/07-operators-are-traits` | dovy run | output matches |

## ch09-collections-and-streams

| Program | Checked with | Result |
|---|---|---|
| `examples/01-three-collections-all-values` | dovy run | output matches |
| `examples/02-three-collections-all-values` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/03-the-list-api-renamed` | dovy run | output matches |
| `examples/04-the-list-api-renamed` | dovy run | failure matches |
| `examples/05-maps-and-sets` | dovy run | output matches |
| `examples/06-maps-and-sets` | dovy run | output matches |
| `examples/07-maps-and-sets` | dovy run | output matches |
| `examples/08-pipelines-map-filter-fold` | dovy run | output matches |
| `examples/09-converting-a-linq-query` | dovy run | output matches |
| `examples/10-grouping-partitioning-and-the-rest` | dovy run | output matches |
| `examples/11-laziness-seq` | dovy run | output matches |
| `examples/12-laziness-seq` | dovy run | output matches |
| `examples/13-laziness-seq` | dovy run | output matches |
| `examples/14-iteration-idioms` | dovy run | output matches |
| `examples/15-beyond-the-three-the-collections-package` | dovy run | output matches |

## ch10-enums-and-pattern-matching

| Program | Checked with | Result |
|---|---|---|
| `examples/01-plain-enums-the-part-you-already-know` | dovy run | output matches |
| `examples/02-variants-with-data` | dovy run | output matches |
| `examples/03-match-an-expression-that-must-be-complete` | dovy run | compiler message matches |
| `examples/04-match-an-expression-that-must-be-complete` | dovy run | compiler message matches |
| `examples/05-match-an-expression-that-must-be-complete` | dovy run | output matches |
| `examples/06-patterns-and-destructuring` | dovy run | output matches |
| `examples/07-patterns-and-destructuring` | dovy run | output matches |
| `examples/08-case-decides-not-scope` | dovy run | output matches |
| `examples/09-is-tests-match-takes-apart` | dovy run | output matches |
| `examples/10-enums-that-do-more` | dovy run | failure matches |
| `examples/11-enums-that-do-more` | dovy run | output matches |
| `examples/12-recursive-enums-and-nested-patterns` | dovy run | output matches |
| `examples/13-a-state-machine-in-one-match` | dovy run | output matches |

## ch11-concurrency-with-fibers

| Program | Checked with | Result |
|---|---|---|
| `examples/01-fibers-threads-and-coloured-functions` | dovy run | output matches |
| `examples/02-converting-promise-code` | dovy run | output matches |
| `examples/03-structured-concurrency-tasks-have-owners` | dovy run | output matches |
| `examples/04-structured-concurrency-tasks-have-owners` | dovy run | output matches |
| `examples/05-structured-concurrency-tasks-have-owners` | dovy run | output matches |
| `examples/06-shared-state-what-the-compiler-refuses` | dovy run | compiler message matches |
| `examples/07-shared-class-a-monitor-with-no-ceremony` | dovy run | output matches |
| `examples/08-no-waiting-under-a-lock` | dovy run | compiler message matches |
| `examples/09-no-waiting-under-a-lock` | dovy run | output matches |
| `examples/10-channels-and-select` | dovy run | output matches |
| `examples/11-channels-and-select` | dovy run | output matches |
| `examples/12-context-values` | dovy run | output matches |

## ch12-modules-and-project-structure

| Program | Checked with | Result |
|---|---|---|
| `project-shop` | dovy run | output matches |
| `project-crm` | dovy run -p api | output matches |

## ch13-testing-and-debugging

| Program | Checked with | Result |
|---|---|---|
| `examples/01-failure-traces-and-error-traces` | dovy run | failure matches |
| `examples/02-failure-traces-and-error-traces` | dovy run | failure matches |
| `examples/03-logs` | dovy run | output matches, machine-dependent numbers aside |
| `project-billing-wrong-expectation` | dovy test | failure matches |
| `project-billing` | dovy test allocate | output matches |

## ch14-web-services

| Program | Checked with | Result |
|---|---|---|
| `examples/01-a-router-and-a-server` | dovy check (server) | checks |
| `examples/02-json-bodies` | dovy run | output matches |
| `project-contacts` | dovy check, dovy test (server) | checks: ok. 3 passed, 0 failed |

## ch15-scripts-plugins-and-the-web

| Program | Checked with | Result |
|---|---|---|
| `examples/discount` | dovy run | output matches |
| `examples/01-one-language-compiled-or-scripted` | dovy run | output matches |
| `examples/02-the-host-api` | dovy run | output matches |
| `examples/03-the-host-api` | dovy run | output matches |
| `examples/04-the-sandbox` | dovy run | output matches |
| `examples/05-plugins` | dovy run | output matches |
| `examples/06-hot-reload` | dovy run | output matches |
| `examples/07-memory-safety-and-no-undefined-behaviour` | dovy run | failure matches |
| `examples/08-null-safety-and-checked-errors` | dovy run | compiler message matches |
| `examples/09-null-safety-and-checked-errors` | dovy run | compiler message matches |
| `examples/10-no-data-races` | dovy run | compiler message matches |
| `examples/11-no-data-races` | dovy run | output matches |
| `examples/12-parameterised-sql` | dovy run | output matches |
| `examples/13-secrets` | dovy run | output matches |
| `site` |  | not run: needs the page server (`dovy serve`) and a database |

## ch16-data-and-databases

| Program | Checked with | Result |
|---|---|---|
| `examples/01-repositories` | dovy run | output matches |
| `examples/02-typed-queries-and-raw-sql` | dovy run | output matches |
| `examples/03-transactions` | dovy run | output matches |
| `project-crm` | dovy check, dovy test | checks: ok. 1 passed, 0 failed |
| `project-embed` |  | not run: needs a checkout of the Dovy repository beside the project (its manifest names `../dovy/db/core` and `../dovy/db/sql`) |

## ch17-interoperability

| Program | Checked with | Result |
|---|---|---|
| `examples/01-calling-c` | dovy run | output matches |
| `examples/02-python` | dovy check | checks; not run: needs a Python installation |
| `examples/03-go` | dovy check | checks; not run: needs a Go toolchain |
| `project-rs` |  | not run: needs a Rust toolchain and the Rust crate `crates/textkit` that `dovy add --rust --path crates/textkit` adds |
| `project-pricing` | dovy check | checks; not run: a C library, built with `dovy build`; the C program that calls it needs a C compiler |
| `project-textstats` | dovy check | checks; not run: a Python extension module, built with `dovy build`; building and calling it needs a Python installation |
| `project-jpricing` | dovy check | checks; not run: a Java library, built with `dovy build`; building and calling it needs a JDK |
| `mig` |  | not run: the Python file that `dovy migrate` reads; needs a Python installation |

## ch18-performance-mindset

| Program | Checked with | Result |
|---|---|---|
| `examples/01-native-code-no-warm-up-no-vm` | dovy run | output matches |
| `examples/02-memory-without-a-garbage-collector` | dovy run | output matches |
| `examples/03-checks-that-stay-on-and-what-the-optimizer-did` | dovy run | failure matches |
| `examples/04-checks-that-stay-on-and-what-the-optimizer-did` | dovy run | runs to its end |
| `examples/05-measure-the-right-thing` | dovy run | output matches |

## ch19-porting-a-real-application

| Program | Checked with | Result |
|---|---|---|
| `project-inventory` | dovy run, dovy test | failure matches: ok. 5 passed, 0 failed |
| `project-logsum` | dovy run -- access.log, dovy run -- nope.log, dovy test | output matches |

## ch20-pitfalls-cheat-sheet

| Program | Checked with | Result |
|---|---|---|
| `examples/01-syntax-habits` | dovy run | output matches |
| `examples/02-syntax-habits` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/03-syntax-habits` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/04-strings` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/05-strings` | dovy run | output matches |
| `examples/06-strings` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/07-numbers` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/08-numbers` | dovy run | output matches |
| `examples/09-numbers` | dovy run | failure matches |
| `examples/10-null-and-errors` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/11-null-and-errors` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/12-null-and-errors` | dovy run | failure matches |
| `examples/13-declarations-and-visibility` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/14-declarations-and-visibility` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/15-declarations-and-visibility` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/16-values-collections-and-lambdas` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/17-values-collections-and-lambdas` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/18-values-collections-and-lambdas` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/19-values-collections-and-lambdas` | dovy run | compiler message matches: the book prints the start of the message |
