package UI;

import javax.swing.*;

import ServerClient.ChessInf;
import ServerClient.Client;
import game.model.Position;
import game.model.piece.PieceType;
import game.model.piece.PieceType;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PromotionUI{
	private JFrame frame;
	private gameUI ui;
	private JRadioButton b_Queen, b_Rook, b_Bishop, b_Knight;
	public JButton b_result;
	private Client client;
	private ButtonGroup group;
	private Position data;
	public PromotionUI(Client client, Position data) {
		this.client = client;
		this.data = data;
		ui = client.getGameUI();
		buildGUI();
	}

	public void buildGUI() {
		b_result = new JButton("확인");
		b_result.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(b_Queen.isSelected()) {
					ui.getGame().promotionPiece(PieceType.QUEEN);
				}
				else if(b_Rook.isSelected()) {
					ui.getGame().promotionPiece(PieceType.ROOK);
				}
				else if(b_Bishop.isSelected()) {
					ui.getGame().promotionPiece(PieceType.BISHOP);
				}
				else {
					ui.getGame().promotionPiece(PieceType.KNIGHT);
				}
				client.sendMessage(new ChessInf(ui.getGame().getPiece(data), data, ui.getCode(),"기물갱신"));
				frame.dispose();
			}
		});
		frame = new JFrame("프로모션");
		frame.setLayout(new BorderLayout());
		frame.setSize(700,300);
		frame.add(selectPiece(),BorderLayout.CENTER);
		frame.add(b_result,BorderLayout.SOUTH);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setVisible(true);
	}
	public JPanel selectPiece() {
		JPanel selectPiece = new JPanel();
		group = new ButtonGroup(); //외부도움-라디오버튼, 체크박스
		//https://velog.io/@jmkim463/swing-JCheckBox-JRadioButton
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
	}
}
