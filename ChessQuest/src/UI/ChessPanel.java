package UI;

import java.util.List;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import ServerClient.ChessInf;
import ServerClient.Client;
import game.*;
import game.manager.GameManager;
import game.model.*;
import game.model.Color;
import game.model.piece.*;
//외부도움 - AI의 도움 받음 - 체스판 생성구조와 체스판 색정보, 체스기물의 문자
public class ChessPanel extends JPanel {
	private gameUI ui;
	private ChessSquare[][] squares = new ChessSquare[GameManager.BOARD_HEIGHT][GameManager.BOARD_WIDTH];
	private Position selected = null;
	private List<Position> positions = null;
	private ChessInf data;
	private Client client;
	private static final java.awt.Color LIGHT    = new java.awt.Color(240, 217, 181);
	private static final java.awt.Color DARK     = new java.awt.Color(181, 136, 99);
	private static final java.awt.Color SELECTED = new java.awt.Color(246, 246, 105);
	private static final java.awt.Color MOVE     = new java.awt.Color(135, 206, 235);
	private static final java.awt.Color Check     = new java.awt.Color(255, 165, 0);

	public ChessPanel(gameUI ui) {
		this.ui = ui;
		buildGUI();
	}
	public void buildGUI() { //외부도운-체스판 생성
		setLayout(new GridLayout(GameManager.BOARD_HEIGHT, GameManager.BOARD_WIDTH));
		for(int row=0;row<GameManager.BOARD_HEIGHT;row++) {
			for(int col=0;col<GameManager.BOARD_WIDTH;col++) {
				final ChessSquare square = new ChessSquare(row, col);
				square.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						if(ui.getMyColor() == ui.getGame().getCurrentTurn())
						handleClick(square.getRow(), square.getCol());//버튼클릭이벤트를 함수로 표현 - AI도움을 받음
					}
				});
				squares[row][col] = square;
				add(squares[row][col]);
			}
		}
	}
	private void handleClick(int r, int c) {
		GameManager game = ui.getGame();
		game.handleBoardClick(new Position(r, c));
		data = new ChessInf(null,selected, new Position(r, c), null, ui.getCode(), null, null,"기물이동");
		client = ui.getClient();
		if(selected != null && game.getPossibleMoves(selected).contains(new Position(r, c))) {
			client.sendMessage(data);
		}
		selected = game.getSelectPosition();
		ui.refresh();
	}
	public void clearSelection() {
		selected = null;
	}
	public void refresh() {
		GameManager game = ui.getGame();
		if(selected != null) {
			positions = game.getPossibleMoves(selected);
		}
		else {
			positions = null;
		}//외부도움-체스판 색 결정 - 기본, 기물선택, 이동반경 등
		for (int row = 0; row < GameManager.BOARD_HEIGHT; row++) {
			for (int col = 0; col < GameManager.BOARD_WIDTH; col++) {
				ChessSquare button = squares[row][col];

				button.setOpaque(true);
				button.setBackground((row + col) % 2 == 0 ? LIGHT : DARK);
				if (selected != null
						&& selected.getRow() == row
						&& selected.getCol() == col) {
					button.setBackground(SELECTED);
				}

				button.setText(toSymbol(game.getPiece(new Position(row, col))));
				if(positions != null) {
					for(Position p : positions) {
						if(p.getRow() == row && p.getCol() == col){
							button.setBackground(MOVE);
						}
					}
				}
			}
		}
	}
	private String toSymbol(Piece piece) {//외부도움-체스기물문자
		if (piece == null) {
			return "";
		}
		boolean white = (piece.getColor() == Color.WHITE);

		if (piece instanceof King)   return white ? "♔" : "♚";
		if (piece instanceof Queen)  return white ? "♕" : "♛";
		if (piece instanceof Rook)   return white ? "♖" : "♜";
		if (piece instanceof Bishop) return white ? "♗" : "♝";
		if (piece instanceof Knight) return white ? "♘" : "♞";
		if (piece instanceof Pawn)   return white ? "♙" : "♟";
		return "?";
	}
}
