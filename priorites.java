import java.util.Arrays;

public class priorites {
    public static void main(String[] args) {

        // Массив с названиями приложений
        String[] apps = {
                "Instagram", "Telegram", "YouTube",
                "TikTok", "Twitter", "WhatsApp",
                "Facebook", "Snapchat", "Gmail",
                "Chrome", "Spotify", "Viber",
                "Maps", "Drive", "Docs"
        };

        // Массив с важностью (чем выше число, тем выше приоритет)
        int[] priority = {
                5, 8, 7,
                3, 15, 9,
                4, 2, 1,
                5, 6, 3,
                78, 4, 1
        };

        // Сортировка по приоритету (Priority Scheduling)
        // Используем простой метод: пузырёк с синхронной перестановкой двух массивов
        for (int i = 0; i < priority.length - 1; i++) {
            for (int j = 0; j < priority.length - i - 1; j++) {
                if (priority[j] < priority[j + 1]) {
                    // Меняем местами приоритеты
                    int tempPriority = priority[j];
                    priority[j] = priority[j + 1];
                    priority[j + 1] = tempPriority;

                    // Меняем местами соответствующие приложения
                    String tempApp = apps[j];
                    apps[j] = apps[j + 1];
                    apps[j + 1] = tempApp;
                }
            }
        }

        // Вывод приложений по приоритету
        System.out.println("Приложения по приоритету (важность по убыванию):");
        for (int i = 0; i < apps.length; i++) {
            System.out.println(apps[i] + " - Важность: " + priority[i]);
        }
    }
}
