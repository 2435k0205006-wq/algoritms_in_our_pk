import java.util.Deque;
import java.util.LinkedList;

public class deque {
    public static void main(String[] args) {

        // Исходный массив
        String[] apps = {
                "Instagram", "Telegram", "YouTube",
                "TikTok", "Twitter", "WhatsApp",
                "Exsel", "Pinterest", "Chorome",
                "Nicepage ", "Chat cpt", " Inteleji idea",
                " Google", "Android Studio", "Word"
        };

        // Создаем Deque как стек
        Deque<String> deque = new LinkedList<>();

        // Кладем элементы массива в deque (как стек)
        for (String app : apps) {
            deque.addLast(app); // аналог push()
        }

        System.out.println("Элементы в обратном порядке:");

        // Достаем элементы (как pop)
        while (!deque.isEmpty()) {
            System.out.println(deque.removeLast()); // аналог pop()
        }
    }
}
