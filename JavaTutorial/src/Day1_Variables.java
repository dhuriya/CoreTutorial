public class Day1_Variables {
    public static void main(String[] args)
    {
        // ================== Primitive Data Types ===================
        byte age = 20;                      // 1 byte (-128 to 127)
        short semester = 4;                 // 2 bytes (-32,768 to 32, 767)
        int rollNumber = 101;               // 4 bytes 
        long phoneNumber = 7985293356L;     // 8 bytes (L suffix important)
        float attendance = 85.5f;           // 4 bytes (f suffix important)
        double percentage = 78.65;          // 8 bytes (default decimal)
        char section = 'B';                 // 2 bytes (single quotes)
        boolean isPassed = true;            // 1 bit

        // ==================== 2. Non- Primitive(Reference) ==================
        String name = "Rahul"; 
        // ========= Print All
        System.out.println("============Student Details==========");
        System.out.println("Name                : " + name);
        System.out.println("Roll No             : "+ rollNumber);
        System.out.println("Age                 : "+ age);
        System.out.println("Semester            : "+ semester);
        System.out.println("Phone               : "+ phoneNumber);
        System.out.println("Attendance          : "+ attendance);
        System.out.println("Percentage          : "+ percentage);
        System.out.println("Section             : "+ section);
        System.err.println("Pass                : "+ isPassed);
        //=============== Literals =========================
        int decimalLit = 100;
        int binaryLit = 0b100;
        int octLit = 012;
        int hexLit = 0xA;
        int uderscore = 1_00_000;
        char charLit = 'J';
        String strLit = "Java";
        boolean boolLit = false;
        System.out.println("\n============ Literals ====================");
        System.out.println("Decimal                 : " + decimalLit);
        System.out.println("Binary                  : " + binaryLit);
        System.out.println("Octal                   : " + octLit);
        System.out.println("Hexa                    : " + hexLit);
        System.out.println("Uderscore               : " + uderscore);
        System.out.println("Char                    : " + charLit);
        System.out.println("String                  : " + strLit);
        System.out.println("Boolean                 : " + boolLit);
        // ===== 5. DEFAULT VALUES (local variables must be initialized) =====
        // int x;  // ERROR: variable x might not have been initialized
        int x = 0; // OK
        System.out.println("\nInitialized x = " + x);
        //javac JavaTutorial/src/Day1_Variables.java
        //java -cp JavaTutorial/src Day1_Variables
    }
}
