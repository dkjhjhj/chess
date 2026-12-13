package game.manager;

import game.model.Board;
import game.model.Color;
import game.model.Position;
import game.model.piece.King;
import game.model.piece.Piece;

public class RuleManager {
	public static boolean isKingInCheck(Board board, Piece king) {
		return isPositionAttacked(board, king.getPosition(), king.getColor());
	}
	 
	public static boolean isPositionAttacked(Board board, Position target, Color color) {		
		Color attackerColor = (color == Color.WHITE) ? Color.BLACK : Color.WHITE;
		
		for (int row = 0; row < 8; row++) {
			for (int col = 0; col < 8; col++) {
				Position current = new Position(row, col);
				Piece piece = board.getPiece(current);
				
				if(piece != null
						&& piece.getColor() == attackerColor
						&& piece.getAttackPositions(board).contains(target)) {
					return true;
				}
			}
		}
		 
		return false;
	}
	
	public static boolean isLegalMove(Board board, Position from, Position to) {
		Piece piece = board.getPiece(from);
		
		board.movePiece(from, to);
		
		King king = board.getKing(piece.getColor());
		boolean isSafe = !isKingInCheck(board, king);
		
		board.undoMove();
		
		return isSafe;
	}
	
	public static boolean hasAnyLegalMove(Board board, Color color) {
		for (int row = 0; row < 8; row++) {
			for (int col = 0; col < 8; col++) {
				Position current = new Position(row, col);
				Piece piece = board.getPiece(current);
				
				if (piece == null || piece.getColor() != color) {
					continue;
				}
				
				if (!piece.getPossibleMoves(board).isEmpty()) {
					return true;
				}
			}
		}
		
		return false;
	}
	
	public static boolean isCheckmate(Board board, Color color) {
		King king = board.getKing(color);
		
		return isKingInCheck(board, king)
				&& !hasAnyLegalMove(board, color);
	}
	
	public static boolean isStalemate(Board board, Color color) {
		King king = board.getKing(color);
		
		return !isKingInCheck(board, king)
				&& !hasAnyLegalMove(board, color);
	}
	
	public static void name() {
		
	}
	
}