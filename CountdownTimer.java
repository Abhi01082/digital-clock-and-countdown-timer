import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CountdownTimer extends JFrame {
    private JLabel timerLabel;
    private int secondsLeft = 60;
    public CountdownTimer() {
        setTitle("Countdown Timer");
        setSize(300, 100);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        timerLabel = new JLabel("01:00", SwingConstants.CENTER);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 32));
        add(timerLabel);
        setVisible(true);

        Timer timer = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (secondsLeft > 0) {
                    secondsLeft--;
                    timerLabel.setText(formatTime(secondsLeft));
                } else {
                    timerLabel.setText("TIME UP!");
                    ((Timer)e.getSource()).stop();
                }
            }
        });
        timer.start();
    }

    private String formatTime(int totalSeconds) {
        int min = totalSeconds / 60;
        int sec = totalSeconds % 60;
        return String.format("%02d:%02d", min, sec);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CountdownTimer::new);
    }
}
