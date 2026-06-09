import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class DrivingGame extends JFrame {
  private Car car = new Car();
  private JTextField feedbackField;
  private JLabel stateLabel;

  public DrivingGame() {
    setTitle("Driving Simulation - State Pattern");
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLayout(new BorderLayout(50, 50));
    setResizable(false);

    JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
    topPanel.setBorder(BorderFactory.createTitledBorder("Road Condition"));

    ButtonGroup conditionGroup = new ButtonGroup();
    String[] conditions = { "Regular", "Gravel", "Wet", "Ice" };

    for (String cond : conditions) {
      JRadioButton rb = new JRadioButton(cond);
      rb.setSelected(cond.equals("Regular")); // default

      rb.addActionListener(e -> {
        // Map selection to a state object and update the car
        switch (cond) {
          case "Regular" -> car.setState(new RegularState());
          case "Gravel" -> car.setState(new GravelState());
          case "Wet" -> car.setState(new WetState());
          case "Ice" -> car.setState(new IceState());
        }
        stateLabel.setText("Current Road: " + car.getCurrentState().getName());
        feedbackField.setText("Road changed to: " + cond);
      });

      conditionGroup.add(rb);
      topPanel.add(rb);
    }

    JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 10, 10));
    buttonPanel.setBorder(BorderFactory.createTitledBorder("Controls"));

    addControlButton(buttonPanel, "⬅ Left", () -> car.pressLeft(), "Left steer");
    addControlButton(buttonPanel, "⚡ Accel", () -> car.pressAccel(), "Acceleration");
    addControlButton(buttonPanel, "➡ Right", () -> car.pressRight(), "Right steer");
    addControlButton(buttonPanel, "🛑 Brake", () -> car.pressBrake(), "Braking");

    JPanel bottomPanel = new JPanel(new BorderLayout(5, 5));
    bottomPanel.setBorder(BorderFactory.createTitledBorder("Feedback"));

    stateLabel = new JLabel("Current Road: Regular", SwingConstants.CENTER);
    stateLabel.setFont(new Font("SansSerif", Font.BOLD, 13));

    feedbackField = new JTextField("Press a control to see the effect...");
    feedbackField.setEditable(false);
    feedbackField.setHorizontalAlignment(JTextField.CENTER);
    feedbackField.setFont(new Font("SansSerif", Font.PLAIN, 14));

    bottomPanel.add(stateLabel, BorderLayout.NORTH);
    bottomPanel.add(feedbackField, BorderLayout.CENTER);

    add(topPanel, BorderLayout.NORTH);
    add(buttonPanel, BorderLayout.CENTER);
    add(bottomPanel, BorderLayout.SOUTH);

    pack();
    setMinimumSize(new Dimension(520, 300));
    setLocationRelativeTo(null); // center on screen
    setVisible(true);
  }

  private void addControlButton(JPanel panel, String label, java.util.function.IntSupplier action, String actionName) {
    JButton btn = new JButton(label);
    btn.setFont(new Font("SansSerif", Font.BOLD, 13));
    btn.addActionListener(e -> {
      int effect = action.getAsInt(); // delegate to car/state
      String road = car.getCurrentState().getName();
      feedbackField.setText(actionName + " on " + road + " road → Effect: " + effect);
    });
    panel.add(btn);
  }

  public static void main(String[] args) {
    SwingUtilities.invokeLater(DrivingGame::new);
  }
}
