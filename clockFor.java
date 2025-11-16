public class clockFor {
    public static void main(String[] args) {

        String[] apps = {
                "Instagram", "Telegram", "YouTube",
                "TikTok", "Twitter", "WhatsApp",
                "Exsel", "Pinterest", "Chorome",
                "Nicepage ", "Chat cpt", " Inteleji idea",
                " Google", "Android Studio", "Word"
        };

        int n = apps.length;

        // Стартовая позиция (например 0)
        int start = 0;

        System.out.println("Кольцевой обход массива (clock-for):");

        // Обходим массив по кругу 12 раз
        for (int i = 0; i < 29; i++) {
            int index = (start + i) % n;  // ЦИКЛИЧЕСКИЙ ПЕРЕХОД
            System.out.println(apps[index]);
        }
    }
}
