import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SignatureGenerator {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Генератор подписи");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 450);
        frame.setLayout(new BorderLayout());

        // Панель по центру
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel label = new JLabel("Введите текст для подписи:");
        label.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Маленькое поле ввода
        JTextField input = new JTextField(15);
        input.setMaximumSize(input.getPreferredSize());
        input.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton button = new JButton("Сгенерировать подписи");
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Места для 6 вариантов подписи
        JLabel sign1 = new JLabel("");
        JLabel sign2 = new JLabel("");
        JLabel sign3 = new JLabel("");
        JLabel sign4 = new JLabel("");
        JLabel sign5 = new JLabel("");
        JLabel sign6 = new JLabel("");

        // Красивые шрифты
        Font f1 = new Font("Serif", Font.ITALIC, 20);
        Font f2 = new Font("Monospaced", Font.BOLD, 20);
        Font f3 = new Font("SansSerif", Font.PLAIN, 20);

        sign1.setFont(f1);
        sign2.setFont(f2);
        sign3.setFont(f3);
        sign4.setFont(f3);
        sign5.setFont(f3);
        sign6.setFont(f3);

        sign1.setAlignmentX(Component.CENTER_ALIGNMENT);
        sign2.setAlignmentX(Component.CENTER_ALIGNMENT);
        sign3.setAlignmentX(Component.CENTER_ALIGNMENT);
        sign4.setAlignmentX(Component.CENTER_ALIGNMENT);
        sign5.setAlignmentX(Component.CENTER_ALIGNMENT);
        sign6.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Генерация всех стилей
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = input.getText().trim();
                if (text.isEmpty()) return;

                sign1.setText("Волнистая:   " + wave(text));
                sign2.setText("Суженная:    " + narrow(text));
                sign3.setText("Украшенная:  " + deco(text));
                sign4.setText("Перечёркнутая: " + strike(text));
                sign5.setText("С ☻:         " + smile(text));
                sign6.setText("Похожая, но стилизованная: " + similar(text));
            }
        });

        panel.add(label);
        panel.add(Box.createVerticalStrut(8));
        panel.add(input);
        panel.add(Box.createVerticalStrut(12));
        panel.add(button);
        panel.add(Box.createVerticalStrut(20));

        panel.add(sign1);
        panel.add(sign2);
        panel.add(sign3);
        panel.add(sign4);
        panel.add(sign5);
        panel.add(sign6);

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    // --- СТИЛИ ПОДПИСЕЙ ---

    // Волнистая подпись
    static String wave(String t) {
        StringBuilder r = new StringBuilder();
        for (int i = 0; i < t.length(); i++) {
            r.append(t.charAt(i));
            r.append(i % 2 == 0 ? "~" : "^");
        }
        return r.toString();
    }

    // Суженная подпись
    static String narrow(String t) {
        return t.replaceAll("", "\u200A").trim();
    }

    // Украшенная ✦
    static String deco(String t) {
        return "✦ " + t + " ✦";
    }

    // Перечёркнутая HTML
    static String strike(String t) {
        StringBuilder r = new StringBuilder("<html>");
        for (char c : t.toCharArray()) {
            r.append("<strike>").append(c).append("</strike>");
        }
        r.append("</html>");
        return r.toString();
    }

    // Смайлики ☻
    static String smile(String t) {
        return "☻ " + t + " ☻";
    }

    // Похожая, но стилизованная (чуть видоизмененная)
    static String similar(String t) {
        return t.replace("a", "ɑ")
                .replace("e", "є")
                .replace("o", "օ")
                .replace("p", "ρ")
                .replace("c", "ς");
    }
}
