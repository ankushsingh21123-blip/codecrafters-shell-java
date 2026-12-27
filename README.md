[![progress-banner](https://backend.codecrafters.io/progress/shell/da06073b-6fa6-491d-9c94-dff1d039b5b5)](https://app.codecrafters.io/users/ankushsingh21123-blip?r=2qF)

# A small shell in Java

[Follow a redirection example](https://ankushsingh21123-blip.github.io/codecrafters-shell-java/) in your browser. This walkthrough uses a fixed sample session.

Run the shell with JDK 26 from the repository root in a local terminal.

    java src/main/java/Main.java

Try echo, pwd, cd, type and jobs. The shell also handles quoted arguments, pipelines, external programs, background jobs, and separate output and error files. Use a scratch folder for experiments. The > operator replaces a file while >> appends.

## Regression checks

With Python 3 and JDK 26 on PATH, run the following command.

    python tests/shell_test.py

The tests compile Main.java in a temporary folder and check relative output after changing directories, absolute paths, error redirection, missing HOME and recovery after a failed write.

## Challenge

Based on the
["Build Your Own Shell" Challenge](https://app.codecrafters.io/courses/shell/overview).

In this challenge, you'll build your own POSIX compliant shell that's capable of
interpreting shell commands, running external programs and builtin commands like
cd, pwd, echo and more. Along the way, you'll learn about shell command parsing,
REPLs, builtin commands, and more.

**Note**: If you're viewing this repo on GitHub, head over to
[codecrafters.io](https://codecrafters.io) to try the challenge.

# Passing the first stage

The entry point for your `shell` implementation is in `src/main/java/Main.java`.
Study and uncomment the relevant code, then run the command below to execute the
tests on our servers:

```sh
codecrafters submit
```

Time to move on to the next stage!

# Stage 2 & beyond

Note: This section is for stages 2 and beyond.

1. Ensure you have `mvn` installed locally
1. Run `./your_program.sh` to run your program, which is implemented in
   `src/main/java/Main.java`.
1. Run `codecrafters submit` to submit your solution to CodeCrafters. Test
   output will be streamed to your terminal.
