import java.util.LinkedList;
import java.util.Queue;

public class queue {
    public static void main(String[] args) {

        // Исходный массив
        String[] apps = {
                "Instagram", "Telegram", "YouTube",
                "TikTok", "Twitter", "WhatsApp",
                "Exsel", "Pinterest", "Chorome",
                "Nicepage ", "Chat cpt", " Inteleji idea",
                " Google", "Android Studio", "Word"
        };

        // Создаем очередь
        Queue<String> queue = new LinkedList<>();

        // Кладем элементы массива в queue
        for (String app : apps) {
            queue.add(app); // FIFO
        }

        System.out.println("Элементы в том же порядке:");

        // Достаем элементы по очереди
        while (!queue.isEmpty()) {
            System.out.println(queue.poll()); // FIFO
        }
    }
}
