else if (command.equals("type")) {
    String cmd = parts.get(1);

    switch (cmd) {
        case "echo":
        case "exit":
        case "pwd":
        case "cd":
        case "type":
            System.out.println(cmd + " is a shell builtin");
            break;
        default:
            System.out.println(cmd + ": not found");
    }
}