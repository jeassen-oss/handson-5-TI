import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class CollectionsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Collections
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * ArrayList, generics, operasi CRUD, dan iterasi collections.
         */

        // ===== PERBEDAAN ARRAY VS ARRAYLIST =====
        System.out.println("=== PERBEDAAN ARRAY VS ARRAYLIST ===");

        // Latihan 1: Demonstrasi keterbatasan array vs keunggulan ArrayList
        // - Buat array integer dengan ukuran tetap 3
        int[] arr = new int[3];

        // - Buat ArrayList<Integer> kosong
        ArrayList<Integer> arrList = new ArrayList<>();

        // - Coba tambahkan 5 elemen ke array (akan error/terbatas)
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        // arr[3] = 40; // ini akan error jika dijalankan

        // - Tambahkan 5 elemen ke ArrayList (dinamis)
        arrList.add(10);
        arrList.add(20);
        arrList.add(30);
        arrList.add(40);
        arrList.add(50);

        // - Print ukuran keduanya dan jelaskan perbedaannya dalam komentar
        System.out.println("Ukuran array: " + arr.length);
        System.out.println("Ukuran ArrayList: " + arrList.size());
        // Perbedaan: array memiliki ukuran tetap, sedangkan ArrayList bisa bertambah dinamis.

        // ===== GENERICS DASAR =====
        System.out.println("\n=== GENERICS DASAR ===");

        // Latihan 2: Memahami generics dan type safety
        // - Buat ArrayList tanpa generics (raw type) dan tambahkan berbagai tipe data
        ArrayList rawList = new ArrayList();
        rawList.add("Teks");
        rawList.add(123);
        rawList.add(45.6);

        // - Buat ArrayList<String> dengan generics dan tambahkan hanya String
        ArrayList<String> listString = new ArrayList<>();
        listString.add("Halo");
        listString.add("Dunia");

        // - Buat ArrayList<Double> untuk menyimpan nilai desimal
        ArrayList<Double> listDouble = new ArrayList<>();
        listDouble.add(12.5);
        listDouble.add(7.3);

        // - Demonstrasikan type safety dengan mencoba menambahkan tipe yang salah
        // listDouble.add("salah"); // ini akan error karena bukan tipe Double

        System.out.println("Raw List: " + rawList);
        System.out.println("List String: " + listString);
        System.out.println("List Double: " + listDouble);

        // ===== OPERASI CRUD PADA ARRAYLIST =====
        System.out.println("\n=== OPERASI CRUD PADA ARRAYLIST ===");

        // Latihan 3: Create - Menambah data
        ArrayList<String> daftarMahasiswa = new ArrayList<>();

        // - Tambahkan 5 nama mahasiswa menggunakan add()
        daftarMahasiswa.add("Andi");
        daftarMahasiswa.add("Budi");
        daftarMahasiswa.add("Citra");
        daftarMahasiswa.add("Dewi");
        daftarMahasiswa.add("Eko");

        // - Tambahkan mahasiswa di posisi tertentu menggunakan add(index, element)
        daftarMahasiswa.add(2, "Fajar");

        // - Print daftar mahasiswa
        System.out.println("Daftar mahasiswa: " + daftarMahasiswa);

        // Latihan 4: Read - Membaca data
        // - Baca mahasiswa pertama menggunakan get(0)
        System.out.println("Mahasiswa pertama: " + daftarMahasiswa.get(0));

        // - Baca mahasiswa terakhir
        System.out.println("Mahasiswa terakhir: " + daftarMahasiswa.get(daftarMahasiswa.size() - 1));

        // - Cek apakah ada mahasiswa dengan nama tertentu menggunakan contains()
        System.out.println("Apakah ada Citra? " + daftarMahasiswa.contains("Citra"));

        // - Temukan index mahasiswa tertentu menggunakan indexOf()
        System.out.println("Index Dewi: " + daftarMahasiswa.indexOf("Dewi"));

        // - Print ukuran ArrayList menggunakan size()
        System.out.println("Jumlah mahasiswa: " + daftarMahasiswa.size());

        // Latihan 5: Update - Mengubah data
        // - Ubah nama mahasiswa di index tertentu menggunakan set()
        daftarMahasiswa.set(1, "Bambang");

        // - Print daftar setelah update
        System.out.println("Setelah update: " + daftarMahasiswa);

        // Latihan 6: Delete - Menghapus data
        // - Hapus mahasiswa berdasarkan index menggunakan remove(index)
        daftarMahasiswa.remove(0);

        // - Hapus mahasiswa berdasarkan nama menggunakan remove(object)
        daftarMahasiswa.remove("Eko");

        // - Hapus semua mahasiswa menggunakan clear()
        daftarMahasiswa.clear();

        // - Cek apakah ArrayList kosong menggunakan isEmpty()
        System.out.println("Apakah kosong? " + daftarMahasiswa.isEmpty());

        // ===== ITERASI ARRAYLIST =====
        System.out.println("\n=== ITERASI ARRAYLIST ===");

        // Latihan 7: Berbagai cara iterasi
        ArrayList<Integer> angka = new ArrayList<>();
        // Isi dengan angka 10, 20, 30, 40, 50
        Collections.addAll(angka, 10, 20, 30, 40, 50);

        // - Iterasi menggunakan traditional for loop
        System.out.print("For loop: ");
        for (int i = 0; i < angka.size(); i++) {
            System.out.print(angka.get(i) + " ");
        }
        System.out.println();

        // - Iterasi menggunakan enhanced for loop (for-each)
        System.out.print("For-each: ");
        for (int n : angka) {
            System.out.print(n + " ");
        }
        System.out.println();

        // - Iterasi menggunakan while loop
        System.out.print("While loop: ");
        int i = 0;
        while (i < angka.size()) {
            System.out.print(angka.get(i) + " ");
            i++;
        }
        System.out.println();

        // - Iterasi menggunakan Iterator
        System.out.print("Iterator: ");
        Iterator<Integer> it = angka.iterator();
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        // ===== ARRAYLIST DENGAN TIPE DATA KOMPLEKS =====
        System.out.println("\n=== ARRAYLIST DENGAN TIPE DATA KOMPLEKS ===");

        // Latihan 8: ArrayList of Arrays (simulasi objects)
        // - Buat ArrayList<String[]> untuk menyimpan data mahasiswa (nama, nim, jurusan)
        ArrayList<String[]> dataMahasiswa = new ArrayList<>();

        // - Tambahkan 3 data mahasiswa
        // TODO: Tambahkan data mahasiswa
        dataMahasiswa.add(new String[]{"Andi", "123", "Informatika"});
        dataMahasiswa.add(new String[]{"Budi", "124", "Sistem Informasi"});
        dataMahasiswa.add(new String[]{"Citra", "125", "Teknik Komputer"});

        // - Print semua data dengan format tabel
        // TODO: Print dalam format tabel
        System.out.println("Nama\tNIM\tJurusan");
        for (String[] mhs : dataMahasiswa) {
            System.out.println(mhs[0] + "\t" + mhs[1] + "\t" + mhs[2]);
        }

        // ===== UTILITY METHODS COLLECTIONS =====
        System.out.println("\n=== UTILITY METHODS COLLECTIONS ===");

        // Latihan 9: Eksplorasi Collections utility
        ArrayList<Integer> numbers = new ArrayList<>();
        // TODO: Isi dengan angka: 64, 34, 25, 12, 22, 11, 90
        Collections.addAll(numbers, 64, 34, 25, 12, 22, 11, 90);

        // - Gunakan Collections.sort() untuk mengurutkan
        Collections.sort(numbers);
        System.out.println("Sorted: " + numbers);

        // - Gunakan Collections.reverse() untuk membalik urutan
        Collections.reverse(numbers);
        System.out.println("Reversed: " + numbers);

        // - Gunakan Collections.shuffle() untuk mengacak
        Collections.shuffle(numbers);
        System.out.println("Shuffled: " + numbers);

        // - Gunakan Collections.max() dan Collections.min()
        System.out.println("Max: " + Collections.max(numbers));
        System.out.println("Min: " + Collections.min(numbers));

        // - Gunakan Collections.frequency() untuk menghitung kemunculan elemen
        System.out.println("Frekuensi angka 25: " + Collections.frequency(numbers, 25));

        // ===== SEARCHING DAN SORTING =====
        System.out.println("\n=== SEARCHING DAN SORTING ===");

        // Latihan 10: Implementasi search dan sort
        ArrayList<String> buah = new ArrayList<>();
        // TODO: Isi dengan: "Apel", "Jeruk", "Mangga", "Pisang", "Anggur"
        Collections.addAll(buah, "Apel", "Jeruk", "Mangga", "Pisang", "Anggur");

        // - Sort secara alfabetis
        Collections.sort(buah);
        System.out.println("Sorted buah: " + buah);

        // - Implementasikan binary search pada list yang sudah diurutkan
        int indexBinary = Collections.binarySearch(buah, "Mangga");
        System.out.println("Binary search 'Mangga': " + indexBinary);

        // - Implementasikan linear search untuk list yang tidak diurutkan
        int indexLinear = linearSearch(buah, "Jeruk");
        System.out.println("Linear search 'Jeruk': " + indexLinear);

        // ===== ARRAYLIST 2D =====
        System.out.println("\n=== ARRAYLIST 2D ===");

        // Latihan 11: ArrayList of ArrayList (2D dynamic array)
        // - Buat ArrayList<ArrayList<Integer>> untuk merepresentasikan matriks dinamis
        ArrayList<ArrayList<Integer>> matrix2D = new ArrayList<>();

        // - Buat 3 baris dengan panjang yang berbeda-beda
        // TODO: Create jagged 2D ArrayList
        for (int r = 0; r < 3; r++) {
            matrix2D.add(new ArrayList<>());
        }

        // - Isi dengan nilai dan print dalam format matriks
        // TODO: Fill dan print matrix
        matrix2D.get(0).addAll(java.util.Arrays.asList(1, 2, 3));
        matrix2D.get(1).addAll(java.util.Arrays.asList(4, 5));
        matrix2D.get(2).addAll(java.util.Arrays.asList(6, 7, 8, 9));

        printMatrix2D(matrix2D);

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        // Latihan 12: Sistem manajemen perpustakaan sederhana
        ArrayList<String[]> daftarBuku = new ArrayList<>();
        // Format: [judul, pengarang, tahun, status] // status: "tersedia" atau "dipinjam"

        // - Tambahkan 5 buku
        // TODO: Tambahkan data buku
        daftarBuku.add(new String[]{"Laskar Pelangi", "Andrea Hirata", "2005", "tersedia"});
        daftarBuku.add(new String[]{"Bumi", "Tere Liye", "2014", "tersedia"});
        daftarBuku.add(new String[]{"Negeri 5 Menara", "A. Fuadi", "2009", "dipinjam"});
        daftarBuku.add(new String[]{"Harry Potter", "J.K. Rowling", "2001", "tersedia"});
        daftarBuku.add(new String[]{"Dilan 1990", "Pidi Baiq", "2014", "tersedia"});

        // - Implementasikan fungsi pinjam buku (ubah status)
        // TODO: Implementasikan pinjam buku
        pinjamBuku(daftarBuku, "Bumi");

        // - Implementasikan fungsi kembalikan buku
        // TODO: Implementasikan kembalikan buku
        kembalikanBuku(daftarBuku, "Negeri 5 Menara");

        // - Implementasikan pencarian buku berdasarkan judul
        // TODO: Implementasikan search buku
        String[] bukuCari = cariBuku(daftarBuku, "Harry Potter");
        if (bukuCari != null) {
            System.out.println("Buku ditemukan: " + bukuCari[0] + " - " + bukuCari[3]);
        }

        // - Print daftar buku yang tersedia
        // TODO: Print available books
        System.out.println("Buku tersedia:");
        for (String[] buku : daftarBuku) {
            if (buku[3].equals("tersedia")) {
                System.out.println("- " + buku[0]);
            }
        }

        // Latihan 13: Sistem nilai mahasiswa dinamis
        // TODO: Implementasikan sistem nilai yang bisa menambah mahasiswa dinamis
        ArrayList<Integer> nilai = new ArrayList<>();
        Collections.addAll(nilai, 80, 90, 75, 85);
        System.out.println("Rata-rata nilai: " + hitungRataRata(nilai));

        // ===== PERFORMANCE COMPARISON =====
        System.out.println("\n=== PERFORMANCE COMPARISON ===");

        // Latihan 14: Bandingkan performa Array vs ArrayList
        // TODO: Implementasikan comparison waktu akses, insert, search
        int[] array = new int[1000];
        ArrayList<Integer> list = new ArrayList<>();

        long start = System.nanoTime();
        for (int j = 0; j < 1000; j++) array[j] = j;
        long end = System.nanoTime();
        System.out.println("Array insert: " + (end - start) + " ns");

        start = System.nanoTime();
        for (int j = 0; j < 1000; j++) list.add(j);
        end = System.nanoTime();
        System.out.println("ArrayList insert: " + (end - start) + " ns");
    }

    // ===== HELPER METHODS =====
    // TODO: Implementasikan method-method pembantu di sini

    public static void printArrayList(ArrayList<?> list, String title) {
        // TODO: Print ArrayList dengan title
        System.out.println(title + ": " + list);
    }

    public static int linearSearch(ArrayList<String> list, String target) {
        // TODO: Implementasi linear search
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equalsIgnoreCase(target)) return i;
        }
        return -1;
    }

    public static void printMatrix2D(ArrayList<ArrayList<Integer>> matrix) {
        // TODO: Print 2D ArrayList matrix
        for (ArrayList<Integer> row : matrix) {
            for (int val : row) System.out.print(val + " ");
            System.out.println();
        }
    }

    public static boolean pinjamBuku(ArrayList<String[]> daftarBuku, String judul) {
        // TODO: Implementasi pinjam buku
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul) && buku[3].equals("tersedia")) {
                buku[3] = "dipinjam";
                return true;
            }
        }
        return false;
    }

    public static boolean kembalikanBuku(ArrayList<String[]> daftarBuku, String judul) {
        // TODO: Implementasi kembalikan buku
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul) && buku[3].equals("dipinjam")) {
                buku[3] = "tersedia";
                return true;
            }
        }
        return false;
    }

    public static String[] cariBuku(ArrayList<String[]> daftarBuku, String judul) {
        // TODO: Implementasi cari buku
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul)) return buku;
        }
        return null;
    }

    public static double hitungRataRata(ArrayList<Integer> values) {
        // TODO: Hitung rata-rata
        if (values.isEmpty()) return 0;
        double sum = 0;
        for (int v : values) sum += v;
        return sum / values.size();
    }
}
