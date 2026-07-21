import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class TicTacToe implements ActionListener {

    // Components Declare kar rahe hain
    private JFrame frame;
    private JPanel boardPanel;
    private JLabel statusLabel;
    private JButton[] buttons = new JButton[9];
    private JButton resetButton;

    // Game Variables
    private boolean xTurn = true; // true = 'X' ki turn, false = 'O' ki turn
    private int moveCount = 0;
    private boolean gameOver = false;

    public TicTacToe() {
        // 1. Frame Window Configuration
        frame = new JFrame("Tic-Tac-Toe Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 500);
        frame.setLayout(new BorderLayout());

        // 2. Status Label (Top Panel)
        statusLabel = new JLabel("Player X's Turn", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 20));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        frame.add(statusLabel, BorderLayout.NORTH);

        // 3. Board Panel (3x3 Grid)
        boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(3, 3, 5, 5));
        boardPanel.setBackground(Color.BLACK);

        // 9 Buttons Create aur Board me add karna
        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton("");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 40));
            buttons[i].setFocusable(false);
            buttons[i].setBackground(Color.WHITE);
            buttons[i].addActionListener(this);
            boardPanel.add(buttons[i]);
        }
        frame.add(boardPanel, BorderLayout.CENTER);

        // 4. Reset Button (Bottom Panel)
        resetButton = new JButton("Restart Game");
        resetButton.setFont(new Font("Arial", Font.BOLD, 16));
        resetButton.setFocusable(false);
        resetButton.addActionListener(e -> resetGame());
        frame.add(resetButton, BorderLayout.SOUTH);

        frame.setLocationRelativeTo(null); // Center Screen par open hoga
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameOver) return;

        JButton clickedButton = (JButton) e.getSource();

        // Agar button pehle se clicked hai toh kuch mat karo
        if (!clickedButton.getText().equals("")) {
            return;
        }

        // Click ke hisab se X ya O set karo
        if (xTurn) {
            clickedButton.setText("X");
            clickedButton.setForeground(Color.RED);
            statusLabel.setText("Player O's Turn");
        } else {
            clickedButton.setText("O");
            clickedButton.setForeground(Color.BLUE);
            statusLabel.setText("Player X's Turn");
        }

        moveCount++;
        checkWinner();

        // Turn badlo
        xTurn = !xTurn;
    }

    // Winner Check karne ka function
    private void checkWinner() {
        // Winning combinations (Index basis par)
        int[][] winPatterns = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // Rows
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // Columns
            {0, 4, 8}, {2, 4, 6}             // Diagonals
        };

        for (int[] pattern : winPatterns) {
            String b1 = buttons[pattern[0]].getText();
            String b2 = buttons[pattern[1]].getText();
            String b3 = buttons[pattern[2]].getText();

            if (!b1.equals("") && b1.equals(b2) && b2.equals(b3)) {
                // Winner mil gaya!
                highlightWinningButtons(pattern[0], pattern[1], pattern[2]);
                statusLabel.setText("Player " + b1 + " Wins!");
                gameOver = true;
                return;
            }
        }

        // Agar saare moves ho gaye aur koi nahi jeeta -> Draw
        if (moveCount == 9 && !gameOver) {
            statusLabel.setText("It's a Draw!");
            gameOver = true;
        }
    }

    // Winning Buttons ko Green Highlight karne ke liye
    private void highlightWinningButtons(int i, int j, int k) {
        buttons[i].setBackground(Color.GREEN);
        buttons[j].setBackground(Color.GREEN);
        buttons[k].setBackground(Color.GREEN);
    }

    // Game Reset Function
    private void resetGame() {
        xTurn = true;
        moveCount = 0;
        gameOver = false;
        statusLabel.setText("Player X's Turn");

        for (int i = 0; i < 9; i++) {
            buttons[i].setText("");
            buttons[i].setBackground(Color.WHITE);
        }
    }

    // Main Method to Run Game
    public static void main(String[] args) {
        // Swing GUI thread safety ke liye EDT par run karna achha rehta hai
        SwingUtilities.invokeLater(() -> new TicTacToe());
    }
}