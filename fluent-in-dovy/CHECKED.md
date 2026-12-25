# What was checked

The companion files come from the manuscript of *Fluent in Dovy*. The table records the checks performed with `dovy 0.5.2` and identifies examples omitted from execution.

## Totals

| | Programs |
|---|---:|
| Run, and the output is the one the book prints | 151 |
| Does not compile on purpose, and the compiler's message is the one the book prints | 30 |
| Stops with a failure, an error or a failing test on purpose, as the book prints | 17 |
| Run, and the output is the one the book prints, apart from numbers that depend on the machine or the run (timings, dates, allocation counts, object identities) | 4 |
| Run to its end; the book prints no output for it | 3 |
| A library without `main`: checked with `dovy check` | 1 |
| A server, a program that draws random numbers or one that runs until you stop it: checked with `dovy check`, and its tests run with `dovy test` | 5 |
| Checked with `dovy check`, not run: the program needs something this check does not provide (named in its row) | 5 |
| Included, not run: needs what its row names | 4 |
| **Programs and projects** | **220** |

25 listings in other languages are kept beside the programs as the originals the book prints. They are not run by this package.

## Remarks

- For Chapter 12, use the sample files in the examples folder and run `dovy run 04-arguments-and-options.dovy -- -v --matching TODO a.txt b.txt`.
- Chapter 14's configuration example uses the sample environment variable `SHOP_API_KEY=k1` with no other overrides.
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
| `examples/09-loops` | dovy run | output matches |
| `examples/10-what-runs-first-and-what-has-a-value` | dovy run | output matches |
| `examples/11-string-templates` | dovy run | output matches |
| `project-shop` | dovy run | compiler message matches: the book prints the start of the message |

## ch03-types-and-numbers

| Program | Checked with | Result |
|---|---|---|
| `examples/01-type-inference` | dovy run | output matches |
| `examples/02-when-inference-needs-help` | dovy run | output matches |
| `examples/03-no-implicit-conversions` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/04-integer-conversion-checks-and-floating-point-pre` | dovy run | failure matches |
| `examples/05-overflow-is-a-bug` | dovy run | failure matches |
| `examples/06-overflow-is-a-bug` | dovy run | failure matches |
| `examples/07-big-numbers-and-money` | dovy run | output matches |
| `examples/08-math-functions-bits-and-random-numbers` | dovy run | output matches |
| `examples/09-strings-and-characters` | dovy run | output matches |
| `examples/10-positions-slices-and-bytes` | dovy run | output matches |
| `examples/11-building-strings` | dovy run | output matches |
| `examples/12-regular-expressions` | dovy run | output matches |
| `examples/13-durations` | dovy run | output matches |
| `examples/14-dates-times-and-time-zones` | dovy run | output matches |
| `examples/15-zones-and-daylight-saving` | dovy run | output matches |
| `examples/16-dates-in-the-reader-s-language` | dovy run | output matches |
| `examples/17-tuples-and-type-aliases` | dovy run | output matches |

## ch04-null-safety

| Program | Checked with | Result |
|---|---|---|
| `examples/01-t-and-t` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/02-safe-calls-and` | dovy run | output matches |
| `examples/03-binds-more-tightly-than-arithmetic` | dovy run | output matches |
| `examples/04-checks-and-narrowing` | dovy run | output matches |
| `examples/05-what-narrows-and-what-does-not` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/06-leaving-early` | dovy run | failure matches |
| `examples/07-nulls-in-collections` | dovy run | failure matches |
| `examples/08-missing-key-or-stored-null` | dovy run | output matches |

## ch05-errors-without-exceptions

| Program | Checked with | Result |
|---|---|---|
| `examples/01-result-and` | dovy run | output matches |
| `examples/02-handling-a-result` | dovy run | failure matches |
| `examples/03-transforming-a-result` | dovy run | output matches |
| `examples/04-transforming-a-result` | dovy run | output matches |
| `examples/05-absent-failed-or-both` | dovy run | output matches |
| `examples/06-error-types` | dovy run | output matches |
| `examples/07-precise-errors-or-any-error` | dovy run | output matches |
| `examples/08-failures-bugs-stop-the-program` | dovy run | failure matches |
| `examples/09-catchfailure-is-for-boundaries` | dovy run | output matches |
| `examples/10-main-and-exit-codes` | dovy run | failure matches |
| `examples/11-cleanup-without-finally` | dovy run | output matches |
| `examples/12-cleanup-without-finally` | dovy run | output matches |
| `examples/13-porting-exception-heavy-code` | dovy run | output matches |

## ch06-functions-and-lambdas

| Program | Checked with | Result |
|---|---|---|
| `examples/01-named-and-default-arguments` | dovy run | output matches |
| `examples/02-no-overloading` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/03-lambdas` | dovy run | output matches |
| `examples/04-return-leaves-the-lambda` | dovy run | compiler message matches: the book prints the start of the message |
| `examples/05-closures` | dovy run | output matches |
| `examples/06-closures` | dovy run | output matches |
| `examples/07-what-a-closure-holds-and-for-how-long` | dovy run | output matches |
| `examples/08-extension-functions` | dovy run | output matches |
| `examples/09-higher-order-functions` | dovy run | output matches |

## ch07-values-classes-and-memory

