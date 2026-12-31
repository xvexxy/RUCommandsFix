package rucommands;

public final class Fix {
    private static final String RU = "йцукенгшщзхъфывапролджэячсмитьбюё";
    private static final String EN = "qwertyuiop[]asdfghjkl;'zxcvbnm,.`";
    private Fix() {}

    public static String fix(String command) {
        int end = 0;
        while (end < command.length() && !Character.isWhitespace(command.charAt(end))) end++;
        StringBuilder result = new StringBuilder(command.length());
        for (int i = 0; i < end; i++) {
            char original = command.charAt(i);
            char c = Character.toLowerCase(original);
            int p = RU.indexOf(c);
            if (p >= 0) result.append(EN.charAt(p));
            else result.append(switch (c) {
                case 'і' -> 's';
                case 'ї' -> ']';
                case 'є' -> '\'';
                case 'ґ' -> '\\';
                default -> original;
            });
        }
        String name = result.toString();
        String args = command.substring(end);
        if (args.isEmpty()) return name;
        String key = name.substring(name.lastIndexOf(':') + 1).toLowerCase(java.util.Locale.ROOT);
        return switch (key) {
            case "search","msg","tell","w","m","whisper","pm","r","reply","say","me","mail",
                 "helpop","report","login","l","register","reg","changepassword",
                 "home","sethome","delhome","rename","broadcast","tellraw","teammsg","tm" -> name + args;
            default -> {
                StringBuilder out = new StringBuilder(name);
                java.util.regex.Matcher words = java.util.regex.Pattern.compile("\\S+").matcher(args);
                int pos = 0;
                int firstArgument = 0;
                while (firstArgument < args.length() && Character.isWhitespace(args.charAt(firstArgument))) {
                    firstArgument++;
                }
                while (words.find()) {
                    String word = fix(words.group());
                    out.append(args, pos, words.start()).append(word);
                    pos = words.end();
                    // The first auction subcommand may be typed in either layout.
                    // Its search query is literal text, so preserve it verbatim.
                    if (words.start() == firstArgument && isAuctionCommand(key)
                            && word.equalsIgnoreCase("search")) {
                        break;
                    }
                }
                yield out.append(args.substring(pos)).toString();
            }
        };
    }

    private static boolean isAuctionCommand(String key) {
        return switch (key) {
            case "ah", "auction", "auctionhouse", "auc", "market", "shop" -> true;
            default -> false;
        };
    }

    public static String fixInput(String input) {
        if (input.length() < 2) return input;
        char prefix = input.charAt(0);
        if (prefix != '/' && prefix != '.') return input;
        String command = fix(input.substring(1));
        if (prefix == '.') {
            // A dot immediately before a command is a slash alias.
            // Do not reinterpret an ellipsis, isolated dot, or dot followed by whitespace.
            int end = 0;
            while (end < command.length() && !Character.isWhitespace(command.charAt(end))) end++;
            if (!command.substring(0, end).matches("[a-zA-Z_][a-zA-Z0-9_:.\\-]*")) return input;
        }
        return "/" + command;
    }
}
