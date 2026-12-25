# What was checked

The companion files come from the manuscript of *Dovy from Zero*. The table records the checks performed with `dovy 0.5.2` and identifies examples omitted from execution.

## Totals

| | Programs |
|---|---:|
| Run, and the output is the one the book prints | 347 |
| Run with the keyboard input the book shows, and the output is the one the book prints | 9 |
| Does not compile on purpose, and the compiler's message is the one the book prints | 56 |
| Stops with a failure, an error or a failing test on purpose, as the book prints | 22 |
| Run, and the output is the one the book prints, apart from numbers that depend on the machine or the run (timings, dates, allocation counts, object identities) | 1 |
| A server, a program that draws random numbers or one that runs until you stop it: checked with `dovy check`, and its tests run with `dovy test` | 11 |
| **Programs and projects** | **446** |

## Remarks

- Chapter 14 also adds the package `sqlite` from the registry with `dovy add sqlite`. That step downloads the package, so `project-recipes` holds the project with its library `measures` only, which builds without a network.
- The servers of chapter 19 listen on port 8080 until Ctrl-C. They were checked with `dovy check` and their tests were run with `dovy test`; the `curl` exchanges in their `expected.txt` are the book's.

## Solutions given whole

The book prints only the changed part of these solutions. Here each is the whole program: 2.2, 4.6, 7.9, 9.3, 9.6, 10.1, 11.4, 11.8, 12.6, 12.8, 13.2, 13.3, 13.6, 14.3, 15.5, 16.5, 16.6, 17.4, 17.9, 18.3, 19.2.

Solutions whose code differs from the older print, taken from the manuscript: 5.5, 9.4, 10.4, 11.5, 14.4, 14.6, 16.4, 19.3, 19.5.


## ch00-preface

| Program | Checked with | Result |
|---|---|---|
| `examples/01-a-first-look-at-dovy` | dovy run | output matches |

## ch00-setting-up

| Program | Checked with | Result |
|---|---|---|
| `project-warmup` | dovy run | output matches |

## ch01-what-is-a-program

| Program | Checked with | Result |
|---|---|---|
| `examples/01-reading-your-first-program` | dovy run | output matches |
| `examples/02-statements-run-in-order` | dovy run | output matches |
| `examples/03-statements-run-in-order` | dovy run | output matches |
| `examples/04-statements-run-in-order` | dovy run | output matches |
| `examples/greet` | dovy run | output matches |
| `examples/hi` | dovy run | output matches |
| `examples/05-reading-an-error-message` | dovy run | compiler message matches |
| `examples/06-reading-an-error-message` | dovy run | compiler message matches |
| `examples/07-reading-an-error-message` | dovy run | failure matches |

## ch02-values-and-variables

| Program | Checked with | Result |
|---|---|---|
| `examples/01-values` | dovy run | output matches |
| `examples/02-naming-values-with-let` | dovy run | output matches |
| `examples/03-naming-values-with-let` | dovy run | compiler message matches |
| `examples/04-changing-values-with-var` | dovy run | output matches |
| `examples/05-changing-values-with-var` | dovy run | output matches |
| `examples/06-changing-values-with-var` | dovy run | output matches |
| `examples/07-constants` | dovy run | output matches |
| `examples/08-choosing-names` | dovy run | compiler message matches |
| `examples/09-the-basic-types` | dovy run | output matches |
| `examples/10-the-basic-types` | dovy run | output matches |
| `examples/11-why-types-exist` | dovy run | compiler message matches |
| `examples/12-why-types-exist` | dovy run | output matches |
| `examples/13-why-types-exist` | dovy run | compiler message matches |
| `examples/14-putting-it-together-a-profile-card` | dovy run | output matches |

## ch03-numbers-and-text

| Program | Checked with | Result |
|---|---|---|
| `examples/01-arithmetic` | dovy run | output matches |
| `examples/02-arithmetic` | dovy run | output matches |
| `examples/03-arithmetic` | dovy run | output matches |
| `examples/04-whole-numbers-and-decimal-numbers` | dovy run | output matches |
| `examples/05-converting-numbers-on-purpose` | dovy run | compiler message matches |
| `examples/06-converting-numbers-on-purpose` | dovy run | output matches |
| `examples/07-converting-numbers-on-purpose` | dovy run | failure matches |
| `examples/08-converting-numbers-on-purpose` | dovy run | output matches |
| `examples/09-converting-numbers-on-purpose` | dovy run | output matches |
| `examples/10-templates-values-inside-text` | dovy run | output matches |
| `examples/11-templates-values-inside-text` | dovy run | output matches |
| `examples/12-templates-values-inside-text` | dovy run | output matches |
| `examples/13-templates-values-inside-text` | dovy run | output matches |
| `examples/14-templates-values-inside-text` | dovy run | output matches |
| `examples/15-templates-values-inside-text` | dovy run | output matches |
| `examples/16-working-with-strings` | dovy run | output matches |
| `examples/17-working-with-strings` | dovy run | output matches |
| `examples/18-working-with-strings` | dovy run | output matches |
| `examples/19-putting-it-together-a-tip-calculator` | dovy run | output matches |

