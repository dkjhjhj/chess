package game.manager;

import game.draw.DrawEvent;
import game.draw.ThreefoldRepetition;
import game.model.Move;
import game.model.piece.Piece;

public class DrawManager {
	GameManager manager;
	
	ThreefoldRepetition threefoldRepetition;
	
	public DrawManager(GameManager manager) {
		this.manager = manager;
		
		threefoldRepetition = new ThreefoldRepetition();
	}
	
	public void checkDraw(Move move) {
		Piece[][] board = manager.getBoard();
		DrawEvent event = toDrawEvent(move);
		
		threefoldRepetition.updateBoardHistory(board, event);
	}
	
	private DrawEvent toDrawEvent(Move move) {
		DrawEvent event = new DrawEvent();
		Piece piece = manager.getPiece(move.getTo());
		
		event.setCapture(move.getCapturedPiece());
		event.setPiece(piece);
		
		return event;
	}
	
	
	// 3수 동행
	// 50수 무승부
	// 기물 부족
}