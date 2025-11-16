import java.util.Arrays;
import java.util.Comparator;

public class longest {
    public static void main(String[] args) {

        String[] apps = {
                "Instagram", "Telegram", "YouTube",
                "TikTok", "Twitter", "WhatsApp",
                "Facebook", "Snapchat", "Gmail",
                "Chrome", "Spotify", "Viber",
                "Maps", "Drive", "Docs"
        };

        // Сортировка по длине по убыванию (самые длинные впереди)
        Arrays.sort(apps, Comparator.comparingInt(String::length).reversed());

        // Вывод результата
        System.out.println("Названия с самыми длинными впереди:");
        for (String app : apps) {
            System.out.println(app);
        }
    }
}