## ch04-making-decisions

| Program | Checked with | Result |
|---|---|---|
| `examples/01-comparing-values` | dovy run | output matches |
| `examples/02-comparing-values` | dovy run | output matches |
| `examples/03-comparing-values` | dovy run | output matches |
| `examples/04-combining-conditions-and-or-not` | dovy run | output matches |
| `examples/05-reading-a-longer-condition` | dovy run | output matches |
| `examples/06-and-and-or-stop-as-soon-as-they-know` | dovy run | output matches |
| `examples/07-choosing-a-path-with-if` | dovy run | output matches |
| `examples/08-choosing-a-path-with-if` | dovy run | output matches |
| `examples/09-choosing-a-path-with-if` | dovy run | output matches |
| `examples/10-if-gives-a-value` | dovy run | output matches |
| `examples/11-if-gives-a-value` | dovy run | output matches |
| `examples/12-if-gives-a-value` | dovy run | output matches |
| `examples/13-decisions-inside-decisions-and-match` | dovy run | output matches |
| `examples/14-decisions-inside-decisions-and-match` | dovy run | output matches |
| `examples/15-decisions-inside-decisions-and-match` | dovy run | output matches |
| `examples/16-putting-it-together-a-quiz` | dovy run | output matches, with the input typed |
| `project-decisions` | dovy run | output matches, with the input typed |

## ch05-repeating-things

| Program | Checked with | Result |
|---|---|---|
| `examples/01-while-repeat-while-a-condition-holds` | dovy run | output matches |
| `examples/02-while-repeat-while-a-condition-holds` | dovy run | output matches |
| `examples/03-while-repeat-while-a-condition-holds` | dovy run | output matches |
| `examples/04-for-repeat-over-a-range` | dovy run | output matches |
| `examples/05-for-repeat-over-a-range` | dovy run | output matches |
| `examples/06-for-repeat-over-a-range` | dovy run | output matches |
| `examples/07-for-repeat-over-a-range` | dovy run | output matches |
| `examples/08-break-and-continue` | dovy run | output matches |
| `examples/09-break-and-continue` | dovy run | output matches |
| `examples/10-break-and-continue` | dovy run | output matches |
| `examples/11-loops-inside-loops` | dovy run | output matches |
| `examples/12-loops-inside-loops` | dovy run | output matches |
| `examples/13-loops-inside-loops` | dovy run | output matches |
| `examples/14-loops-inside-loops` | dovy run | output matches |
| `project-loops` | dovy run | output matches, with the input typed |

## ch06-functions

| Program | Checked with | Result |
|---|---|---|
| `examples/01-defining-and-calling-a-function` | dovy run | output matches |
| `examples/02-parameters` | dovy run | output matches |
| `examples/03-parameters` | dovy run | compiler message matches |
| `examples/04-return-values` | dovy run | output matches |
| `examples/05-return-values` | dovy run | output matches |
| `examples/06-return-values` | dovy run | output matches |
| `examples/07-return-values` | dovy run | compiler message matches |
| `examples/08-what-gives-a-value` | dovy run | output matches |
| `examples/09-named-and-default-arguments` | dovy run | output matches |
| `examples/10-named-and-default-arguments` | dovy run | output matches |
| `examples/11-scope-where-a-variable-is-visible` | dovy run | compiler message matches |
| `examples/12-scope-where-a-variable-is-visible` | dovy run | compiler message matches |
| `examples/13-scope-where-a-variable-is-visible` | dovy run | output matches |
| `examples/14-small-functions-working-together` | dovy run | output matches |
| `examples/15-recursion-a-function-that-calls-itself` | dovy run | output matches |
| `examples/16-recursion-a-function-that-calls-itself` | dovy run | output matches |
| `examples/17-recursion-a-function-that-calls-itself` | dovy run | output matches |
| `examples/18-recursion-a-function-that-calls-itself` | dovy run | failure matches |

## ch07-lists-maps-and-sets

