import java.util.Arrays;
import java.util.Random;

public class ArraysDeepDivePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Arrays Deep Dive
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * array multidimensi, operasi lanjutan, parameter/return value, dan utility methods.
         */

        // ===== ARRAY MULTIDIMENSI DASAR =====
        System.out.println("=== ARRAY MULTIDIMENSI DASAR ===");

        // Latihan 1: Membuat dan mengisi array 2D (matriks)
        // - Buat array 2D integer dengan ukuran 3x4 (3 baris, 4 kolom)
        int[][] matrix = new int[3][4];

        // - Isi array dengan nilai: baris 0: [1,2,3,4], baris 1: [5,6,7,8], baris 2: [9,10,11,12]
        int [][] matriks = {
        {1, 2, 3, 4,},
        {5, 6, 7, 8,},
        {9, 10, 11, 12,}
        };
        // - Print seluruh matriks menggunakan nested loop dengan format yang rapi
        System.out.println("Menggunakan nested for loop:");
        for (int j = 0; j < matriks.length; j++) {
            for (int k = 0; k < matriks[j].length; k++) {
                System.out.print(matriks[j][k] + " ");
            }
        }
        // Latihan 2: Array 2D dengan inisialisasi langsung
        // - Buat array 2D string yang merepresentasikan papan catur 3x3 dengan nilai awal "."
        String[][] papan = {
                {".", ".", "."},
                {".", ".", "."},
                {".", ".", "."}
        };
        // - Tempatkan "X" di posisi [0][0], [1][1], dan [2][2] (diagonal)
        papan[0][0] = "X"; papan[1][1] = "X"; papan[2][2] = "X";
        // - Tempatkan "O" di posisi [0][2], [1][0], dan [2][1]
        papan[0][2] = "O"; papan[1][0] = "O"; papan[2][1] = "O";

        // - Print papan dengan format grid yang rapi
        System.out.println("\nPapan catur 3x3:");
        for (String[] row : papan) {
            for (String col : row) {
                System.out.print(col + " ");
            }
            System.out.println();
        }

        // ===== ARRAY JAGGED =====
        System.out.println("\n=== ARRAY JAGGED ===");

        // Array jagged adalah array 2D dengan panjang baris berbeda-beda.
        // Contoh: baris pertama panjang 2, baris kedua panjang 4, dst.
        int[][] jagged = new int[4][];
        jagged[0] = new int[2];  // baris 0 panjang 2
        jagged[1] = new int[4];  // baris 1 panjang 4
        jagged[2] = new int[3];  // baris 2 panjang 3
        jagged[3] = new int[5];  // baris 3 panjang 5

        // Mengisi array jagged dengan angka berurutan mulai dari 1
        int counter = 1;
        for (int i = 0; i < jagged.length; i++) {         // loop setiap baris
            for (int j = 0; j < jagged[i].length; j++) {  // loop setiap kolom
                jagged[i][j] = counter++;                 // isi dengan angka urut
            }
        }

        // Menampilkan isi array jagged
        for (int i = 0; i < jagged.length; i++) {
            System.out.println("Baris " + i + ": " + Arrays.toString(jagged[i]));
        }

        // ===== OPERASI LANJUTAN DENGAN ARRAY =====
        System.out.println("\n=== OPERASI LANJUTAN ===");

        // Membuat dua matriks 2x3 untuk dijumlahkan
        int[][] m1 = {{1, 2, 3}, {4, 5, 6}};
        int[][] m2 = {{6, 5, 4}, {3, 2, 1}};

        // Menampilkan hasil penjumlahan matriks m1 dan m2
        System.out.println("Penjumlahan matriks:");
        displayMatrix(addMatrices(m1, m2)); // memanggil method addMatrices

        // Menampilkan hasil perkalian matriks m1 dengan bilangan scalar 2
        System.out.println("Matriks m1 dikali 2:");
        displayMatrix(multiplyByScalar(m1, 2)); // memanggil method multiplyByScalar

        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");

        // Membuat array 1D sederhana
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};

        // Menampilkan array asli
        System.out.println("Array asli: " + Arrays.toString(numbers));

        // Menampilkan array setelah diurutkan (sortArray mengembalikan array baru)
        System.out.println("Array terurut: " + Arrays.toString(sortArray(numbers)));

        // Menampilkan array setelah dibalik urutannya
        System.out.println("Array dibalik: " + Arrays.toString(reverseArray(numbers)));

        // Menampilkan nilai minimum dan maksimum dalam array
        int[] minmax = findMinMax(numbers);
        System.out.println("Nilai minimum: " + minmax[0] + ", maksimum: " + minmax[1]);

        // ===== UTILITY METHODS DARI CLASS ARRAYS =====
        System.out.println("\n=== UTILITY METHODS ===");

        // Membuat array baru
        int[] data = {5, 2, 8, 1, 9, 3};
        System.out.println("Array: " + Arrays.toString(data));

        // Mengurutkan array menggunakan Arrays.sort
        Arrays.sort(data);
        System.out.println("Setelah sort: " + Arrays.toString(data));

        // Mencari posisi angka 8 dengan Arrays.binarySearch
        int index = Arrays.binarySearch(data, 8);
        System.out.println("Posisi angka 8: " + index);

        // Mengisi semua elemen array dengan angka 7 menggunakan Arrays.fill
        Arrays.fill(data, 7);
        System.out.println("Setelah fill 7: " + Arrays.toString(data));

        // Membuat salinan array dengan panjang baru menggunakan Arrays.copyOf
        int[] copy = Arrays.copyOf(data, 10);
        System.out.println("Copy dengan panjang 10: " + Arrays.toString(copy));

        // Membandingkan apakah array data dan copy sama isinya
        System.out.println("Apakah sama dengan asli? " + Arrays.equals(data, copy));

        // ===== ARRAY 3 DIMENSI =====
        System.out.println("\n=== ARRAY 3D ===");

        // Membuat array 3D berukuran 2x3x4
        int[][][] array3D = new int[2][3][4];
        counter = 1; // reset counter

        // Mengisi array 3D dengan angka berurutan
        for (int i = 0; i < array3D.length; i++) {         // loop lapisan
            for (int j = 0; j < array3D[i].length; j++) {  // loop baris
                for (int k = 0; k < array3D[i][j].length; k++) { // loop kolom
                    array3D[i][j][k] = counter++;
                }
            }
        }

        // Menampilkan isi array 3D
        for (int i = 0; i < array3D.length; i++) {
            System.out.println("Lapisan " + i + ":");
            for (int j = 0; j < array3D[i].length; j++) {
                System.out.println(Arrays.toString(array3D[i][j]));
            }
        }

        // ===== STUDI KASUS SEDERHANA: SISTEM NILAI MAHASISWA =====
        System.out.println("\n=== SISTEM NILAI MAHASISWA ===");

        // Array nama mahasiswa
        String[] namaMahasiswa = {"Alice", "Bob", "Charlie", "Diana", "Eva"};

        // Array mata kuliah
        String[] mataKuliah = {"Math", "Physics", "Chemistry", "Biology"};

        // Array 2D untuk nilai mahasiswa (baris = mahasiswa, kolom = mata kuliah)
        int[][] grades = new int[namaMahasiswa.length][mataKuliah.length];

        // Mengisi array nilai dengan angka random antara 60 sampai 100
        fillRandomGrades(grades, 60, 100);

        // Menampilkan tabel nilai mahasiswa
        System.out.print("Nama\t");
        for (String mk : mataKuliah) {
            System.out.print(mk + "\t");
        }
        System.out.println("Rata-rata");

        // Mencari mahasiswa dengan rata-rata tertinggi
        double rataTertinggi = 0;
        String topStudent = "";

        // Loop untuk menampilkan nilai setiap mahasiswa
        for (int i = 0; i < grades.length; i++) {
            System.out.print(namaMahasiswa[i] + "\t");
            double avg = calculateAverage(grades[i]); // hitung rata-rata per mahasiswa
            for (int j = 0; j < grades[i].length; j++) {
                System.out.print(grades[i][j] + "\t");
            }
            System.out.printf("%.2f\n", avg); // tampilkan rata-rata dengan 2 angka di belakang koma

            // Cek siapa mahasiswa terbaik
            if (avg > rataTertinggi) {
                rataTertinggi = avg;
                topStudent = namaMahasiswa[i];
            }
        }

        // Menampilkan mahasiswa terbaik
        System.out.println("Mahasiswa terbaik: " + topStudent + " dengan rata-rata " + rataTertinggi);
    }

    // ===== IMPLEMENTASI METHOD =====

    // Method untuk menjumlahkan dua matriks ukuran sama
    public static int[][] addMatrices(int[][] m1, int[][] m2) {
        int[][] hasil = new int[m1.length][m1[0].length];
        for (int i = 0; i < m1.length; i++) {
            for (int j = 0; j < m1[i].length; j++) {
                hasil[i][j] = m1[i][j] + m2[i][j];
            }
        }
        return hasil;
    }

    // Method untuk mengalikan matriks dengan sebuah angka (scalar)
    public static int[][] multiplyByScalar(int[][] matrix, int scalar) {
        int[][] hasil = new int[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                hasil[i][j] = matrix[i][j] * scalar;
            }
        }
        return hasil;
    }

    // Method untuk mengurutkan array 1D
    public static int[] sortArray(int[] arr) {
        int[] copy = Arrays.copyOf(arr, arr.length); // membuat salinan agar array asli tidak berubah
        Arrays.sort(copy); // mengurutkan array
        return copy;
    }

    // Method untuk membalik urutan isi array
    public static int[] reverseArray(int[] arr) {
        int[] hasil = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            hasil[i] = arr[arr.length - 1 - i]; // ambil dari belakang ke depan
        }
        return hasil;
    }

    // Method untuk mencari nilai minimum dan maksimum dari sebuah array
    public static int[] findMinMax(int[] arr) {
        int min = arr[0], max = arr[0];
        for (int n : arr) {
            if (n < min) min = n;
            if (n > max) max = n;
        }
        return new int[]{min, max};
    }

    // Method untuk menampilkan isi matriks 2D
    public static void displayMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }

    // Method untuk mengisi nilai mahasiswa dengan angka acak
// Parameter:
//   grades = array 2 dimensi yang berisi nilai mahasiswa
//   min    = nilai minimum (batas bawah angka random)
//   max    = nilai maksimum (batas atas angka random)
    public static void fillRandomGrades(int[][] grades, int min, int max) {
        // Membuat objek Random hanya sekali di sini
        Random rand = new Random();

        // Loop untuk setiap baris (mahasiswa)
        for (int i = 0; i < grades.length; i++) {
            // Loop untuk setiap kolom (mata kuliah)
            for (int j = 0; j < grades[i].length; j++) {
                // Menghasilkan angka acak antara min dan max
                // Rumus: rand.nextInt((max - min) + 1) + min
                grades[i][j] = rand.nextInt((max - min) + 1) + min;
            }
        }
    }


    // Method untuk menghitung rata-rata nilai dalam sebuah array 1D
    public static double calculateAverage(int[] values) {
        int total = 0;
        for (int v : values) total += v;
        return (double) total / values.length;
    }
}
