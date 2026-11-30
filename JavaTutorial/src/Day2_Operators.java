public class Day2_Operators {
    public static void main(String[] args)
    {
        int a = 20, b = 6;
        // =============== Arithmatic ===============
        System.out.println("================= Arithmetic ================");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b)); // int division = 3
        System.out.println("a % b = " + (a % b)); // remainder = 2

        //================ Relatinal ====================
        System.out.println("\n=============== Relational =================");
        System.out.println("a > b = " + (a > b));
        System.out.println("a < b = " + (a < b));
        System.out.println("a == b = " + (a == b));
        System.out.println("a != b = " + (a != b));

        //================== Logical ====================
        boolean x = true, y = false;
        System.out.println("\n=========== Logical =========");
        System.out.println("x && y = " + (x && y));
        System.out.println("x || y = " + (x || y));
        System.out.println("!x = " + (!x));

        // ==================== Unary ==================
        int c = 5;
        System.out.println("\n=========== Unary =========");
        System.out.println("c     = " + c);
        System.out.println("c++   = " + (c++));   // 5 (post), phir c=6
        System.out.println("c     = " + c);       // 6
        System.out.println("++c   = " + (++c));   // 7 (pre)
        System.out.println("-c    = " + (-c));
        // ===== 5. ASSIGNMENT + COMPOUND =====
        int d = 10;
        d += 5;   // 15
        d -= 3;   // 12
        d *= 2;   // 24
        d /= 4;   // 6
        d %= 4;   // 2
        System.out.println("\n===== Compound Assignment =====");
        System.out.println("Final d = " + d);

        // ===== 6. TERNARY =====
        int marks = 75;
        String result = (marks >= 40) ? "PASS" : "FAIL";
        System.out.println("\n===== Ternary =====");
        System.out.println("Marks " + marks + " → " + result);

        // ===== 7. BITWISE (advanced, par jaan lo) =====
        System.out.println("\n===== Bitwise =====");
        System.out.println("5 & 3 = " + (5 & 3));   // 1
        System.out.println("5 | 3 = " + (5 | 3));   // 7
        System.out.println("5 ^ 3 = " + (5 ^ 3));   // 6
        System.out.println("~5    = " + (~5));      // -6
        System.out.println("5 << 1 = " + (5 << 1)); // 10
        System.out.println("5 >> 1 = " + (5 >> 1)); // 2
    }
}