| Program | Checked with | Result |
|---|---|---|
| `examples/01-lists` | dovy run | output matches |
| `examples/02-lists` | dovy run | failure matches |
| `examples/03-lists` | dovy run | output matches |
| `examples/04-lists` | dovy run | compiler message matches |
| `examples/05-lists` | dovy run | output matches |
| `examples/06-looping-over-a-list` | dovy run | output matches |
| `examples/07-looping-over-a-list` | dovy run | output matches |
| `examples/08-looping-over-a-list` | dovy run | output matches |
| `examples/09-two-results-from-one-function` | dovy run | output matches |
| `examples/10-lambdas-small-functions-as-values` | dovy run | output matches |
| `examples/11-lambdas-small-functions-as-values` | dovy run | output matches |
| `examples/12-lambdas-small-functions-as-values` | dovy run | output matches |
| `examples/13-lambdas-small-functions-as-values` | dovy run | output matches |
| `examples/14-lambdas-small-functions-as-values` | dovy run | output matches |
| `examples/15-functions-as-values` | dovy run | output matches |
| `examples/16-functions-as-values` | dovy run | output matches |
| `examples/17-grids-lists-inside-lists` | dovy run | output matches |
| `examples/18-maps` | dovy run | output matches |
| `examples/19-maps` | dovy run | output matches |
| `examples/20-maps` | dovy run | output matches |
| `examples/21-maps` | dovy run | output matches |
| `examples/22-sets` | dovy run | output matches |
| `examples/23-choosing-a-collection-and-what-it-costs` | dovy run | output matches |
| `examples/24-choosing-a-collection-and-what-it-costs` | dovy run | output matches |
| `examples/25-text-as-characters` | dovy run | output matches |
| `examples/26-text-as-characters` | dovy run | output matches |
| `examples/27-two-more-shapes-the-stack-and-the-queue` | dovy run | output matches |
| `project-collections` | dovy run | output matches |

## ch08-when-a-value-is-missing

| Program | Checked with | Result |
|---|---|---|
| `examples/01-nullable-types-and-null` | dovy run | output matches |
| `examples/02-nullable-types-and-null` | dovy run | compiler message matches |
| `examples/03-nullable-types-and-null` | dovy run | compiler message matches |
| `examples/04-a-fallback-with` | dovy run | output matches |
| `examples/05-a-fallback-with` | dovy run | compiler message matches |
| `examples/06-checking-for-null` | dovy run | output matches |
| `examples/07-checking-for-null` | dovy run | compiler message matches |
| `examples/08-safe-calls-with` | dovy run | output matches |
| `examples/09-leaving-early` | dovy run | output matches |
| `examples/10-leaving-early` | dovy run | output matches |
| `examples/11-reading-a-type-with-a-inside` | dovy run | output matches |
| `examples/12-nothing-yet-nullable-variables` | dovy run | output matches |
| `examples/13-nothing-yet-nullable-variables` | dovy run | output matches |
| `examples/14-nothing-yet-nullable-variables` | dovy run | compiler message matches |
| `project-missing` | dovy run | output matches, with the input typed |

## ch09-handling-errors

| Program | Checked with | Result |
|---|---|---|
| `examples/01-result-a-value-or-an-error` | dovy run | output matches |
| `examples/02-handling-a-result-with-match` | dovy run | output matches |
| `examples/03-passing-an-error-on-with` | dovy run | output matches |
| `examples/04-passing-an-error-on-with` | dovy run | compiler message matches |
| `examples/05-following-a-call-step-by-step` | dovy run | output matches |
| `examples/06-quick-ways-out-the-helpers` | dovy run | failure matches |
| `examples/07-what-should-a-function-return` | dovy run | output matches |
| `examples/08-reading-a-failure-s-trace` | dovy run | failure matches |
| `project-errors` | dovy run | output matches, with the input typed |

## ch10-your-own-types-values

| Program | Checked with | Result |
|---|---|---|
| `examples/01-what-is-a-type` | dovy run | compiler message matches |
| `examples/02-grouping-data-with-value` | dovy run | output matches |
| `examples/03-grouping-data-with-value` | dovy run | output matches |
| `examples/04-grouping-data-with-value` | dovy run | output matches |
| `examples/05-values-in-lists-and-functions` | dovy run | output matches |
| `examples/06-values-in-lists-and-functions` | dovy run | output matches |
| `examples/07-methods-functions-that-belong-to-a-type` | dovy run | output matches |
| `examples/08-methods-functions-that-belong-to-a-type` | dovy run | compiler message matches |
| `examples/09-properties` | dovy run | output matches |
| `examples/10-a-special-method-show` | dovy run | output matches |
| `examples/11-methods-for-a-type-you-did-not-write` | dovy run | output matches |
| `examples/12-why-values-are-copied` | dovy run | compiler message matches |
| `examples/13-why-values-are-copied` | dovy run | output matches |
| `examples/14-why-values-are-copied` | dovy run | output matches |
| `examples/15-copy-a-changed-copy-in-one-step` | dovy run | output matches |
| `examples/16-equal-values` | dovy run | output matches |
| `examples/17-equal-values` | dovy run | output matches |
| `examples/18-methods-that-change-a-value` | dovy run | output matches |
| `examples/19-checking-a-value-when-it-is-made` | dovy run | failure matches |
| `examples/20-making-one-value-from-another` | dovy run | output matches |
| `examples/21-a-value-from-the-library-dates` | dovy run | output matches |
| `examples/22-a-value-from-the-library-dates` | dovy run | output matches |
| `examples/23-times-and-dates-written-your-way` | dovy run | output matches |
| `examples/24-times-and-dates-written-your-way` | dovy run | output matches, machine-dependent numbers aside |
| `examples/25-putting-it-together-a-receipt` | dovy run | output matches |

## ch11-objects-and-classes

