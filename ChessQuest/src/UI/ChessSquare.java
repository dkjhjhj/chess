package UI;

import java.awt.*;
import javax.swing.*;

//외부도움-AI의 도움 받음 - 체스판 생성구조 - 체스판의 버튼을 클래스로 분리
public class ChessSquare extends JButton {
	private int row;
	private int col;
	public ChessSquare(int row, int col) {
		super("");
		this.row = row;
		this.col = col;
		setFocusPainted(false);
		setMargin(new Insets(0,0,0,0));
		setBorderPainted(true);
		setOpaque(true);
		setFont(new Font(null, Font.PLAIN, 30));
	}
	public int getRow() {
		return row;
	}
	public int getCol() {
		return col;
	}
}
