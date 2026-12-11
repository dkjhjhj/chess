package game.draw;

import java.util.ArrayList;
import java.util.List;

import game.model.piece.King;
import game.model.piece.Piece;

public class InsufficientMaterial {
	
	public boolean updateCondition(Piece[][] board) {
		List<Piece> pieces = recordPiece(board);
		
		// 킹만 남은 경우
		if(pieces.isEmpty()) {
			return true;
		}
		
		return false;
	}
	
	private List<Piece> recordPiece(Piece[][] board) {
		List<Piece> pieces = new ArrayList<>();
		
		for(Piece[] row : board) {
			for(Piece piece : row) {
				if(piece != null
						&& !(piece instanceof King)) {
					pieces.add(piece);
				}
			}
		}
		
		return pieces;
	}

	
}
