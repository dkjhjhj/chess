package game.draw;

import game.model.piece.Pawn;

public class FiftyMoveRule {
	private int halfMoveCount;
	
	public FiftyMoveRule() {
		halfMoveCount = 0;
	}
	
	public boolean updateCondition(DrawEvent event) {
		if(event.getPiece() instanceof Pawn
				|| event.isCapture()) {
			halfMoveCount = 0;
			return false;
		}
		
		halfMoveCount += 1;
		
		return halfMoveCount >= 100;
	}
}