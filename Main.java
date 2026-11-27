import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Meja> daftarMeja = new ArrayList<>();
    static ArrayList<Reservasi> daftarReservasi = new ArrayList<>();
    static Scanner input = new Scanner(System.in);
    static String[] menuMakanan = {"Kentang Goreng", "Roti Bakar", "Pisang Goreng"};
    static String[] menuMinuman = {"Es Teh", "Kopi Hitam", "Lemon Tea"};

    public static void main(String[] args) {
        int pilihan;
        do {
            System.out.println("\n===== SISTEM RESERVASI MEJA KAFE =====");
            System.out.println("1. Lihat Meja");
            System.out.println("2. Tambah Meja");
            System.out.println("3. Reservasi");
            System.out.println("4. Lihat Reservasi");
            System.out.println("5. Batalkan Reservasi");
            System.out.println("6. Demo Memory Management");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {
                System.out.println("\n-- Daftar Meja --");
                if (daftarMeja.isEmpty()) System.out.println("Belum ada meja.");
                for (Meja m : daftarMeja)
                    System.out.println("Meja " + m.getNomorMeja() + " | kapasitas " + m.getKapasitas() + " | " + (m.isTersedia() ? "kosong" : "terisi"));
            } else if (pilihan == 2) {
                tambahMeja();
            } else if (pilihan == 3) {
                buatReservasi();
            } else if (pilihan == 4) {
                System.out.println("\n-- Daftar Reservasi --");
                if (daftarReservasi.isEmpty()) System.out.println("Belum ada reservasi.");
                for (Reservasi r : daftarReservasi) r.tampilkanInfo();
            } else if (pilihan == 5) {
                batalkanReservasi();
            } else if (pilihan == 6) {
                demoMemoryManagement();
            } else if (pilihan == 0) {
                System.out.println("Program selesai.");
            } else {
                System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        input.close();
    }

    static void tambahMeja() {
        System.out.print("Nomor meja: ");
        int nomor = input.nextInt();
        System.out.print("Kapasitas (jumlah orang): ");
        int kapasitas = input.nextInt();
        input.nextLine();

        daftarMeja.add(new Meja(nomor, kapasitas));
        System.out.println("Meja " + nomor + " dengan kapasitas " + kapasitas + " orang berhasil ditambahkan.");
    }

    static Meja cariMejaTersedia(int jumlah) {
        for (Meja m : daftarMeja)
            if (m.isTersedia() && m.getKapasitas() >= jumlah) return m;
        return null;
    }

    static void buatReservasi() {
        System.out.print("Nama: ");
        String nama = input.nextLine();
        System.out.print("Jumlah orang: ");
        int jumlah = input.nextInt();
        input.nextLine();
        System.out.print("Jam: ");
        String jam = input.nextLine();

        Meja meja = cariMejaTersedia(jumlah);
        if (meja == null) {
            System.out.println("Meja tidak tersedia.");
            return;
        }

        System.out.print("Deposit (wajib 250000): ");
        double deposit = input.nextDouble();
        input.nextLine();

        // Objek Pembayaran memakai subclass kedua dari Transaksi.
        Pembayaran pembayaran = new Pembayaran(deposit);
        if (!pembayaran.depositValid()) {
            System.out.println("Deposit harus tepat Rp250000.");
            return;
        }

        System.out.println("\nDeposit lunas! Silakan pilih bonus gratis:");
        System.out.println("-- Pilih Makanan --");
        for (int i = 0; i < menuMakanan.length; i++) System.out.println((i + 1) + ". " + menuMakanan[i]);
        System.out.print("Pilih nomor: ");
        int pilihMakanan = input.nextInt();
        input.nextLine();

        System.out.println("-- Pilih Minuman --");
        for (int i = 0; i < menuMinuman.length; i++) System.out.println((i + 1) + ". " + menuMinuman[i]);
        System.out.print("Pilih nomor: ");
        int pilihMinuman = input.nextInt();
        input.nextLine();

        String makanan = menuMakanan[pilihMakanan - 1];
        String minuman = menuMinuman[pilihMinuman - 1];

        meja.setTersedia(false);
        daftarReservasi.add(new Reservasi(nama, jumlah, jam, meja,
                pembayaran.getDeposit(), makanan, minuman));
        System.out.println("Reservasi berhasil! Bonus: " + makanan + " + " + minuman);
    }

    static void batalkanReservasi() {
        if (daftarReservasi.isEmpty()) {
            System.out.println("Belum ada reservasi.");
            return;
        }

        System.out.print("Nama pemesan yang mau dibatalkan: ");
        String nama = input.nextLine();

        Reservasi target = null;
        for (Reservasi r : daftarReservasi)
            if (r.getNama().equalsIgnoreCase(nama)) target = r;

        if (target == null) {
            System.out.println("Reservasi tidak ditemukan.");
            return;
        }

        System.out.print("Jam sekarang (contoh 18): ");
        int jamSekarang = input.nextInt();
        input.nextLine();

        target.batalkan(jamSekarang, Integer.parseInt(target.getJam().split(":")[0]));
        daftarReservasi.remove(target);
    }

    // ================= MEMORY MANAGEMENT =================
    static void demoMemoryManagement() {
        System.out.println("\n===== DEMO MEMORY MANAGEMENT =====");

        System.out.println("\n[A] Typical Calling Sequence");
        System.out.println("main() -> demoMemoryManagement() -> hitungSisaKapasitas()");
        int sisa = hitungSisaKapasitas(4, 3);
        System.out.println("Kembali ke demoMemoryManagement(): sisa = " + sisa);

        Meja mejaA = new Meja(98, 4);
        Reservasi resA = new Reservasi("Demo", 3, "19:00", mejaA, 250000, "Roti Bakar", "Es Teh");
        System.out.println("main() -> demoMemoryManagement() -> Reservasi.hitungSelisihJam()");
        int selisih = resA.hitungSelisihJam(18, 19);
        System.out.println("Kembali ke demoMemoryManagement(): selisih = " + selisih + " jam");

        System.out.println("\n[B] Call Frames - Simple Variables");
        int jumlahOrang = 3;
        System.out.println("Sebelum dipanggil: jumlahOrang = " + jumlahOrang);
        tambahOrang(jumlahOrang);
        System.out.println("Sesudah dipanggil: jumlahOrang = " + jumlahOrang + " (tidak berubah)");

        int orangMeja = 3;
        System.out.println("Sebelum Meja.hitungSisaKursi: orangMeja = " + orangMeja);
        int sisaKursi = mejaA.hitungSisaKursi(orangMeja);
        System.out.println("Sesudah: orangMeja = " + orangMeja + " (tidak berubah), sisaKursi = " + sisaKursi);

        System.out.println("\n[C] Call Frames - Reference Variables");
        Meja mejaDemo = new Meja(99, 4);
        System.out.println("Sebelum: tersedia = " + mejaDemo.isTersedia() + ", alamat objek = " + System.identityHashCode(mejaDemo));
        pesanMeja(mejaDemo);
        System.out.println("Sesudah pesanMeja: tersedia = " + mejaDemo.isTersedia() + " (berubah, karena objek yang sama)");
        gantiReferensi(mejaDemo);
        System.out.println("Sesudah gantiReferensi: nomor meja = " + mejaDemo.getNomorMeja()
            + ", alamat objek = " + System.identityHashCode(mejaDemo) + " (tetap, referensi asli tidak berubah)");

        Meja mejaLama = new Meja(1, 4);
        Meja mejaBaru = new Meja(2, 6);
        Reservasi resC = new Reservasi("Karel", 4, "19:00", mejaLama, 250000, "Kentang Goreng", "Lemon Tea");
        mejaLama.setTersedia(false);
        System.out.println("\nmejaLama alamat = " + System.identityHashCode(mejaLama)
            + ", resC.getMeja() alamat = " + System.identityHashCode(resC.getMeja()) + " (objek yang sama)");
        resC.pindahMeja(mejaBaru);
        System.out.println("mejaLama tersedia = " + mejaLama.isTersedia() + ", mejaBaru tersedia = " + mejaBaru.isTersedia());
        System.out.println("resC.getMeja() alamat = " + System.identityHashCode(resC.getMeja()) + " (sekarang sama dengan mejaBaru)");
    }

    static int hitungSisaKapasitas(int kapasitas, int jumlah) {
        System.out.println("  [frame hitungSisaKapasitas] parameter: kapasitas=" + kapasitas + ", jumlah=" + jumlah);
        int sisa = kapasitas - jumlah;
        System.out.println("  [frame hitungSisaKapasitas] variabel lokal: sisa=" + sisa + " -> return, frame dihapus dari stack");
        return sisa;
    }

    static void tambahOrang(int jumlah) {
        jumlah = jumlah + 2;
        System.out.println("  [frame tambahOrang] jumlah (salinan) diubah jadi " + jumlah);
    }

    static void pesanMeja(Meja m) {
        System.out.println("  [frame pesanMeja] referensi m menunjuk ke alamat " + System.identityHashCode(m));
        m.setTersedia(false);
    }

    static void gantiReferensi(Meja m) {
        m = new Meja(100, 2);
        System.out.println("  [frame gantiReferensi] m (salinan referensi) sekarang menunjuk objek baru, alamat " + System.identityHashCode(m));
    }
}
