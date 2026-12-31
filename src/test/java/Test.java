import rucommands.Fix;
public class Test {
    public static void main(String[] args) {
        String[][] tests = {
            {"/ah search талисман крушителя", "/ah search талисман крушителя"},
            {".фр ыуфкср талисман крушителя", "/ah search талисман крушителя"},
            {".фр іуфкср талісман руйнівника", "/ah search талісман руйнівника"},
            {".ah search меч Незерита", "/ah search меч Незерита"},
            {".фр search талисман", "/ah search талисман"},
            {"/ah  ыуфкср  талисман  крушителя ", "/ah  search  талисман  крушителя "},
            {"/ah search diamond sword", "/ah search diamond sword"},
            {".фр ыуфкср", "/ah search"},
            {".фр ыуфкср ", "/ah search "},
            {"/ah search 100000", "/ah search 100000"},
            {"/ah search \"меч крушителя\"", "/ah search \"меч крушителя\""},
            {"/auction search меч", "/auction search меч"},
            {"/plugin:ah search щит", "/plugin:ah search щит"},
            {".ыуфкср талісман", "/search талісман"},
            {"/ah sell 100000", "/ah sell 100000"},
            {".фр ыудд 100000", "/ah sell 100000"}, {"/фр іудд 100000","/ah sell 100000"},
            {".ah  ыудд 123", "/ah  sell 123"}, {".цфкз ызфцт","/warp spawn"},
            {".фр ыудд фис 10","/ah sell abc 10"}, {"/login пароль","/login пароль"},
            {".ауув", "/feed"}, {"/ауув", "/feed"}, {".feed", "/feed"},
            {".ызфцт", "/spawn"}, {".ізфцт", "/spawn"},
            {"/дыше", "/lsit"}, {".дшіе", "/list"},
            {".ьып Steve привіт!", "/msg Steve привіт!"},
            {".ьіп Steve Привіт, як справи?", "/msg Steve Привіт, як справи?"},
            {"/home дім", "/home дім"}, {"/msg Steve привет", "/msg Steve привет"},
            {"Привіт, друзі!", "Привіт, друзі!"}, {"привет", "привет"},
            {"...привет", "...привет"}, {".", "."}, {". привет", ". привет"},
            {".АУУВ", "/feed"}, {".фр", "/ah"}, {".рщьу", "/home"}, {"/", "/"},
            {".minecraft:help", "/minecraft:help"}
        };
        for (String[] test : tests) {
            String actual = Fix.fixInput(test[0]);
            if (!actual.equals(test[1])) throw new AssertionError(test[0] + " -> " + actual + " != " + test[1]);
            if (!Fix.fixInput(actual).equals(actual)) throw new AssertionError("not idempotent: " + actual);
            System.out.println(test[0] + " -> " + actual);
        }
        System.out.println("Passed " + tests.length + " tests.");
    }
}
