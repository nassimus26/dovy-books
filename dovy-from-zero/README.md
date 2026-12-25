# Dovy from Zero: the code

This folder accompanies the book *Dovy from Zero*. It holds every complete program the book prints, the projects its chapters build, and the solution of every exercise, as files you can open and run.

[CHECKED.md](CHECKED.md) records the results for `dovy 0.5.1` and lists any additional tools or services needed to run individual examples.

Every command example below starts from the folder that holds this README.

## Running a file

Start with this standalone program. Go to its folder and run it by name:

```sh
cd ch01-what-is-a-program/examples
dovy run 01-reading-your-first-program.dovy
```

Beside a program, `name.expected.txt` holds what the book shows it prints.
`name.stdin.txt` holds the lines typed at the keyboard when the program asks questions. To answer with those lines instead of typing:

```sh
cd ch04-making-decisions/examples
dovy run 16-putting-it-together-a-quiz.dovy < 16-putting-it-together-a-quiz.stdin.txt
```

Typed this way, the answers do not show on the screen, so the output has the questions without them.

## Running a project

A folder with a `dovy.toml` is a project: the files under its `src/` belong together and make one program. They are not run one by one. Go into the project folder, then run it, or run its tests:

```sh
cd ch18-project-a-todo-app/project-todo
dovy run -- add buy milk
dovy test
```

Its `expected.txt` holds what the book shows. When the book shows several commands, the lines starting with `$` are the commands and the lines below them are their output. The time at the end of a test report changes at each run. A program with `test` blocks is a project even when it is one file, because `dovy test` works in a project.

A project that uses a library of its own holds both side by side:

```sh
cd ch14-organizing-your-code/project-recipes/recipes
dovy run
```

A web service keeps running until you press Ctrl-C; when the book shows `curl` commands, its `expected.txt` has them, to send from a second terminal.

## Programs that fail on purpose

The book shows some programs to explain a compiler message or a failure. They are here too, and end with a comment that says so, such as:

```
// This program does not compile on purpose: see the expected message.
```

That comment is the only line added to the book's code, and it is the last line of the file, so every line number in a message is the one the book shows. The messages in the expected files are those of the book, which names the file its own way (`src/main.dovy` in a project, or a short name such as `app.dovy`). Run by name, a loose file shows its own name in those places; the rest of the message is the same.

## Layout

```text
chNN-chapter-name/
    examples/               the programs of the chapter, in reading order
        03-heading.dovy             a program
        03-heading.expected.txt     what it prints
        03-heading.stdin.txt        what is typed, when it asks
        name.dovy                   a script the chapter names, read by other programs
    project-name/           a project the chapter builds, as the chapter leaves it
        dovy.toml
        .gitignore
        src/
        expected.txt
    solutions/
        NN.M-exercise.dovy          the solution of exercise NN.M, when it is one program
        NN.M-exercise/              or a folder: a project, the parts `part-1`, `part-2`
                                    of an answer in several programs, the versions
                                    `variant-1`, `variant-2` of a project, or a
                                    `README.md` when the answer is an explanation
appendix-c-common-mistakes/
    examples/               the programs of the appendix
```

## Licence

The code in this repository is part of the book series *Dovy: Code Without
Compromise* by Nassim MOUALEK, licensed under CC BY-NC-ND 4.0 with two
additional permissions: you may use, change and reuse the code in your own
programs, and machine-learning models may learn Dovy from it. Publications
based on these files and commercial use of them need written permission, on
the same terms as the Dovy documentation. The full text is in
[LICENSE.md](LICENSE.md).
