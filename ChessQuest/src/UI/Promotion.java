package UI;

import javax.swing.*;

import ServerClient.Client;

import java.awt.*;

public class Promotion{
	private JFrame frame;
	private Client client;
	private JCheckBox b_Queen, b_Rook, b_Bishop, b_Knight;
	private JButton b_result;
	public Promotion() {
		//this.client = client;
		buildGUI();
	}

	public void buildGUI() {
		b_result = new JButton("확인");
		frame = new JFrame("프로모션");
		frame.setLayout(new BorderLayout());
		frame.setSize(700,300);
		frame.add(selectPiece(),BorderLayout.CENTER);
		frame.add(b_result,BorderLayout.SOUTH);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
	public JPanel selectPiece() {
		JPanel selectPiece = new JPanel(new GridLayout(1,4));
		b_Queen = new JCheckBox("퀸");
		b_Rook = new JCheckBox("룩");
		b_Bishop = new JCheckBox("비숍");
		b_Knight = new JCheckBox("나이트");
		selectPiece.add(b_Queen);
		selectPiece.add(b_Rook);
		selectPiece.add(b_Bishop);
		selectPiece.add(b_Knight);
		return selectPiece;
	}
	public static void main(String[] args) {
		Promotion a = new Promotion();
	}
}
