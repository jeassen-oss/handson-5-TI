import java.util.Arrays;

public class MethodsAdvancedPractice {

    // Static variable untuk demonstrasi
    private static int counter = 0;

    // Instance variable untuk demonstrasi
    private String instanceName;

    // Constructor
    public MethodsAdvancedPractice(String name) {
        this.instanceName = name;
        counter++;
    }

    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Methods Advanced
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * method signature, overloading, pass by value/reference, static vs instance methods.
         */

        // ===== METHOD SIGNATURE DAN DECLARATION =====
        System.out.println("=== METHOD SIGNATURE DAN DECLARATION ===");

        // Latihan 1: Memahami komponen method signature
        // - Panggil method dengan signature berbeda untuk melihat perbedaannya
        // - Gunakan method overloading untuk mendemonstrasikan signature

        // Contoh pemanggilan method calculate dengan signature berbeda
        System.out.println("calculate(int,int) = " + calculate(10, 5));
        System.out.println("calculate(double,double) = " + calculate(2.5, 3.7));
        System.out.println("calculate(int,int,int) = " + calculate(1, 2, 3));
        System.out.println("calculate(String,String) = " + calculate("Hello ", "Java"));

        // ===== METHOD OVERLOADING =====
        System.out.println("\n=== METHOD OVERLOADING ===");

        // Latihan 2: Implementasi dan penggunaan method overloading
        // - Panggil semua variasi method calculate yang di-overload
        print(calculate(4, 6));
        print(calculate(4.4, 5.6));
        print(calculate(1, 2, 3));
        print(calculate("Over", "loading"));

        // - Panggil semua variasi method print yang di-overload
        print(123);
        print(45.6);
        print("Hello Overload");
        print(new int[]{1, 2, 3});

        // - Demonstrasikan bagaimana compiler memilih method yang tepat
        print(100); // Memanggil versi int
        print(12.34); // Memanggil versi double

        // ===== STATIC VS INSTANCE METHODS =====
        System.out.println("\n=== STATIC VS INSTANCE METHODS ===");

        // Latihan 3: Perbedaan static dan instance methods
        // - Panggil static method tanpa membuat object
        incrementCounter();
        System.out.println("Counter setelah increment: " + getCounter());

        // - Buat instance object dan panggil instance method
        MethodsAdvancedPractice obj = new MethodsAdvancedPractice("InstanceA");
        obj.displayInfo();

        // - Demonstrasikan akses ke static vs instance variables
        System.out.println("Akses instance name: " + obj.getInstanceName());
        System.out.println("Akses static counter: " + getCounter());

        // - Coba akses instance method dari static context (akan error)
        // displayInfo(); // ← jika ini diaktifkan akan error karena harus lewat objek

        // ===== PASS BY VALUE - PRIMITIVES =====
        System.out.println("\n=== PASS BY VALUE - PRIMITIVES ===");

        // Latihan 4: Demonstrasi pass by value untuk primitive types
        int originalNumber = 10;

        // - Panggil method modifyPrimitive dengan originalNumber
        System.out.println("Sebelum modifyPrimitive: " + originalNumber);
        modifyPrimitive(originalNumber);

        // - Print originalNumber sebelum dan sesudah method call
        System.out.println("Sesudah modifyPrimitive: " + originalNumber);

        // - Jelaskan mengapa nilai tidak berubah
        System.out.println("Nilai tidak berubah karena Java menggunakan pass-by-value, sehingga salinan nilai dikirim ke method.");

        // ===== PASS BY VALUE OF REFERENCE - OBJECTS =====
        System.out.println("\n=== PASS BY VALUE OF REFERENCE - OBJECTS ===");

        // Latihan 5: Demonstrasi pass by value of reference untuk objects
        int[] originalArray = {1, 2, 3, 4, 5};

        // - Print array sebelum modification
        System.out.println("Sebelum modifyArray: " + Arrays.toString(originalArray));

        // - Panggil method modifyArray dengan originalArray
        modifyArray(originalArray);

        // - Print array setelah modification
        System.out.println("Sesudah modifyArray: " + Arrays.toString(originalArray));

        // - Jelaskan mengapa isi array berubah tetapi reference tidak
        System.out.println("Isi array berubah karena reference menunjuk ke array yang sama di memori.");

        // Latihan 6: Reference reassignment dalam method
        int[] anotherArray = {10, 20, 30};

        // - Print array sebelum reassignment
        System.out.println("Sebelum reassignArray: " + Arrays.toString(anotherArray));

        // - Panggil method reassignArray dengan anotherArray
        reassignArray(anotherArray);

        // - Print array setelah method call
        System.out.println("Sesudah reassignArray: " + Arrays.toString(anotherArray));

        // - Jelaskan mengapa reference asli tidak berubah
        System.out.println("Reference asli tidak berubah karena perubahan hanya terjadi pada salinan referensi di dalam method.");

        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");

