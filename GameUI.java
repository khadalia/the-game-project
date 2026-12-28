import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/** Person 5: ekranlar, xal paneli və oyunun axışı. */
public class GameUI extends JPanel {
    public enum State { MENU, PLAYING, PAUSED, VICTORY, DEFEAT }

    private final CardLayout cards = new CardLayout();
    private final JPanel playScreen = new JPanel(new BorderLayout());
    private final JLabel scoreLabel = new JLabel();
    private final JLabel questionLabel = new JLabel();
    private final JLabel winScore = new JLabel();
    private final JLabel loseScore = new JLabel();
    private final PrincessDialogue princess = new PrincessDialogue();
    private final GameFlowListener listener;
    private State state = State.MENU;
    private Component gamePanel;
    private int score;

    public GameUI(GameFlowListener listener) {
        this.listener = listener;
        setLayout(cards);
        setPreferredSize(new Dimension(800, 600));

        add(screen("Cəngavər və Əjdaha", null,
                button("Başla", this::startNewGame),
                button("Çıxış", () -> System.exit(0))), State.MENU.name());

        JPanel top = new JPanel(new BorderLayout());
        top.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
        JPanel info = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        info.add(questionLabel);
        info.add(scoreLabel);
        top.add(info, BorderLayout.WEST);
        top.add(button("Pauza", this::togglePause), BorderLayout.EAST);
        playScreen.add(top, BorderLayout.NORTH);
        playScreen.add(princess, BorderLayout.SOUTH);
        add(playScreen, State.PLAYING.name());

        add(screen("Pauza", null,
                button("Davam et", this::togglePause),
                button("Yenidən başla", this::startNewGame),
                button("Əsas menyu", () -> show(State.MENU))), State.PAUSED.name());
        add(screen("Qələbə!", winScore,
                button("Yenidən oyna", this::startNewGame),
                button("Əsas menyu", () -> show(State.MENU))), State.VICTORY.name());
        add(screen("Məğlub oldun", loseScore,
                button("Yenidən oyna", this::startNewGame),
                button("Əsas menyu", () -> show(State.MENU))), State.DEFEAT.name());

        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("ESCAPE"), "pause");
        getActionMap().put("pause", new AbstractAction() {
            public void actionPerformed(ActionEvent e) { togglePause(); }
        });
        show(State.MENU);
    }

    // ===== Komanda yoldaşlarının çağıracağı metodlar =====

    /** Döyüş və sual panelini ortaya yerləşdirir. */
    public void setGamePanel(Component panel) {
        if (gamePanel != null) playScreen.remove(gamePanel);
        gamePanel = panel;
        playScreen.add(panel, BorderLayout.CENTER);
        playScreen.revalidate();
        playScreen.repaint();
    }

    /** Quiz sistemi: current 1-dən başlayır. */
    public void updateProgress(int current, int total, int newScore) {
        score = newScore;
        questionLabel.setText("Sual " + current + "/" + total);
        scoreLabel.setText("Xal: " + score);
    }

    public void princessSays(String message) { princess.say(message); }

    public void showVictory() { finish(State.VICTORY, winScore, PrincessDialogue.WIN); }

    public void showDefeat() { finish(State.DEFEAT, loseScore, PrincessDialogue.LOSE); }

    public State getState() { return state; }

    // ===== Daxili məntiq =====

    private void startNewGame() {
        score = 0;
        questionLabel.setText("");
        scoreLabel.setText("Xal: 0");
        princess.say(PrincessDialogue.START);
        show(State.PLAYING);
        listener.onNewGame();
    }

    private void togglePause() {
        if (state != State.PLAYING && state != State.PAUSED) return;
        boolean pause = state == State.PLAYING;
        show(pause ? State.PAUSED : State.PLAYING);
        listener.onPause(pause);
    }

    private void finish(State result, JLabel label, String line) {
        if (state != State.PLAYING) return;
        label.setText("<html><center>" + line + "<br>Yekun xal: " + score + "</center></html>");
        show(result);
    }

    private void show(State next) {
        state = next;
        cards.show(this, next.name());
    }

    private JButton button(String title, Runnable action) {
        JButton b = new JButton(title);
        b.setFont(new Font("SansSerif", Font.BOLD, 16));
        b.setFocusable(false);
        b.addActionListener(e -> action.run());
        return b;
    }

    private JPanel screen(String title, JLabel subtitle, JButton... buttons) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(30, 30, 55));
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.insets = new Insets(8, 8, 8, 8);
        JLabel heading = new JLabel(title);
        heading.setFont(new Font("SansSerif", Font.BOLD, 36));
        heading.setForeground(Color.WHITE);
        panel.add(heading, c);
        if (subtitle != null) {
            subtitle.setForeground(Color.WHITE);
            subtitle.setFont(new Font("SansSerif", Font.PLAIN, 18));
            panel.add(subtitle, c);
        }
        c.fill = GridBagConstraints.HORIZONTAL;
        for (JButton b : buttons) panel.add(b, c);
        return panel;
    }
}
