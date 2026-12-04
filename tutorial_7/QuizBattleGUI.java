import javax.swing.*;
import java.awt.event.*;

/**
 * QuizBattleGUI.java
 * Tutorial 7 (Week 10) - Programming Quiz Battle
 * A small Swing window that shows a question with two answer buttons.
 * Clicking the right answer defeats the Code Boss.
 */
public class QuizBattleGUI extends JFrame implements ActionListener {

    // to initialize the class, but what class?
    JLabel lblQuestion;
    JLabel lblResult;

    JButton btn1;
    JButton btn2;

    Questions question;

    public QuizBattleGUI() {

        // name appropriate title
        setTitle("Programming Quiz Battle");

        // set the size, find out the suitable size
        setSize(420, 260);

        // set layout(null)
        setLayout(null);

        // by default set to close method
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        question = new Questions("Which keyword creates an object?", "new", "class", "new");

        lblQuestion = new JLabel(question.getQuestion());
        lblQuestion.setBounds(50, 20, 320, 30);

        btn1 = new JButton(question.getOption1());
        btn1.setBounds(50, 80, 120, 40);

        btn2 = new JButton(question.getOption2());
        btn2.setBounds(200, 80, 120, 40);

        lblResult = new JLabel("Answer the question!");
        lblResult.setBounds(50, 150, 300, 30);

        // let the buttons react when clicked
        btn1.addActionListener(this);
        btn2.addActionListener(this);

        add(lblQuestion);
        add(btn1);
        add(btn2);
        add(lblResult);

        setLocationRelativeTo(null);   // open in the middle of the screen
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        JButton button = (JButton) e.getSource();

        if (question.isCorrect(button.getText())) {

            lblResult.setText("Correct! You defeated the Code Boss!");

        } else {

            lblResult.setText("Wrong! Try Again!");

        }
    }

    // the main entry point to open the app, what is it?
    public static void main(String[] args) {

        new QuizBattleGUI();   // to run the app

    }
}
