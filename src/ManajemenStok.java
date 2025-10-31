import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Iterator;
import java.util.Scanner;

public class ManajemenStok {
    public static void main(String[] args) {
        ArrayList<Barang> daftarBarang = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        // Tambahkan beberapa objek Barang untuk pengujian
        daftarBarang.add(new Barang("Pensil", 50));

        while (running) {
            tampilkanMenu();
            try {
                System.out.print("Pilih opsi: ");
                int opsi = scanner.nextInt();
                scanner.nextLine(); // Konsumsi newline

                switch (opsi) {
                    case 1:
                        tambahBarang(daftarBarang, scanner);
                        break;
                    case 2:
                        tampilkanSemuaBarang(daftarBarang);
                        break;
                    case 3:
                        kurangiStokBarang(daftarBarang, scanner);
                        break;
                    case 4:
                        tampilkanSemuaBarangDenganIterator(daftarBarang);
                        break;
                    case 0:
                        running = false;
                        System.out.println("Terima kasih!");
                        break;
                    default:
                        System.out.println("Opsi tidak valid!");
                }
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                scanner.nextLine(); // Bersihkan buffer input
            }
        }

        scanner.close();
    }

    private static void tampilkanMenu() {
        System.out.println("\n====== Menu Manajemen Stok ======");
        System.out.println("1. Tambah Barang Baru");
        System.out.println("2. Tampilkan Semua Barang");
        System.out.println("3. Kurangi Stok Barang");
        System.out.println("4. Tampilkan Semua Barang (dengan Iterator)");
        System.out.println("0. Keluar");
    }

    private static void tambahBarang(ArrayList<Barang> daftarBarang, Scanner scanner) {
        System.out.print("Masukkan nama barang: ");
        String nama = scanner.nextLine();

        try {
            System.out.print("Masukkan stok awal: ");
            int stok = scanner.nextInt();
            scanner.nextLine(); // Konsumsi newline

            daftarBarang.add(new Barang(nama, stok));
            System.out.println("Barang '" + nama + "' berhasil ditambahkan.");
        } catch (InputMismatchException e) {
            System.out.println("Input stok harus berupa angka!");
            scanner.nextLine(); // Bersihkan buffer input
        }
    }

    private static void tampilkanSemuaBarang(ArrayList<Barang> daftarBarang) {
        if (daftarBarang.isEmpty()) {
            System.out.println("Stok barang kosong.");
            return;
        }

        System.out.println("--- Daftar Barang ---");
        for (int i = 0; i < daftarBarang.size(); i++) {
            Barang barang = daftarBarang.get(i);
            System.out.println(i + ". Nama: " + barang.getNama() + ", Stok: " + barang.getStok());
        }
        System.out.println("---------------------");
    }

    /**
     * Method alternatif untuk menampilkan semua barang menggunakan Iterator.
     * Method ini menelusuri daftarBarang menggunakan Iterator dan menampilkan
     * informasi nama dan stok untuk setiap barang.
     *
     * @param daftarBarang ArrayList yang berisi objek-objek Barang
     */
    private static void tampilkanSemuaBarangDenganIterator(ArrayList<Barang> daftarBarang) {
        if (daftarBarang.isEmpty()) {
            System.out.println("Stok barang kosong.");
            return;
        }

        System.out.println("--- Daftar Barang (dengan Iterator) ---");
        Iterator<Barang> iterator = daftarBarang.iterator();
        int index = 0;

        while (iterator.hasNext()) {
            Barang barang = iterator.next();
            System.out.println(index + ". Nama: " + barang.getNama() + ", Stok: " + barang.getStok());
            index++;
        }
        System.out.println("--------------------------------------");
    }

    private static void kurangiStokBarang(ArrayList<Barang> daftarBarang, Scanner scanner) {
        if (daftarBarang.isEmpty()) {
            System.out.println("Stok barang kosong.");
            return;
        }

        System.out.println("--- Daftar Barang (Pilih untuk kurangi stok) ---");
        for (int i = 0; i < daftarBarang.size(); i++) {
            Barang barang = daftarBarang.get(i);
            System.out.println(i + ". " + barang.getNama() + " (Stok: " + barang.getStok() + ")");
        }

        try {
            System.out.print("Masukkan nomor indeks barang: ");
            int indeks = scanner.nextInt();
            scanner.nextLine(); // Konsumsi newline

            if (indeks < 0 || indeks >= daftarBarang.size()) {
                throw new IndexOutOfBoundsException("Indeks tidak valid!");
            }

            Barang barang = daftarBarang.get(indeks);

            System.out.print("Masukkan jumlah stok yang akan diambil: ");
            int jumlahDiambil = scanner.nextInt();
            scanner.nextLine(); // Konsumsi newline

            if (jumlahDiambil > barang.getStok()) {
                throw new StokTidakCukupException("Stok untuk " + barang.getNama() + " hanya tersisa " + barang.getStok());
            }

            barang.setStok(barang.getStok() - jumlahDiambil);
            System.out.println("Stok barang " + barang.getNama() + " berhasil dikurangi. Sisa stok: " + barang.getStok());

        } catch (InputMismatchException e) {
            System.out.println("Input harus berupa angka!");
            scanner.nextLine(); // Bersihkan buffer input
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (StokTidakCukupException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    private static void cariBarang(ArrayList<Barang> daftarBarang, Scanner scanner) {
        System.out.print("Masukkan nama barang yang dicari: ");
        String keyword = scanner.nextLine();
        boolean ditemukan = false;

        for (Barang barang : daftarBarang) {
            if (barang.getNama().equalsIgnoreCase(keyword)) {
                System.out.println("Barang ditemukan: " + barang.getNama() + " (Stok: " + barang.getStok() + ")");
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Barang dengan nama '" + keyword + "' tidak ditemukan.");
        }
    }
}