| Program | Checked with | Result |
|---|---|---|
| `examples/01-your-first-class` | dovy run | output matches |
| `examples/02-your-first-class` | dovy run | output matches |
| `examples/03-state-that-changes-over-time` | dovy run | output matches |
| `examples/04-state-that-changes-over-time` | dovy run | output matches |
| `examples/05-setting-up-an-object-init` | dovy run | failure matches |
| `examples/06-visibility-what-the-outside-can-see` | dovy run | compiler message matches |
| `examples/07-visibility-what-the-outside-can-see` | dovy run | compiler message matches |
| `examples/08-objects-are-shared-values-are-copied` | dovy run | output matches |
| `examples/09-objects-are-shared-values-are-copied` | dovy run | output matches |
| `examples/10-objects-are-shared-values-are-copied` | dovy run | output matches |
| `examples/11-changing-the-caller-s-data` | dovy run | compiler message matches |
| `examples/12-changing-the-caller-s-data` | dovy run | output matches |
| `examples/13-copies-that-contain-objects` | dovy run | output matches |
| `examples/14-copies-that-contain-objects` | dovy run | output matches |
| `examples/15-values-or-classes` | dovy run | output matches |
| `examples/16-a-bigger-example-a-small-library` | dovy run | output matches |

## ch12-choices-with-enums-and-match

| Program | Checked with | Result |
|---|---|---|
| `examples/01-a-fixed-list-of-choices` | dovy run | output matches |
| `examples/02-a-fixed-list-of-choices` | dovy run | output matches |
| `examples/03-deciding-with-match` | dovy run | output matches |
| `examples/04-deciding-with-match` | dovy run | output matches |
| `examples/05-deciding-with-match` | dovy run | output matches |
| `examples/06-match-on-other-values` | dovy run | output matches |
| `examples/07-match-on-other-values` | dovy run | output matches |
| `examples/08-enums-that-carry-data` | dovy run | output matches |
| `examples/09-enums-that-carry-data` | dovy run | output matches |
| `examples/10-enums-that-carry-data` | dovy run | output matches |
| `examples/11-methods-on-enums` | dovy run | output matches |
| `examples/12-the-compiler-checks-every-case` | dovy run | compiler message matches |
| `examples/13-the-compiler-checks-every-case` | dovy run | compiler message matches |
| `examples/14-two-familiar-choices` | dovy run | output matches |
| `examples/15-two-familiar-choices` | dovy run | output matches |
| `examples/16-a-bigger-example-a-vending-machine` | dovy run | output matches |
| `examples/17-data-that-contains-itself-a-tree` | dovy run | output matches |

## ch13-traits-shared-abilities

| Program | Checked with | Result |
|---|---|---|
| `examples/01-what-an-interface-is` | dovy run | output matches |
| `examples/02-what-an-interface-is` | dovy run | compiler message matches |
| `examples/03-abilities-with-a-default` | dovy run | output matches |
| `examples/04-one-piece-of-code-many-types` | dovy run | output matches |
| `examples/05-one-piece-of-code-many-types` | dovy run | output matches |
| `examples/06-traits-you-already-use` | dovy run | output matches |
| `examples/07-traits-you-already-use` | dovy run | output matches |
| `examples/08-generics-one-function-for-every-type` | dovy run | output matches |
| `examples/09-asking-t-for-an-ability` | dovy run | output matches |
| `examples/10-asking-t-for-an-ability` | dovy run | output matches |
| `examples/11-generic-types` | dovy run | output matches |
| `examples/12-a-bigger-example-notifications` | dovy run | output matches |

## ch14-organizing-your-code

| Program | Checked with | Result |
|---|---|---|
| `project-recipes` | dovy test, dovy run | output matches |

## ch15-testing-your-code

| Program | Checked with | Result |
|---|---|---|
| `examples/01-your-first-test` | dovy test | output matches |
| `examples/02-your-first-test` | dovy test | output matches |
| `examples/03-when-a-test-fails` | dovy test | failure matches |
| `examples/04-when-a-test-fails` | dovy test | failure matches |
| `examples/05-when-a-test-fails` | dovy test | failure matches |
| `examples/06-what-to-test` | dovy test | output matches |
| `examples/07-what-to-test` | dovy test | output matches |
| `examples/08-tests-see-private-members` | dovy test | output matches |
| `examples/09-testing-types-and-objects` | dovy test | output matches |
| `examples/10-test-first` | dovy test | compiler message matches: the book prints the start of the message |
| `examples/11-test-first` | dovy test | failure matches |
| `examples/12-test-first` | dovy test | output matches |

## ch16-files-and-text