| Program | Checked with | Result |
|---|---|---|
| `examples/01-values-are-copied` | dovy run | output matches |
| `examples/02-classes-are-shared` | dovy run | output matches |
| `examples/03-anatomy-of-a-class` | dovy run | output matches |
| `examples/04-what-a-copy-contains` | dovy run | output matches |
| `examples/05-what-a-copy-contains` | dovy run | output matches |
| `examples/06-what-a-copy-contains` | dovy run | output matches |
| `examples/07-passing-arguments-and-inout` | dovy run | output matches |
| `examples/08-who-may-change-what` | dovy run | output matches |
| `examples/09-cycles-and-weak` | dovy run | output matches |
| `examples/10-cycles-and-weak` | dovy run | output matches |
| `examples/11-cycles-and-weak` | dovy run | output matches |
| `examples/12-what-this-means-for-performance-and-design` | dovy run | output matches |

## ch08-traits-and-generics

| Program | Checked with | Result |
|---|---|---|
| `examples/01-declaring-and-implementing-traits` | dovy run | output matches |
| `examples/02-retrofitting-extend-and-delegation` | dovy run | output matches |
| `examples/03-class-inheritance` | dovy run | output matches, machine-dependent numbers aside |
| `examples/04-abstract-classes-and-traits-with-state` | dovy run | output matches |
| `examples/05-which-code-runs-for-a-call` | dovy run | output matches |
| `examples/06-from-list-circle-to-list-any-shape` | dovy run | output matches |
| `examples/07-generics` | dovy run | output matches |
| `examples/08-no-erasure` | dovy run | output matches |
| `examples/09-operators-are-traits` | dovy run | output matches |
| `examples/10-equality-hashing-and-ordering` | dovy run | output matches |
| `examples/11-equality-hashing-and-ordering` | dovy run | failure matches |
| `examples/12-what-derive-generates-and-what-replaces-reflecti` | dovy run | output matches |
| `examples/13-what-replaces-reflection` | dovy run | output matches |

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
| `examples/14-a-seq-is-a-recipe-not-a-collection` | dovy run | output matches |
| `examples/15-a-seq-is-a-recipe-not-a-collection` | dovy run | output matches |
| `examples/16-iteration-idioms` | dovy run | output matches |
| `examples/17-beyond-the-three-the-collections-package` | dovy run | output matches |
| `examples/18-beyond-the-three-the-collections-package` | dovy run | output matches |
| `examples/19-beyond-the-three-the-collections-package` | dovy run | output matches |
| `examples/20-beyond-the-three-the-collections-package` | dovy run | output matches |
| `examples/21-beyond-the-three-the-collections-package` | dovy run | output matches |
| `examples/22-beyond-the-three-the-collections-package` | dovy run | output matches |
| `examples/23-how-the-collection-traits-fit-together` | dovy run | output matches |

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
| `examples/10-enums-that-do-more` | dovy run | output matches |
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
| `examples/13-jobs-on-a-schedule` | dovy check (runs until stopped) | checks |
| `examples/14-jobs-on-a-schedule` | dovy run | output matches, machine-dependent numbers aside |
| `examples/15-jobs-on-a-schedule` | dovy run | output matches |
| `examples/16-which-tool-for-which-job` | dovy run | output matches |

## ch12-modules-and-project-structure

| Program | Checked with | Result |
|---|---|---|
| `examples/01-whole-files-and-folders` | dovy run | output matches |
| `examples/02-large-files-line-by-line` | dovy run | output matches |
| `examples/03-standard-input-output-and-error` | dovy run | runs to its end |
| `examples/04-arguments-and-options` | dovy run | output matches |
| `examples/05-the-environment-and-other-programs` | dovy run | output matches |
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
| `examples/03-names-unknown-fields-enums-and-untyped-json` | dovy run | output matches |
| `examples/04-mapping-one-type-to-another` | dovy run | output matches |
| `examples/05-mapping-one-type-to-another` | dovy run | output matches |
| `examples/06-calling-other-services` | dovy check (server) | checks |
| `examples/07-other-formats` | dovy run | output matches |
| `examples/08-text-formats-csv-toml-yaml-and-xml` | dovy run | output matches |
| `examples/09-ignoring-and-renaming-a-field` | dovy run | output matches |
| `project-contacts` | dovy check, dovy test (server) | checks: ok. 3 passed, 0 failed |
| `project-rates` | dovy check, dovy test (server) | checks: ok. 2 passed, 0 failed |
| `project-shop` | dovy run | output matches |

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
| `examples/07-memory-safety-and-no-undefined-behaviour` | dovy run | output matches |
| `examples/08-null-safety-and-checked-errors` | dovy run | compiler message matches |
| `examples/09-null-safety-and-checked-errors` | dovy run | compiler message matches |
| `examples/10-no-data-races` | dovy run | compiler message matches |
| `examples/11-no-data-races` | dovy run | output matches |
| `examples/12-parameterised-sql` | dovy run | output matches |
| `examples/13-secrets` | dovy run | output matches |
| `examples/14-identifiers-fingerprints-and-passwords` | dovy run | output matches |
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
| `examples/01-native-code-and-cold-starts` | dovy run | output matches |
| `examples/02-reference-counting-and-cycles` | dovy run | output matches |
| `examples/03-checks-that-stay-on-and-what-the-optimizer-did` | dovy run | failure matches |
| `examples/04-checks-that-stay-on-and-what-the-optimizer-did` | dovy run | runs to its end |
| `examples/05-measure-the-right-thing` | dovy run | output matches, machine-dependent numbers aside |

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
