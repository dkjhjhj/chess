package game.model.piece;

import game.model.Color;
import game.model.Position;

public class Rook extends SlidingPiece {
	private boolean isMove = false;
	
	public Rook(Color color, Position position) {
		super(color, position);
		score = 5;
	}
	
	@Override
	protected int[][] getDirections() {
		int[][] directions = {
				{-1, 0},	// 위
				{1, 0},		// 아래
				{0, -1},	// 왼쪽
				{0, 1}		// 오른쪽
		};
		
		return directions;
	}
	
	public boolean getMoving() {
		return isMove;
	}
	
	public void setMoving(boolean state) {
		isMove = state;
	}
}