else if (input.startsWith("cd ")) {
    String path = input.substring(3);

    File newDir;

    if (path.equals("~")) {
        newDir = new File(System.getenv("HOME"));
    } else if (new File(path).isAbsolute()) {
        newDir = new File(path);
    } else {
        newDir = new File(currentDirectory, path);
    }

    newDir = newDir.getCanonicalFile();

    if (newDir.exists() && newDir.isDirectory()) {
        currentDirectory = newDir;
    } else {
        System.out.println("cd: " + path + ": No such file or directory");
    }
}