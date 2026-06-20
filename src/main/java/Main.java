if (input.equals("exit")) {
    break;
} else if (input.equals("pwd")) {
    System.out.println(System.getProperty("user.dir"));
} else if (input.startsWith("echo ")) {
    System.out.println(input.substring(5));
} else if (input.startsWith("type ")) {
    String cmd = input.substring(5);

    if (cmd.equals("echo") || cmd.equals("exit") || cmd.equals("type") || cmd.equals("pwd")) {
        System.out.println(cmd + " is a shell builtin");
    } else {
        File executable = findExecutable(cmd);

        if (executable != null) {
            System.out.println(cmd + " is " + executable.getAbsolutePath());
        } else {
            System.out.println(cmd + ": not found");
        }
    }
}