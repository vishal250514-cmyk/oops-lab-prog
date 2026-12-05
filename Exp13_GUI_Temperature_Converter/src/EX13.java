/*
 * Name: VISHAL K
 * Register Number: 2117250020514
 */
import javax.swing.*;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.FlowLayout;

public class EX13 {
	public static void main(String[] args) {
		JFrame frame = new JFrame("Name Reg No: VISHAL K , 2117250020514");
		frame.setSize(420, 200);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLayout(new FlowLayout());

		JLabel inputLabel = new JLabel("Temperature:");
		JTextField tempField = new JTextField(12);
		JButton cToFButton = new JButton("C to F");
		JButton fToCButton = new JButton("F to C");
		JButton clearButton = new JButton("Clear");
		JLabel resultLabel = new JLabel("");

		cToFButton.addActionListener(e -> {
			String input = tempField.getText().trim();

			if (input.isEmpty()) {
				resultLabel.setText("Please enter a temperature value.");
				return;
			}

			try {
				double celsius = Double.parseDouble(input);
				double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
				double rounded = Math.round(fahrenheit * 100.0) / 100.0;

				String output = "Result: " + rounded + " °F";
				resultLabel.setText(output);
				System.out.println(output);

			} catch (NumberFormatException ex) {
				resultLabel.setText("Invalid input! Please enter a numeric value.");
			}
		});

		fToCButton.addActionListener(e -> {
			String input = tempField.getText().trim();

			if (input.isEmpty()) {
				resultLabel.setText("Please enter a temperature value.");
				return;
			}

			try {
				double fahrenheit = Double.parseDouble(input);
				double celsius = (fahrenheit - 32.0) * 5.0 / 9.0;
				double rounded = Math.round(celsius * 100.0) / 100.0;

				String output = "Result: " + rounded + " °C";
				resultLabel.setText(output);
				System.out.println(output);

			} catch (NumberFormatException ex) {
				resultLabel.setText("Invalid input! Please enter a numeric value.");
			}
		});

		clearButton.addActionListener(e -> {
			tempField.setText("");
			resultLabel.setText("");
		});

		frame.add(inputLabel);
		frame.add(tempField);
		frame.add(cToFButton);
		frame.add(fToCButton);
		frame.add(clearButton);
		frame.add(resultLabel);

		frame.setVisible(true);
	}
}