| Program | Checked with | Result |
|---|---|---|
| `examples/01-reading-and-writing-a-whole-file` | dovy run | output matches |
| `examples/02-reading-and-writing-a-whole-file` | dovy run | failure matches |
| `examples/03-lines` | dovy run | output matches |
| `examples/04-lines` | dovy run | output matches |
| `examples/05-keeping-a-file-open-use` | dovy run | output matches |
| `examples/06-splitting-text` | dovy run | output matches |
| `examples/07-parsing-numbers` | dovy run | output matches |
| `examples/08-parsing-numbers` | dovy run | output matches |
| `examples/09-reading-a-data-file` | dovy run | output matches |
| `examples/10-reading-a-data-file` | dovy run | output matches |
| `examples/11-json` | dovy run | output matches |
| `examples/12-json` | dovy run | output matches |
| `examples/13-json` | dovy run | output matches |
| `examples/14-choosing-what-to-do-with-an-error` | dovy run | output matches |
| `examples/15-running-dovy-scripts-from-a-program` | dovy run | output matches |
| `examples/16-finding-a-pattern-in-text` | dovy run | output matches |

## ch17-doing-several-things-at-once

| Program | Checked with | Result |
|---|---|---|
| `examples/01-concurrency-and-fibers` | dovy run | output matches |
| `examples/02-starting-a-task-async-and-await` | dovy run | output matches |
| `examples/03-starting-a-task-async-and-await` | dovy run | output matches |
| `examples/04-many-tasks-at-once` | dovy run | output matches |
| `examples/05-many-tasks-at-once` | dovy run | output matches |
| `examples/06-tasks-are-structured` | dovy run | output matches |
| `examples/07-tasks-are-structured` | dovy run | output matches |
| `examples/08-sharing-data-safely` | dovy run | compiler message matches |
| `examples/09-sharing-data-safely` | dovy run | output matches |
| `examples/10-channels` | dovy run | output matches |
| `examples/11-channels` | dovy run | output matches |
| `examples/12-giving-up-after-a-while` | dovy run | output matches |
| `examples/13-why-there-are-no-async-functions` | dovy run | output matches |
| `examples/14-jobs-on-a-schedule` | dovy run | output matches |
| `examples/15-jobs-on-a-schedule` | dovy check (runs until stopped) | checks |

## ch18-project-a-todo-app

| Program | Checked with | Result |
|---|---|---|
| `project-todo` | dovy test, dovy run, dovy run -- add buy milk, dovy run -- add call Ada, dovy run -- add water the plants, dovy run -- done 2, dovy run -- remove 1, dovy run -- done 9, dovy run -- fly | output matches |
| `project-window` | dovy check (runs until stopped) | checks |

## ch19-project-a-small-web-service

| Program | Checked with | Result |
|---|---|---|
| `project-helloweb` | dovy check (server) | checks |
| `project-flower` | dovy check (server) | checks |
| `project-notes` | dovy check, dovy test (server) | checks: ok. 2 passed, 0 failed |

## appendix-c-common-mistakes

| Program | Checked with | Result |
|---|---|---|
| `examples/01-a-misspelled-name` | dovy run | compiler message matches |
| `examples/02-adding-a-number-to-text` | dovy run | compiler message matches |
| `examples/03-changing-a-let` | dovy run | compiler message matches |
| `examples/04-mixing-whole-and-decimal-numbers` | dovy run | compiler message matches |
| `examples/05-writing-or` | dovy run | compiler message matches |
| `examples/06-using-a-value-that-may-be-missing` | dovy run | compiler message matches |
| `examples/07-an-empty-list-with-no-type` | dovy run | compiler message matches |
| `examples/08-a-match-that-forgets-a-case` | dovy run | compiler message matches |
| `examples/09-forgetting-pub` | dovy run | compiler message matches |
| `examples/10-using-in-a-function-that-cannot-pass-an-error-on` | dovy run | compiler message matches |
| `examples/11-ignoring-a-result` | dovy run | compiler message matches |
| `examples/12-ignoring-a-result` | dovy run | output matches |
| `examples/13-reading-past-the-end-of-a-list` | dovy run | failure matches |
| `examples/14-reading-past-the-end-of-a-list` | dovy run | output matches |
| `examples/15-one-turn-too-few` | dovy run | output matches |
| `examples/16-a-division-that-loses-its-fraction` | dovy run | output matches |
| `examples/17-a-result-that-is-thrown-away` | dovy run | output matches |
| `examples/18-a-loop-that-never-ends` | dovy run | output matches |
| `examples/19-a-function-that-calls-itself-forever` | dovy run | failure matches |
| `examples/20-changing-a-copy-and-expecting-the-original-to-ch` | dovy run | output matches |
| `examples/21-comparing-decimal-numbers-with` | dovy run | output matches |
| `examples/22-a-channel-that-is-never-closed` | dovy run | failure matches |

## ch00-preface

| Program | Checked with | Result |
|---|---|---|
| `solutions/P.1-a-fourth-guest` | dovy run | output matches |

## ch00-setting-up

| Program | Checked with | Result |
|---|---|---|
| `solutions/00.1-your-own-warmup-project` | dovy run | output matches |

## ch01-what-is-a-program

