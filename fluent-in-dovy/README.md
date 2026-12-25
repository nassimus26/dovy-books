# Fluent in Dovy: the code

This folder accompanies the book *Fluent in Dovy*. It holds every complete program the book prints and the projects its chapters build, as files you can open and run.

The book teaches by porting: beside a Dovy program, the listing in Java, Python or another language that the book prints before it is kept as a reference file.

[CHECKED.md](CHECKED.md) records the results for `dovy 0.5.1` and lists any additional tools or services needed to run individual examples.

Every command example below starts from the folder that holds this README.

## Running a file

Start with this standalone program. Go to its folder and run it by name:

```sh
cd ch02-a-syntax-tour/examples
dovy run 01-one-program-three-languages.dovy
```

Beside a program, `name.expected.txt` holds what the book shows it prints.

## Running a project

A folder with a `dovy.toml` is a project: the files under its `src/` belong together and make one program. They are not run one by one. Go into the project folder, then run it, or run its tests:

```sh
cd ch19-porting-a-real-application/project-logsum
dovy run -- access.log
dovy test
```

Its `expected.txt` holds what the book shows. When the book shows several commands, the lines starting with `$` are the commands and the lines below them are their output. The time at the end of a test report changes at each run. A program with `test` blocks is a project even when it is one file, because `dovy test` works in a project.

A project that uses a library of its own holds both side by side:

```sh
cd ch01-the-toolchain/project-wordcount/wordcount
dovy run
```

A web service keeps running until you press Ctrl-C; when the book shows `curl` commands, its `expected.txt` has them, to send from a second terminal.

## Programs that fail on purpose

The book shows some programs to explain a compiler message or a failure. They are here too, and end with a comment that says so, such as:

```
// This program does not compile on purpose: see the expected message.
```

That comment is the only line added to the book's code, and it is the last line of the file, so every line number in a message is the one the book shows. The messages in the expected files are those of the book, which names the file its own way (`src/main.dovy` in a project, or a short name such as `app.dovy`). Run by name, a loose file shows its own name in those places; the rest of the message is the same.

The Chapter 19 inventory project also demonstrates an error. Its last request deliberately uses the unknown SKU `Z-9`, so `dovy run` exits with status 1. Run `dovy test` separately to check all five tests.

## The originals

`name.original.java`, `name.original.py` and the like (in a project folder, `original.java`) are the listings in another language that the book prints before the Dovy program: the code it is the port of, or the habit it replaces. They are the originals as the book prints them, often a few lines and not whole programs. They are not run by this package.

## Programs that need something else

Some programs call Python, Go, Rust or Java code, talk to a database server, or are pages for the page server. They are here as the book prints them. [CHECKED.md](CHECKED.md) names what each one needs.

## Layout

```text
chNN-chapter-name/
    examples/               the programs of the chapter, in reading order
        03-heading.dovy             a program
        03-heading.expected.txt     what it prints
        03-heading.original.java    the listing it is the port of
        name.dovy                   a script the chapter names, read by other programs
    project-name/           a project the chapter builds, as the chapter leaves it
        dovy.toml
        .gitignore
        src/
        expected.txt
```

## Licence

The code in this repository is part of the book series *Dovy: Code Without
Compromise* by Nassim MOUALEK, licensed under CC BY-NC-ND 4.0 with two
additional permissions: you may use, change and reuse the code in your own
programs, and machine-learning models may learn Dovy from it. Publications
based on these files and commercial use of them need written permission, on
the same terms as the Dovy documentation. The full text is in
[LICENSE.md](LICENSE.md).
