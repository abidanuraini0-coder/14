public class SistemTiket {

    private int tiketTersedia = 10;

    // synchronized diperlukan agar hanya satu thread yang dapat
    // mengakses method ini pada satu waktu sehingga tidak terjadi
    // penjualan tiket melebihi stok (race condition).
    public synchronized void beliTiket(int jumlah, String namaBot) {

        System.out.println(namaBot + " ingin membeli " + jumlah + " tiket.");

        if (tiketTersedia >= jumlah) {
            try {
                Thread.sleep(100); // simulasi loading server
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            tiketTersedia -= jumlah;

            System.out.println(namaBot + " BERHASIL membeli "
                    + jumlah + " tiket.");
            System.out.println("Sisa tiket : " + tiketTersedia);
        } else {
            System.out.println(namaBot
                    + " GAGAL membeli tiket. Tiket tersisa hanya "
                    + tiketTersedia);
        }
    }
}