| Program | Checked with | Result |
|---|---|---|
| `solutions/01.1-a-second-project` | dovy run | output matches |
| `solutions/01.2-greet-yourself` | dovy run | output matches |
| `solutions/01.3-an-event-poster` | dovy run | output matches |
| `solutions/01.4-building-without-running` | dovy run | output matches |
| `solutions/01.5-the-poster-as-a-script` | dovy run | output matches |
| `solutions/01.6-breaking-the-program-on-purpose/part-1` | dovy run | compiler message matches |
| `solutions/01.6-breaking-the-program-on-purpose/part-2` | dovy run | compiler message matches |
| `solutions/01.6-breaking-the-program-on-purpose/part-3` | dovy run | compiler message matches |

## ch02-values-and-variables

| Program | Checked with | Result |
|---|---|---|
| `solutions/02.1-three-values-about-you` | dovy run | output matches |
| `solutions/02.2-three-let-variables/part-1` | dovy run | output matches |
| `solutions/02.2-three-let-variables/part-2` | dovy run | compiler message matches |
| `solutions/02.3-a-bank-account` | dovy run | output matches |
| `solutions/02.4-hours-in-four-weeks` | dovy run | output matches |
| `solutions/02.5-better-names` | dovy run | output matches |
| `solutions/02.6-a-pet-with-annotations` | dovy run | output matches |
| `solutions/02.7-a-bool-that-is-not-one/part-1` | dovy run | compiler message matches |
| `solutions/02.7-a-bool-that-is-not-one/part-2` | dovy run | output matches |
| `solutions/02.7-a-bool-that-is-not-one/part-3` | dovy run | output matches |
| `solutions/02.8-yellow-cards-and-the-club-s-name` | dovy run | output matches |

## ch03-numbers-and-text

| Program | Checked with | Result |
|---|---|---|
| `solutions/03.1-a-family-at-the-cinema` | dovy run | output matches |
| `solutions/03.2-predicting-divisions` | dovy run | output matches |
| `solutions/03.3-flour-for-six` | dovy run | output matches |
| `solutions/03.4-a-labelled-profile-card` | dovy run | output matches |
| `solutions/03.5-cleaning-messy-text` | dovy run | output matches |
| `solutions/03.6-twenty-percent-between-three` | dovy run | output matches |

## ch04-making-decisions

| Program | Checked with | Result |
|---|---|---|
| `solutions/04.1-comparing-a-temperature` | dovy run | output matches |
| `solutions/04.2-free-delivery` | dovy run | output matches |
| `solutions/04.3-from-score-to-verdict` | dovy run | output matches |
| `solutions/04.4-values-chosen-by-if` | dovy run | output matches |
| `solutions/04.5-seasons-with-match` | dovy run | output matches |
| `solutions/04.6-a-fourth-question-and-a-percentage` | dovy run | output matches, with the input typed |

## ch05-repeating-things

| Program | Checked with | Result |
|---|---|---|
| `solutions/05.1-doubling-savings` | dovy run | output matches |
| `solutions/05.2-the-table-of-7-and-a-sum-of-squares` | dovy run | output matches |
| `solutions/05.3-a-remainder-of-1-everywhere` | dovy run | output matches |
| `solutions/05.4-a-square-and-its-border` | dovy run | output matches |
| `solutions/05.5-a-random-secret-and-seven-tries` | dovy check (random) | checks |

## ch06-functions

| Program | Checked with | Result |
|---|---|---|
| `solutions/06.1-a-divider-function` | dovy run | output matches |
| `solutions/06.2-a-triangle-of-plus-signs` | dovy run | output matches |
| `solutions/06.3-an-average-and-a-grade` | dovy run | output matches |
| `solutions/06.4-formatting-a-price` | dovy run | output matches |
| `solutions/06.5-where-doubled-lives/part-1` | dovy run | compiler message matches |
| `solutions/06.5-where-doubled-lives/part-2` | dovy run | output matches |
| `solutions/06.6-shop-receipts` | dovy run | output matches |
| `solutions/06.7-a-recursive-power` | dovy run | output matches |

## ch07-lists-maps-and-sets

| Program | Checked with | Result |
|---|---|---|
| `solutions/07.1-changing-a-list-of-cities` | dovy run | output matches |
| `solutions/07.2-a-week-of-temperatures` | dovy run | output matches |
| `solutions/07.3-prices-with-lambdas` | dovy run | output matches |
| `solutions/07.4-counting-with-a-test` | dovy run | output matches |
| `solutions/07.5-seats-in-a-cinema` | dovy run | output matches |
| `solutions/07.6-a-price-list` | dovy run | output matches |
| `solutions/07.7-two-clubs` | dovy run | output matches |
| `solutions/07.8-palindromes-and-letter-counts` | dovy run | output matches |
| `solutions/07.9-letters-and-low-marks` | dovy run | output matches |
| `solutions/07.10-the-way-back` | dovy run | output matches |

## ch08-when-a-value-is-missing

