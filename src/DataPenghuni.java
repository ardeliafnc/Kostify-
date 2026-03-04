public class DataPenghuni {
    private static String nama;
    private static String kontak;
    private static String statusPenghuni; // ganti dari statusBayar

    public static void setData(String nama, String kontak, String statusPenghuni) {
        DataPenghuni.nama = nama;
        DataPenghuni.kontak = kontak;
        DataPenghuni.statusPenghuni = statusPenghuni;
    }

    public static String getNama() {
        return nama;
    }

    public static String getKontak() {
        return kontak;
    }

    public static String getStatusPenghuni() {
        return statusPenghuni;
    }
}
