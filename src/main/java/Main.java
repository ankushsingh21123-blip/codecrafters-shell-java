private static java.util.List<String> parseArgs(String input) {
    java.util.List<String> args = new java.util.ArrayList<>();
    StringBuilder current = new StringBuilder();
    boolean inSingleQuote = false;

    for (int i = 0; i < input.length(); i++) {
        char c = input.charAt(i);

        if (c == '\'') {
            inSingleQuote = !inSingleQuote;
        } else if (Character.isWhitespace(c) && !inSingleQuote) {
            if (current.length() > 0) {
                args.add(current.toString());
                current.setLength(0);
            }
        } else {
            current.append(c);
        }
    }

    if (current.length() > 0) {
        args.add(current.toString());
    }

    return args;
}