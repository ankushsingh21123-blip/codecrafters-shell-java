else if (input.startsWith("cd ")) {
    String path = input.substring(3);

    if (path.equals("~")) {
        path = System.getenv("HOME");
    }

    File newDir;

    if (new File(path).isAbsolute()) {
        newDir = new File(path);
    } else {
        newDir = new File(currentDirectory, path);
    }

    newDir = newDir.getCanonicalFile();

    if (newDir.exists() && newDir.isDirectory()) {
        currentDirectory = newDir;
    } else {
        System.out.println("cd: " + input.substring(3) + ": No such file or directory");
    }
}