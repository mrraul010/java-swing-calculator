import java.awt.Color;
import java.awt.Font;

import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class calculator implements ActionListener {
    boolean plusOperatorClicked = false;
    boolean minusOperatorClicked = false;
    boolean multipOperatorClicked = false;
    boolean divideOperatorClicked = false;
    String oldvalue;
    int calculation;

    JFrame jf;
    JLabel displayLabel;
    JButton sevenButton;
    JButton eightbutton;
    JButton ninebutton;
    JButton fourbutton;
    JButton fivebutton;
    JButton sixbutton;
    JButton onebutton;
    JButton twobutton;
    JButton threebutton;
    JButton dividebutton;
    JButton multipbutton;
    JButton minusbutton;
    JButton dotbutton;
    JButton zerobutton;
    JButton equalbutton, clearbutton, plusbutton;

    public calculator() {
        jf = new JFrame("calculator");
        jf.setLayout(null);
        jf.setSize(500, 600);

        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLocation(300, 130);

        displayLabel = new JLabel("0");
        displayLabel.setBounds(20, 40, 440, 60);
        displayLabel.setFont(new Font("Arial", Font.BOLD, 40));
        displayLabel.setBorder(BorderFactory.createLineBorder(Color.gray, 2));
        displayLabel.setBackground(new Color(240, 240, 240));
        displayLabel.setOpaque(true);

        displayLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        displayLabel.setForeground(Color.black);
        jf.add(displayLabel);

        sevenButton = new JButton("7");
        sevenButton.setBounds(30, 130, 80, 80);
        sevenButton.setFont(new Font("Arial", Font.PLAIN, 40));
        sevenButton.addActionListener(this);
        jf.add(sevenButton);

        eightbutton = new JButton("8");
        eightbutton.setBounds(130, 130, 80, 80);
        eightbutton.setFont(new Font("Arial", Font.PLAIN, 40));
        eightbutton.addActionListener(this);
        jf.add(eightbutton);

        ninebutton = new JButton("9");
        ninebutton.setBounds(230, 130, 80, 80);
        ninebutton.setFont(new Font("Arial", Font.PLAIN, 40));
        ninebutton.addActionListener(this);
        jf.add(ninebutton);

        fourbutton = new JButton("4");
        fourbutton.setBounds(30, 230, 80, 80);
        fourbutton.setFont(new Font("Arial", Font.PLAIN, 40));
        fourbutton.addActionListener(this);
        jf.add(fourbutton);

        fivebutton = new JButton("5");
        fivebutton.setBounds(130, 230, 80, 80);
        fivebutton.setFont(new Font("Arial", Font.PLAIN, 40));
        fivebutton.addActionListener(this);
        jf.add(fivebutton);

        sixbutton = new JButton("6");
        sixbutton.setBounds(230, 230, 80, 80);
        sixbutton.setFont(new Font("Arial", Font.PLAIN, 40));
        sixbutton.addActionListener(this);
        jf.add(sixbutton);

        onebutton = new JButton("1");
        onebutton.setBounds(30, 330, 80, 80);
        onebutton.setFont(new Font("Arial", Font.PLAIN, 40));
        onebutton.addActionListener(this);
        jf.add(onebutton);

        twobutton = new JButton("2");
        twobutton.setBounds(130, 330, 80, 80);
        twobutton.setFont(new Font("Arial", Font.PLAIN, 40));
        twobutton.addActionListener(this);
        jf.add(twobutton);

        threebutton = new JButton("3");
        threebutton.setBounds(230, 330, 80, 80);
        threebutton.setFont(new Font("Arial", Font.PLAIN, 40));
        threebutton.addActionListener(this);
        jf.add(threebutton);

        dividebutton = new JButton("/");
        dividebutton.setBounds(330, 130, 80, 80);
        dividebutton.setFont(new Font("Arial", Font.PLAIN, 40));
        dividebutton.addActionListener(this);
        jf.add(dividebutton);

        multipbutton = new JButton("X");
        multipbutton.setBounds(330, 230, 80, 80);
        multipbutton.setFont(new Font("Arial", Font.PLAIN, 40));
        multipbutton.addActionListener(this);
        jf.add(multipbutton);

        minusbutton = new JButton("-");
        minusbutton.setBounds(330, 330, 80, 80);
        minusbutton.addActionListener(this);
        minusbutton.setFont(new Font("Arial", Font.PLAIN, 40));
        jf.add(minusbutton);

        dotbutton = new JButton(".");
        dotbutton.setBounds(30, 430, 80, 80);
        dotbutton.setFont(new Font("Arial", Font.PLAIN, 40));
        dotbutton.addActionListener(this);
        jf.add(dotbutton);

        zerobutton = new JButton("0");
        zerobutton.setBounds(130, 430, 80, 80);
        zerobutton.setFont(new Font("Arial", Font.PLAIN, 40));
        zerobutton.addActionListener(this);
        jf.add(zerobutton);

        equalbutton = new JButton("=");
        equalbutton.setBounds(330, 430, 80, 80);
        equalbutton.addActionListener(this);

        equalbutton.setFont(new Font("Arial", Font.PLAIN, 40));
        equalbutton.setBackground(Color.GREEN);
        equalbutton.setForeground(Color.WHITE);

        jf.add(equalbutton);

        plusbutton = new JButton("+");
        plusbutton.setBounds(230, 430, 80, 80);
        plusbutton.setFont(new Font("Arial", Font.PLAIN, 40));
        plusbutton.addActionListener(this);
        jf.add(plusbutton);

        clearbutton = new JButton("clear");
        clearbutton.setBounds(420, 430, 80, 80);
        clearbutton.setBackground(Color.RED);
        clearbutton.setForeground(Color.WHITE);
        clearbutton.addActionListener(this);
        jf.add(clearbutton);

        jf.setVisible(true);
    }

    public static void main(String[] args) {
        new calculator();
    }

    @Override
    public void actionPerformed(java.awt.event.ActionEvent e) {
        // TODO Auto-generated method stub
        if (e.getSource() == sevenButton) {

            if (plusOperatorClicked) {
                displayLabel.setText("7");
                plusOperatorClicked = false;

            } else if (minusOperatorClicked) {
                displayLabel.setText("7");
                minusOperatorClicked = false;
            } else if (multipOperatorClicked) {
                displayLabel.setText("7");
                multipOperatorClicked = false;
            } else if (divideOperatorClicked) {
                displayLabel.setText("7");
                divideOperatorClicked = false;

            }

            else {

                // displayLabel.setText(displayLabel.getText() + "7");
                if (displayLabel.getText().equals("0")) {
                    displayLabel.setText("7");
                } else {
                    displayLabel.setText(displayLabel.getText() + "7");
                }
            }

        } else if (e.getSource() == eightbutton) {

            if (plusOperatorClicked) {
                displayLabel.setText("8");
                plusOperatorClicked = false;

            } else if (minusOperatorClicked) {
                displayLabel.setText("8");
                minusOperatorClicked = false;
            } else if (multipOperatorClicked) {
                displayLabel.setText("8");
                multipOperatorClicked = false;
            } else if (divideOperatorClicked) {
                displayLabel.setText("8");
                divideOperatorClicked = false;
            } else {
                if (displayLabel.getText().equals("0")) {
                    displayLabel.setText("8");
                } else {
                    displayLabel.setText(displayLabel.getText() + "8");
                }
                // displayLabel.setText(displayLabel.getText() + "8");
            }

        } else if (e.getSource() == ninebutton) {

            if (plusOperatorClicked) {
                displayLabel.setText("9");
                plusOperatorClicked = false;

            } else if (minusOperatorClicked) {
                displayLabel.setText("9");
                minusOperatorClicked = false;
            } else if (multipOperatorClicked) {
                displayLabel.setText("9");
                multipOperatorClicked = false;
            } else if (divideOperatorClicked) {
                displayLabel.setText("9");
                divideOperatorClicked = false;
            } else {
                if (displayLabel.getText().equals("0")) {
                    displayLabel.setText("9");
                } else {
                    displayLabel.setText(displayLabel.getText() + "9");
                }
                // displayLabel.setText(displayLabel.getText() + "9");
            }

        } else if (e.getSource() == fourbutton) {
            if (plusOperatorClicked) {
                displayLabel.setText("4");
                plusOperatorClicked = false;

            } else if (minusOperatorClicked) {
                displayLabel.setText("4");
                minusOperatorClicked = false;
            } else if (multipOperatorClicked) {
                displayLabel.setText("4");
                multipOperatorClicked = false;
            } else if (divideOperatorClicked) {
                displayLabel.setText("4");
                divideOperatorClicked = false;
            } else {
                if (displayLabel.getText().equals("0")) {
                    displayLabel.setText("4");
                } else {
                    displayLabel.setText(displayLabel.getText() + "4");
                }
                // displayLabel.setText(displayLabel.getText() + "4");
            }

        } else if (e.getSource() == fivebutton) {
            if (plusOperatorClicked) {
                displayLabel.setText("5");
                plusOperatorClicked = false;

            } else if (minusOperatorClicked) {
                displayLabel.setText("5");
                minusOperatorClicked = false;
            } else if (multipOperatorClicked) {
                displayLabel.setText("5");
                multipOperatorClicked = false;
            } else if (divideOperatorClicked) {
                displayLabel.setText("5");
                divideOperatorClicked = false;
            } else {
                if (displayLabel.getText().equals("0")) {
                    displayLabel.setText("5");
                } else {
                    displayLabel.setText(displayLabel.getText() + "5");
                }
                // displayLabel.setText(displayLabel.getText() + "5");
            }

        } else if (e.getSource() == sixbutton) {
            if (plusOperatorClicked) {
                displayLabel.setText("6");
                plusOperatorClicked = false;

            } else if (minusOperatorClicked) {
                displayLabel.setText("6");
                minusOperatorClicked = false;
            } else if (multipOperatorClicked) {
                displayLabel.setText("6");
                multipOperatorClicked = false;
            } else if (divideOperatorClicked) {
                displayLabel.setText("6");
                divideOperatorClicked = false;
            } else {
                if (displayLabel.getText().equals("0")) {
                    displayLabel.setText("6");
                } else {
                    displayLabel.setText(displayLabel.getText() + "6");
                }
                // displayLabel.setText(displayLabel.getText() + "6");
            }

        } else if (e.getSource() == onebutton) {
            if (plusOperatorClicked) {
                displayLabel.setText("1");
                plusOperatorClicked = false;

            } else if (minusOperatorClicked) {
                displayLabel.setText("1");
                minusOperatorClicked = false;
            } else if (multipOperatorClicked) {
                displayLabel.setText("1");
                multipOperatorClicked = false;
            } else if (divideOperatorClicked) {
                displayLabel.setText("1");
                divideOperatorClicked = false;
            } else {
                if (displayLabel.getText().equals("0")) {
                    displayLabel.setText("1");
                } else {
                    displayLabel.setText(displayLabel.getText() + "1");
                }
                // displayLabel.setText(displayLabel.getText() + "1");
            }

        } else if (e.getSource() == twobutton) {

            if (plusOperatorClicked) {
                displayLabel.setText("2");
                plusOperatorClicked = false;

            } else if (minusOperatorClicked) {
                displayLabel.setText("2");
                minusOperatorClicked = false;
            } else if (multipOperatorClicked) {
                displayLabel.setText("2");
                multipOperatorClicked = false;
            } else if (divideOperatorClicked) {
                displayLabel.setText("2");
                divideOperatorClicked = false;
            } else {
                if (displayLabel.getText().equals("0")) {
                    displayLabel.setText("2");
                } else {
                    displayLabel.setText(displayLabel.getText() + "2");
                }
                // displayLabel.setText(displayLabel.getText() + "2");
            }

        } else if (e.getSource() == threebutton) {
            if (plusOperatorClicked) {
                displayLabel.setText("3");
                plusOperatorClicked = false;

            } else if (minusOperatorClicked) {
                displayLabel.setText("3");
                minusOperatorClicked = false;
            } else if (multipOperatorClicked) {
                displayLabel.setText("3");
                multipOperatorClicked = false;
            } else if (divideOperatorClicked) {
                displayLabel.setText("3");
                divideOperatorClicked = false;
            } else {
                if (displayLabel.getText().equals("0")) {
                    displayLabel.setText("3");
                } else {
                    displayLabel.setText(displayLabel.getText() + "3");
                }
                // displayLabel.setText(displayLabel.getText() + "3");
            }

        }
        // else if (minusOperatorClicked) {
        // displayLabel.setText("2");
        // minusOperatorClicked = false;
        // } else if (multipOperatorClicked) {
        // displayLabel.setText("2");
        // multipOperatorClicked = false;
        // } else if (divideOperatorClicked) {
        // displayLabel.setText("2");
        // divideOperatorClicked = false;

        // }
        else if (e.getSource() == zerobutton) {

            if (plusOperatorClicked) {
                displayLabel.setText("0");
                plusOperatorClicked = false;

            } else if (minusOperatorClicked) {
                displayLabel.setText("0");
                minusOperatorClicked = false;
            } else if (multipOperatorClicked) {
                displayLabel.setText("0");
                multipOperatorClicked = false;
            } else if (divideOperatorClicked) {
                displayLabel.setText("0");
                divideOperatorClicked = false;
            } else {

                displayLabel.setText(displayLabel.getText() + "0");
            }
        } else if (minusOperatorClicked) {
            displayLabel.setText("2");
            minusOperatorClicked = false;
        } else if (multipOperatorClicked) {
            displayLabel.setText("2");
            multipOperatorClicked = false;
        } else if (divideOperatorClicked) {
            displayLabel.setText("0");
            divideOperatorClicked = false;

        } else if (e.getSource() == clearbutton) {
            displayLabel.setText("");

        } else if (e.getSource() == dotbutton) {
            displayLabel.setText(displayLabel.getText() + ".");

        } else if (e.getSource() == minusbutton) {
            minusOperatorClicked = true;
            oldvalue = displayLabel.getText();

            calculation = 2;
        } else if (e.getSource() == dividebutton) {

            divideOperatorClicked = true;
            oldvalue = displayLabel.getText();
            calculation = 4;

        } else if (e.getSource() == multipbutton) {
            multipOperatorClicked = true;
            oldvalue = displayLabel.getText();

            calculation = 3;
        } else if (e.getSource() == plusbutton) {
            plusOperatorClicked = true;
            oldvalue = displayLabel.getText();

            calculation = 1;

        } else if (e.getSource() == equalbutton) {
            String newValue = displayLabel.getText();
            float oldValueF = Float.parseFloat(oldvalue);
            float newValueF = Float.parseFloat(newValue);
            switch (calculation) {

                case 1:

                    float addresult = oldValueF + newValueF;
                    displayLabel.setText(addresult + "");
                    break;
                case 2:
                    float subresult = oldValueF - newValueF;
                    displayLabel.setText(subresult + "");
                    break;
                case 3:
                    float multipresult = oldValueF * newValueF;
                    displayLabel.setText(multipresult + "");
                    break;

                case 4:
                    float divideresult = oldValueF / newValueF;
                    displayLabel.setText(divideresult + "");
                    break;
            }
        }

    }

}
