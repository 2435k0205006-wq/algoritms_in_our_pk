import java.util.Arrays;
import java.util.Comparator;

public class shortest {
    public static void main(String[] args) {

        String[] apps = {
                "Instagram", "Telegram", "YouTube",
                "TikTok", "Twitter", "WhatsApp",
                "Exsel", "Pinterest", "Chorome",
                "Nicepage ", "Chat cpt", " Inteleji idea",
                " Google", "Android Studio", "Word"
        };

        // Стабильная сортировка по длине названия
        Arrays.sort(apps, Comparator.comparingInt(String::length));

        // Выводим результат
        System.out.println("Названия с самыми короткими впереди (стабильная сортировка):");
        for (String app : apps) {
            System.out.println(app);
        }
    }
}
