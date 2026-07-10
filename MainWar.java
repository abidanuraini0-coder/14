public class MainWar {

    public static void main(String[] args) {

        // Membuat satu objek SistemTiket
        SistemTiket sistem = new SistemTiket();

        // Membuat satu objek BotCalo
        BotCalo bot = new BotCalo(sistem);

        // Membuat 3 Thread
        Thread botA = new Thread(bot, "Bot A");
        Thread botB = new Thread(bot, "Bot B");
        Thread botC = new Thread(bot, "Bot C");

        // Menjalankan thread
        botA.start();
        botB.start();
        botC.start();
    }
}