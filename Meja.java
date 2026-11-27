public class Meja {
    private int nomorMeja, kapasitas;
    private boolean tersedia = true;

    public Meja(int nomorMeja, int kapasitas) {
        this.nomorMeja = nomorMeja;
        this.kapasitas = kapasitas;
    }

    public int getNomorMeja() { return nomorMeja; }
    public int getKapasitas() { return kapasitas; }
    public boolean isTersedia() { return tersedia; }

    public void setTersedia(boolean tersedia) { this.tersedia = tersedia; }
    protected void setNomorMeja(int nomorMeja) { this.nomorMeja = nomorMeja; }
    protected void setKapasitas(int kapasitas) { this.kapasitas = kapasitas; }

    public int hitungSisaKursi(int jumlahOrang) {
        System.out.println("  [frame hitungSisaKursi] parameter jumlahOrang="
                + jumlahOrang + " (salinan nilai)");
        int sisa = kapasitas - jumlahOrang;
        jumlahOrang = 0;
        System.out.println("  [frame hitungSisaKursi] sisa=" + sisa
                + ", jumlahOrang (salinan) diubah jadi " + jumlahOrang);
        return sisa;
    }
}
