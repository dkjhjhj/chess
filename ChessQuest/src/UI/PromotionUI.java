package UI;

import javax.swing.*;

import ServerClient.Client;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PromotionUI{
	private JFrame frame;
	private Client client;
	private JRadioButton b_Queen, b_Rook, b_Bishop, b_Knight;
	private JButton b_result;
	private ButtonGroup group;
	public PromotionUI() {
		//this.client = client;
		buildGUI();
	}

	public void buildGUI() {
		b_result = new JButton("확인");
		b_result.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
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
		group = new ButtonGroup();
		b_Queen = new JRadioButton("퀸");
		b_Rook = new JRadioButton("룩");
		b_Bishop = new JRadioButton("비숍");
		b_Knight = new JRadioButton("나이트");
		group.add(b_Queen);
		group.add(b_Rook);
		group.add(b_Bishop);
		group.add(b_Knight);
		selectPiece.add(b_Queen);
		selectPiece.add(b_Rook);
		selectPiece.add(b_Bishop);
		selectPiece.add(b_Knight);
		return selectPiece;
	}
	public static void main(String[] args) {
		PromotionUI a = new PromotionUI();
	}
}
