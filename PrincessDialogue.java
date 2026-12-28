import javax.swing.*;
import java.awt.*;
import java.io.File;

/** Aşağıdakı dialoq qutusu: princess şəkli + mətn. */
public class PrincessDialogue extends JPanel {
    public static final String START = "Cəngavər, əjdaha məni əsir götürüb! Java biliyin qılıncın olacaq.";
    public static final String CORRECT = "Əla! Əjdaha zəifləyir!";
    public static final String WRONG = "Ehtiyatlı ol! Əjdaha hücum edir!";
    public static final String WIN = "Sən bacardın! Krallıq xilas oldu.";
    public static final String LOSE = "Təslim olma, yenidən cəhd et!";

    private final JLabel text = new JLabel();

    public PrincessDialogue() {
        super(new BorderLayout(12, 0));
        setBackground(new Color(255, 228, 240));
        setBorder(BorderFactory.createEmptyBorder(10, 14, 10, 14));
        if (new File("assets/princess.png").exists()) {
            Image img = new ImageIcon("assets/princess.png").getImage();
            // SCALE_REPLICATE pixel art-ı bulanıqlaşdırmır
            add(new JLabel(new ImageIcon(img.getScaledInstance(64, 64, Image.SCALE_REPLICATE))), BorderLayout.WEST);
        }
        text.setFont(new Font("SansSerif", Font.BOLD, 15));
        text.setForeground(new Color(60, 20, 50));
        add(text, BorderLayout.CENTER);
    }

    public void say(String message) {
        text.setText("<html>Princess: " + message + "</html>");
    }
}
