package game.draw;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import game.manager.GameManager;
import game.model.piece.Pawn;
import game.model.piece.Piece;

public class ThreefoldRepetition {
	private List<Piece[][]> boardHistory = new ArrayList<>();
	
	public boolean updateBoardHistory(Piece[][] board, DrawEvent event) {
		Piece piece = event.getPiece();
		
		if(piece instanceof Pawn
				|| event.isCapture()) {
			boardHistory.clear();
			return false;
		}
		
		if(isDraw(board)) {
			return true;
		}
		
		recordBoard(board);
		
		return false;
	}
	
	private void recordBoard(Piece[][] board) {
		Piece[][] copy = new Piece[GameManager.BOARD_HEIGHT][];
		
		for(int i = 0; i < GameManager.BOARD_HEIGHT; i++) {
			copy[i] = board[i].clone();
		}
		
		boardHistory.add(copy);
	}
	
	private boolean isDraw(Piece[][] target) {
		int count = 0;
		
		
		for(Piece[][] board : boardHistory) {
			if(Arrays.deepEquals(board, target)) {
				count++;
				
				if(count >= 2) {
					return true;
				}
			}
		}
		
		return false;
	}
}