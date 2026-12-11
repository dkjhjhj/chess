package UI;

import javax.swing.*;

import ServerClient.Client;

import java.awt.*;

public class Promotion{
	private JFrame frame;
	private Client client;
	private JButton b_Queen, b_Rook, b_Bishop, b_Knight, b_result;
	public Promotion() {
		//this.client = client;
		buildGUI();
	}

	public void buildGUI() {
		b_result = new JButton("확인");
		frame = new JFrame("기본 화면");
		frame.setLayout(new BorderLayout());
		frame.setSize(700,300);
		frame.add(selectPiece(),BorderLayout.CENTER);
		frame.add(b_result,BorderLayout.SOUTH);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
	public JPanel selectPiece() {
		JPanel selectPiece = new JPanel(new GridLayout(1,4));
		b_Queen = new JButton();
		b_Rook = new JButton();
		b_Bishop = new JButton();
		b_Knight = new JButton();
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