| Program | Checked with | Result |
|---|---|---|
| `solutions/08.1-a-key-that-is-not-there/part-1` | dovy run | output matches |
| `solutions/08.1-a-key-that-is-not-there/part-2` | dovy run | compiler message matches |
| `solutions/08.2-next-year-s-age` | dovy run | output matches, with the input typed |
| `solutions/08.3-describing-a-score` | dovy run | output matches |
| `solutions/08.4-emails-in-capitals` | dovy run | output matches |
| `solutions/08.5-a-total-or-nothing` | dovy run | output matches |
| `solutions/08.6-the-first-frost` | dovy run | output matches |
| `solutions/08.7-the-smallest-and-largest-numbers` | dovy run | output matches, with the input typed |

## ch09-handling-errors

| Program | Checked with | Result |
|---|---|---|
| `solutions/09.1-missing-value-error-or-failure` | dovy run | failure matches |
| `solutions/09.2-parsing-a-percentage` | dovy run | output matches |
| `solutions/09.3-a-grade-from-text` | dovy run | output matches |
| `solutions/09.4-days-between-two-dates` | dovy run | output matches |
| `solutions/09.5-valid-and-refused-ages` | dovy run | output matches |
| `solutions/09.6-every-way-duration-can-go-wrong` | dovy run | output matches |
| `solutions/09.7-the-remainder-a-limit-and-counted-mistakes` | dovy run | output matches, with the input typed |

## ch10-your-own-types-values

| Program | Checked with | Result |
|---|---|---|
| `solutions/10.1-types-written-out/part-1` | dovy run | output matches |
| `solutions/10.1-types-written-out/part-2` | dovy run | compiler message matches |
| `solutions/10.2-a-pet-type` | dovy run | output matches |
| `solutions/10.3-five-pets-in-a-list` | dovy run | output matches |
| `solutions/10.4-a-greeting-a-property-and-show` | dovy run | output matches |
| `solutions/10.5-copies-of-a-pet` | dovy run | output matches |
| `solutions/10.6-a-temperature-that-checks-itself` | dovy run | failure matches |
| `solutions/10.7-the-next-birthday` | dovy run | output matches |
| `solutions/10.8-a-discount-on-the-receipt` | dovy run | output matches |

## ch11-objects-and-classes

| Program | Checked with | Result |
|---|---|---|
| `solutions/11.1-resetting-the-counter` | dovy run | output matches |
| `solutions/11.2-a-lift` | dovy run | output matches |
| `solutions/11.3-a-lamp-with-a-history` | dovy run | output matches |
| `solutions/11.4-a-thermostat-target-readable-from-outside/part-1` | dovy run | output matches |
| `solutions/11.4-a-thermostat-target-readable-from-outside/part-2` | dovy run | compiler message matches |
| `solutions/11.5-emptying-an-account-and-a-purse` | dovy run | output matches |
| `solutions/11.6-copied-lists-and-a-list-that-grows` | dovy run | output matches |
| `solutions/11.7-a-canvas-of-colours` | dovy run | output matches |
| `solutions/11.8-loans-of-a-reader` | dovy run | output matches |

## ch12-choices-with-enums-and-match

| Program | Checked with | Result |
|---|---|---|
| `solutions/12.1-sizes` | dovy run | output matches |
| `solutions/12.2-is-it-the-weekend` | dovy run | output matches |
| `solutions/12.3-grades` | dovy run | output matches |
| `solutions/12.4-deliveries` | dovy run | output matches |
| `solutions/12.5-the-next-day` | dovy run | output matches |
| `solutions/12.6-a-new-way-to-pay/part-1` | dovy run | compiler message matches |
| `solutions/12.6-a-new-way-to-pay/part-2` | dovy run | output matches |
| `solutions/12.7-a-safe-division` | dovy run | output matches |
| `solutions/12.8-restocking-the-machine` | dovy run | output matches |
| `solutions/12.9-counting-files` | dovy run | output matches |

## ch13-traits-shared-abilities

| Program | Checked with | Result |
|---|---|---|
| `solutions/13.1-a-describable-trait` | dovy run | output matches |
| `solutions/13.2-a-default-shout` | dovy run | output matches |
| `solutions/13.3-printing-a-mixed-list` | dovy run | output matches |
| `solutions/13.4-subtracting-money` | dovy run | output matches |
| `solutions/13.5-repeating-any-item` | dovy run | output matches |
| `solutions/13.6-a-pigeon-notifier` | dovy run | output matches |

## ch14-organizing-your-code

| Program | Checked with | Result |
|---|---|---|
| `solutions/14.1-a-shopping-list-in-its-own-file` | dovy run | output matches |
| `solutions/14.2-a-timing-package/variant-1` | dovy run | output matches |
| `solutions/14.2-a-timing-package/variant-2` | dovy run | output matches |
| `solutions/14.3-a-pantry-report` | dovy run | output matches |
| `solutions/14.4-a-private-round/variant-1` | dovy run | output matches |
| `solutions/14.4-a-private-round/variant-2` | dovy run | compiler message matches |
| `solutions/14.5-a-documented-function-and-an-example-that-lies` | dovy test | output matches |
| `solutions/14.6-a-greetings-library` | dovy run | output matches |

