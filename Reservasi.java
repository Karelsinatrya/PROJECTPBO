// Subclass Pertama dari Induk Class Transaksi
public class Reservasi extends Transaksi {
    private String nama, jam, makananGratis, minumanGratis;
    private int jumlah;
    private Meja meja;

    public Reservasi(String nama, int jumlah, String jam, Meja meja,
                     double deposit, String makananGratis, String minumanGratis) {
        super(deposit);
        this.nama = nama;
        this.jumlah = jumlah;
        this.jam = jam;
        this.meja = meja;
        this.makananGratis = makananGratis;
        this.minumanGratis = minumanGratis;
    }

    public String getNama() {
         return nama; 
        }
    public String getJam() {
         return jam; 
        }
    public int getJumlah() {
         return jumlah; 
        }
    public Meja getMeja() {
         return meja; 
        }
    public String getMakananGratis() {
         return makananGratis; }
    public String getMinumanGratis() {
         return minumanGratis; 
        }

    protected void setNama(String nama) {
         this.nama = nama; 
        }
    protected void setJam(String jam) {
         this.jam = jam; 
        }
    protected void setJumlah(int jumlah) {
         this.jumlah = jumlah; 
        }

    public void tampilkanInfo() {
        System.out.println(nama + " | " + jumlah + " orang | jam " + jam
                + " | meja " + meja.getNomorMeja() + " | deposit " + getDeposit()
                + " | bonus: " + makananGratis + " + " + minumanGratis);
    }

    public void batalkan(int jamSekarang, int jamReservasi) {
        if (jamReservasi - jamSekarang < 1) {
            System.out.println("Dibatalkan mendadak, deposit hangus: Rp" + getDeposit());
        } else {
            System.out.println("Dibatalkan, deposit dikembalikan: Rp" + getDeposit());
        }
        meja.setTersedia(true);
    }

    public int hitungSelisihJam(int jamSekarang, int jamReservasi) {
        System.out.println("  [frame hitungSelisihJam] parameter: jamSekarang="
                + jamSekarang + ", jamReservasi=" + jamReservasi);
        int selisih = jamReservasi - jamSekarang;
        System.out.println("  [frame hitungSelisihJam] variabel lokal: selisih="
                + selisih + " -> return, frame dihapus dari stack");
        return selisih;
    }

    public void pindahMeja(Meja mejaBaru) {
        System.out.println("  [frame pindahMeja] field meja lama -> alamat "
                + System.identityHashCode(this.meja));
        System.out.println("  [frame pindahMeja] parameter mejaBaru -> alamat "
                + System.identityHashCode(mejaBaru));
        this.meja.setTersedia(true);
        mejaBaru.setTersedia(false);
        this.meja = mejaBaru;
        System.out.println("  [frame pindahMeja] field meja sekarang -> alamat "
                + System.identityHashCode(this.meja));
    }
}
