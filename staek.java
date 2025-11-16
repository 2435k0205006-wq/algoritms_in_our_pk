import java.util.Stack;

public class staek {
    public static void main(String[] args) {

        // Исходный массив
        String[] apps = {
                "Instagram", "Telegram", "YouTube",
                "TikTok", "Twitter", "WhatsApp",
                "Exsel", "Pinterest", "Chorome",
                "Nicepage ", "Chat cpt", " Inteleji idea",
                " Google", "Android Studio", "Word"
        };

        // Создаем стек
        Stack<String> stack = new Stack<>();

        // Кладем элементы массива в стек
        for (String app : apps) {
            stack.push(app);
        }

        System.out.println("Элементы в обратном порядке:");

        // Достаем элементы из стека (в обратном порядке)
        while (!stack.isEmpty()) {
            System.out.println(stack.pop());
        }
    }
}
