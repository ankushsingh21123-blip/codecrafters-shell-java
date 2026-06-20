else if (input.startsWith("cd ")) {
    String path = input.substring(3);

    File newDir = new File(path);

    if (newDir.exists() && newDir.isDirectory()) {
        currentDirectory = newDir;
    } else {
        System.out.println("cd: " + path + ": No such file or directory");
    }
}