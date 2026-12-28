import javax.swing.*;

/** Yalnız sənin hissəni sınamaq üçün. Birləşdirəndə lazım olmayacaq. */
public class UIDemo {
    private static GameUI ui;
    private static int question, score;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ui = new GameUI(new GameFlowListener() {
                public void onNewGame() {
                    question = 1;
                    score = 0;
                    ui.updateProgress(question, 5, score);
                }
                public void onPause(boolean paused) { }
            });

            JButton correct = new JButton("Düz cavab (test)");
            correct.addActionListener(e -> {
                score += 10;
                ui.princessSays(PrincessDialogue.CORRECT);
                if (question == 5) {
                    ui.updateProgress(question, 5, score);
                    ui.showVictory();
                } else {
                    ui.updateProgress(++question, 5, score);
                }
            });
            JButton lose = new JButton("Məğlubiyyət (test)");
            lose.addActionListener(e -> ui.showDefeat());

            JPanel fakeGame = new JPanel();
            fakeGame.add(correct);
            fakeGame.add(lose);
            ui.setGamePanel(fakeGame);

            JFrame frame = new JFrame("Cəngavər və Əjdaha");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(ui);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