## ch15-testing-your-code

| Program | Checked with | Result |
|---|---|---|
| `solutions/15.1-testing-square-and-isvowel` | dovy test | output matches |
| `solutions/15.2-fixing-isleapyear` | dovy test | output matches |
| `solutions/15.3-initials` | dovy test | output matches |
| `solutions/15.4-clearing-the-cart` | dovy test | output matches |
| `solutions/15.5-the-word-password-is-always-weak/part-1` | dovy test | failure matches |
| `solutions/15.5-the-word-password-is-always-weak/part-2` | dovy test | output matches |
| `solutions/15.6-tests-in-their-own-file` | dovy test, dovy test vowel | output matches |

## ch16-files-and-text

| Program | Checked with | Result |
|---|---|---|
| `solutions/16.1-hello-from-a-file` | dovy run | output matches |
| `solutions/16.2-a-to-do-file-that-grows` | dovy run | output matches |
| `solutions/16.3-fruit-counts` | dovy run | output matches |
| `solutions/16.4-parsing-a-price` | dovy run, dovy test | output matches |
| `solutions/16.5-comments-and-saving-scores` | dovy run | output matches |
| `solutions/16.6-tags-on-contacts` | dovy run | output matches |
| `solutions/16.7-load-or-start-empty` | dovy run | output matches |
| `solutions/16.8-a-script-with-a-typo` | dovy run | output matches |
| `solutions/16.9-order-numbers` | dovy run | output matches |

## ch17-doing-several-things-at-once

| Program | Checked with | Result |
|---|---|---|
| `solutions/17.1-boiling-one-pot-at-a-time` | dovy run | output matches |
| `solutions/17.2-three-pots-at-once` | dovy run | output matches |
| `solutions/17.3-six-pages-with-parmap` | dovy run | output matches |
| `solutions/17.4-pages-that-fail-or-not/part-1` | dovy run | output matches |
| `solutions/17.4-pages-that-fail-or-not/part-2` | dovy run | output matches |
| `solutions/17.5-counting-visitors` | dovy run | output matches |
| `solutions/17.6-sum-of-squares-through-a-channel` | dovy run | output matches |
| `solutions/17.7-downloads-against-the-clock` | dovy run | output matches |
| `solutions/17.8-the-slowest-download` | dovy run | output matches |
| `solutions/17.9-every-mistake-in-the-table/part-1` | dovy run | compiler message matches |
| `solutions/17.9-every-mistake-in-the-table/part-2` | dovy run | compiler message matches |
| `solutions/17.9-every-mistake-in-the-table/part-3` | dovy run | compiler message matches |
| `solutions/17.9-every-mistake-in-the-table/part-4` | dovy run | output matches |
| `solutions/17.9-every-mistake-in-the-table/part-5` | dovy run | compiler message matches |
| `solutions/17.9-every-mistake-in-the-table/part-6` | dovy run | compiler message matches |
| `solutions/17.9-every-mistake-in-the-table/part-7` | dovy run | failure matches |
| `solutions/17.9-every-mistake-in-the-table/part-8` | dovy run | failure matches |
| `solutions/17.9-every-mistake-in-the-table/part-9` | dovy run | failure matches |
| `solutions/17.10-two-reminders` | dovy run | output matches |

## ch18-project-a-todo-app

| Program | Checked with | Result |
|---|---|---|
| `solutions/18.1-a-title-of-several-words` | dovy test | output matches |
| `solutions/18.2-testing-remove` | dovy test | output matches |
| `solutions/18.3-rm-for-remove` | dovy test | output matches |
| `solutions/18.4-a-damaged-file` | dovy test | output matches |
| `solutions/18.5-only-what-is-left-to-do` | dovy test, dovy run -- add buy milk, dovy run -- add call Ada, dovy run -- add water the plants, dovy run -- done 2, dovy run, dovy run -- all | output matches |
| `solutions/18.6-clearing-done-tasks-test-first` | dovy test, dovy run -- add buy milk, dovy run -- add call Ada, dovy run -- add water the plants, dovy run -- done 1, dovy run -- done 3, dovy run -- clear, dovy run -- all | output matches |

## ch19-project-a-small-web-service

| Program | Checked with | Result |
|---|---|---|
| `solutions/19.1-adding-two-numbers` | dovy check (server) | checks |
| `solutions/19.2-counting-the-notes` | dovy check, dovy test (server) | checks: ok. 2 passed, 0 failed |
| `solutions/19.3-notes-that-survive-a-restart` | dovy check, dovy test (server) | checks: ok. 4 passed, 0 failed |
| `solutions/19.4-testing-delete` | dovy check, dovy test (server) | checks: ok. 3 passed, 0 failed |
| `solutions/19.5-a-to-do-web-service` | dovy check, dovy test (server) | checks: ok. 7 passed, 0 failed |