        // Latihan 7: Method yang menerima dan mengembalikan array
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};

        // - Panggil method yang mengembalikan copy array yang diurutkan
        System.out.println("Sorted copy: " + Arrays.toString(sortArrayCopy(numbers)));

        // - Panggil method yang mengembalikan statistik array (min, max, avg)
        System.out.println("Stats [min,max,avg]: " + Arrays.toString(getArrayStats(numbers)));

        // - Panggil method yang merge dua array
        System.out.println("Merged arrays: " + Arrays.toString(mergeArrays(numbers, new int[]{100, 200})));

        // ===== VARIABLE ARGUMENTS (VARARGS) =====
        System.out.println("\n=== VARIABLE ARGUMENTS (VARARGS) ===");

        // Latihan 8: Implementasi dan penggunaan varargs
        // - Panggil method sum dengan jumlah parameter berbeda-beda
        System.out.println("Sum(1,2,3,4,5) = " + sum(1, 2, 3, 4, 5));
        System.out.println("Sum(10,20) = " + sum(10, 20));

        // - Panggil method printInfo dengan berbagai kombinasi parameter
        printInfo("Nilai:", 10, 20, 30, 40);

        // ===== METHOD CHAINING =====
        System.out.println("\n=== METHOD CHAINING ===");

        // Latihan 9: Implementasi method chaining
        // - Gunakan Calculator dengan method chaining untuk operasi berurutan
        Calculator calc = new Calculator(10);
        double result = calc.add(5).multiply(2).subtract(4).getResult();
        System.out.println("Hasil chaining: " + result);

        // ===== RECURSIVE METHODS =====
        System.out.println("\n=== RECURSIVE METHODS ===");

        // Latihan 10: Implementasi dan penggunaan recursive methods
        // - Hitung faktorial menggunakan recursion
        System.out.println("Factorial(5): " + factorial(5));

        // - Hitung fibonacci menggunakan recursion
        System.out.println("Fibonacci(6): " + fibonacci(6));

        // - Implementasikan binary search recursive
        int[] sortedArr = {1, 3, 5, 7, 9, 11};
        System.out.println("Binary Search (find 7): index = " + binarySearchRecursive(sortedArr, 7, 0, sortedArr.length - 1));

        // ===== UTILITY STATIC METHODS =====
        System.out.println("\n=== UTILITY STATIC METHODS ===");

        // Latihan 11: Membuat utility class dengan static methods
        // - Gunakan MathUtils untuk berbagai operasi matematika
        System.out.println("Power(2,5) = " + MathUtils.power(2, 5));
        System.out.println("isPrime(11) = " + MathUtils.isPrime(11));
        System.out.println("GCD(54,24) = " + MathUtils.gcd(54, 24));

        // - Gunakan StringUtils untuk manipulasi string
        System.out.println("Reverse('Level') = " + StringUtils.reverse("Level"));
        System.out.println("isPalindrome('madam') = " + StringUtils.isPalindrome("madam"));
        System.out.println("Count words('Hello Java World') = " + StringUtils.countWords("Hello Java World"));

        // - Gunakan ArrayUtils untuk operasi array
        int[][] matrix = {{1, 2}, {3, 4}};
        ArrayUtils.printMatrix(matrix);
        System.out.println("Find duplicates: " + Arrays.toString(ArrayUtils.findDuplicates(new int[]{1, 2, 2, 3, 4, 4, 5})));
        System.out.println("Are equal arrays: " + ArrayUtils.areEqual(new int[]{1, 2}, new int[]{1, 2}));

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        // Latihan 12: Sistem kalkulator dengan method overloading
        System.out.println("Calculator Overload: " + calculate(4, 5));

        // Latihan 13: Sistem processing data dengan static utilities
        System.out.println("Data Processor Example Completed!");
    }

    // ===== METHOD OVERLOADING EXAMPLES =====

    public static int calculate(int a, int b) {
        // Penjumlahan dua integer
        return a + b;
    }

    public static double calculate(double a, double b) {
        // Penjumlahan dua double
        return a + b;
    }

    public static int calculate(int a, int b, int c) {
        // Penjumlahan tiga integer
        return a + b + c;
    }

    public static String calculate(String a, String b) {
        // Concatenation dua string
        return a + b;
    }

    public static void print(int value) {
        // Print integer dengan format khusus
        System.out.println("Integer: " + value);
    }

    public static void print(double value) {
        // Print double dengan format khusus
        System.out.println("Double: " + value);
    }

    public static void print(String value) {
        // Print string dengan format khusus
        System.out.println("String: " + value);
    }

    public static void print(int[] array) {
        // Print array dengan format khusus
        System.out.println("Array: " + Arrays.toString(array));
    }

    // ===== STATIC VS INSTANCE METHODS =====

    public static int getCounter() {
        // TODO: Return nilai counter static
        return counter;
    }

    public static void incrementCounter() {
        // TODO: Increment counter static
        counter++;
    }

    public String getInstanceName() {
        // TODO: Return instance name
        return instanceName;
    }

    public void setInstanceName(String name) {
        // TODO: Set instance name
        this.instanceName = name;
    }

    public void displayInfo() {
        // TODO: Display instance dan static information
        System.out.println("Instance name: " + instanceName + ", Counter: " + counter);
    }

    // ===== PASS BY VALUE DEMONSTRATIONS =====

    public static void modifyPrimitive(int number) {
        // TODO: Modify parameter dan print perubahan
        number += 5;
        System.out.println("Dalam modifyPrimitive: " + number);
    }

    public static void modifyArray(int[] array) {
        // TODO: Modify isi array
        if (array.length > 0) array[0] = 99;
        System.out.println("Dalam modifyArray: " + Arrays.toString(array));
    }

    public static void reassignArray(int[] array) {
        // TODO: Reassign reference array
        array = new int[]{7, 8, 9};
        System.out.println("Dalam reassignArray: " + Arrays.toString(array));
    }

    // ===== ARRAY METHODS =====

    public static int[] sortArrayCopy(int[] original) {
        // TODO: Return sorted copy tanpa mengubah original
        int[] copy = Arrays.copyOf(original, original.length);
        Arrays.sort(copy);
        return copy;
    }

    public static double[] getArrayStats(int[] array) {
        // TODO: Return array [min, max, average]
        int min = Arrays.stream(array).min().orElse(0);
        int max = Arrays.stream(array).max().orElse(0);
        double avg = Arrays.stream(array).average().orElse(0);
        return new double[]{min, max, avg};
    }

    public static int[] mergeArrays(int[] array1, int[] array2) {
        // TODO: Merge dua array dan return hasil
        int[] merged = new int[array1.length + array2.length];
        System.arraycopy(array1, 0, merged, 0, array1.length);
        System.arraycopy(array2, 0, merged, array1.length, array2.length);
        return merged;
    }

    // ===== VARIABLE ARGUMENTS (VARARGS) =====

    public static int sum(int... numbers) {
        // TODO: Hitung sum dari varargs
        int total = 0;
        for (int n : numbers) total += n;
        return total;
    }

    public static void printInfo(String title, int... values) {
        // TODO: Print title dan semua values
        System.out.println(title + " " + Arrays.toString(values));
    }

    // ===== RECURSIVE METHODS =====

    public static long factorial(int n) {
        // TODO: Implementasi factorial recursive
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    public static int fibonacci(int n) {
        // TODO: Implementasi fibonacci recursive
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static int binarySearchRecursive(int[] array, int target, int left, int right) {
        // TODO: Implementasi binary search recursive
        if (left > right) return -1;
        int mid = (left + right) / 2;
        if (array[mid] == target) return mid;
        else if (array[mid] > target)
            return binarySearchRecursive(array, target, left, mid - 1);
        else
            return binarySearchRecursive(array, target, mid + 1, right);
    }

    // ===== UTILITY CLASSES (INNER STATIC CLASSES) =====

    public static class MathUtils {
        public static double power(double base, int exponent) {
            // TODO: Implementasi power function
            double result = 1;
            for (int i = 0; i < exponent; i++) result *= base;
            return result;
        }

        public static boolean isPrime(int number) {
            // TODO: Check apakah number adalah prime
            if (number <= 1) return false;
            for (int i = 2; i <= Math.sqrt(number); i++) {
                if (number % i == 0) return false;
            }
            return true;
        }

        public static int gcd(int a, int b) {
            // TODO: Greatest Common Divisor
            if (b == 0) return a;
            return gcd(b, a % b);
        }
    }

    public static class StringUtils {
        public static String reverse(String str) {
            // TODO: Reverse string
            return new StringBuilder(str).reverse().toString();
        }

        public static boolean isPalindrome(String str) {
            // TODO: Check palindrome
            return str.equalsIgnoreCase(reverse(str));
        }

        public static int countWords(String str) {
            // TODO: Count words in string
            if (str == null || str.isEmpty()) return 0;
            return str.trim().split("\\s+").length;
        }
    }

    public static class ArrayUtils {
        public static void printMatrix(int[][] matrix) {
            // TODO: Print 2D array dengan format rapi
            for (int[] row : matrix) {
                System.out.println(Arrays.toString(row));
            }
        }

        public static int[] findDuplicates(int[] array) {
            // TODO: Find duplicate elements
            return Arrays.stream(array).distinct().toArray();
        }

        public static boolean areEqual(int[] array1, int[] array2) {
            // TODO: Compare dua array
            return Arrays.equals(array1, array2);
        }
    }

    // ===== METHOD CHAINING EXAMPLE =====

    public static class Calculator {
        private double value;

        public Calculator(double initial) {
            this.value = initial;
        }

        public Calculator add(double n) {
            // TODO: Add dan return this untuk chaining
            value += n;
            return this;
        }

        public Calculator multiply(double n) {
            // TODO: Multiply dan return this untuk chaining
            value *= n;
            return this;
        }

        public Calculator subtract(double n) {
            // TODO: Subtract dan return this untuk chaining
            value -= n;
            return this;
        }

        public double getResult() {
            return value;
        }
    }
}
