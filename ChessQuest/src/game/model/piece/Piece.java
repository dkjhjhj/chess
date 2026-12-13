package game.model.piece;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import game.manager.RuleManager;
import game.model.Board;
import game.model.Color;
import game.model.Position;

public abstract class Piece implements Serializable {
	private static final long serialVersionUID = 1L;
	
	protected Color color;
	protected Position position;
	protected int score;
	
	public Piece(Color color, Position position) {
		this.color = color;
		this.position = position;
	}
	
	public Color getColor() {
		return color;
	}
	
	public Position getPosition() {
		return position;
	}
	
	public void setPosition(Position position) {
		this.position = position;
	}
	
	public int getScore() {
		return score;
	}
	
	public void setScore(int score) {
		this.score = score;
	}
	
	public List<Position> getPossibleMoves(Board board) {
		List<Position> moves = new ArrayList<>();
		
		for(Position move : getRawPositions(board)) {
			if(RuleManager.isLegalMove(board, position, move)) {
				moves.add(move);
			}
		}
		
		return moves;
	}
	
	@Override
	public boolean equals(Object other) {
		if(this == other) {
			return true;
		}
		
		if(other == null
				|| getClass() != other.getClass()) {
			return false;
		}
		
		Piece piece = (Piece)other;
		
		return this.color == piece.color;
	}
	
	public List<Position> getAttackPositions(Board board) {
		return getRawPositions(board);
	}
	
	protected abstract List<Position> getRawPositions(Board board);
}