
package model;

public class Transaksi {

    private int idTransaksi;
    private String tanggal;
    private String waktu;
    private int idUser;
    private int idPenyajian;
    private double totalTransaksi;
    private double totalBayar;
    private int idPembayaran;
    private double uang;
    private double kembalian;

    public Transaksi(
            int idTransaksi,
            String tanggal,
            String waktu,
            int idUser,
            int idPenyajian,
            double totalTransaksi,
            double totalBayar,
            int idPembayaran,
            double uang,
            double kembalian
    ) {
        this.idTransaksi = idTransaksi;
        this.tanggal = tanggal;
        this.waktu = waktu;
        this.idUser = idUser;
        this.idPenyajian = idPenyajian;
        this.totalTransaksi = totalTransaksi;
        this.totalBayar = totalBayar;
        this.idPembayaran = idPembayaran;
        this.uang = uang;
        this.kembalian = kembalian;
    }

    public int getIdTransaksi() {
        return idTransaksi;
    }

    public String getTanggal() {
        return tanggal;
    }

    public String getWaktu() {
        return waktu;
    }

    public int getIdUser() {
        return idUser;
    }

    public int getIdPenyajian() {
        return idPenyajian;
    }

    public double getTotalTransaksi() {
        return totalTransaksi;
    }

    public double getTotalBayar() {
        return totalBayar;
    }

    public int getIdPembayaran() {
        return idPembayaran;
    }

    public double getUang() {
        return uang;
    }

    public double getKembalian() {
        return kembalian;
    }
}
