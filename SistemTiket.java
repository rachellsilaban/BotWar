public class SistemTiket {

    // Variabel Global
    private int tiketTersedia = 10;

    // Method Thread-Safe
    public synchronized void beliTiket(int jumlah, String namaBot) {

        System.out.println(namaBot + " mencoba membeli " + jumlah + " tiket...");

        if (tiketTersedia >= jumlah) {
            try {
                // Simulasi loading server
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            tiketTersedia -= jumlah;

            System.out.println(namaBot + " BERHASIL membeli "
                    + jumlah + " tiket.");

            System.out.println("Sisa tiket: " + tiketTersedia);
            System.out.println("--------------------------------");
        } else {
            System.out.println(namaBot
                    + " GAGAL membeli tiket. Tiket tersisa hanya "
                    + tiketTersedia);
            System.out.println("--------------------------------");
        }
    }
}