package game.model.special;

import game.model.Board;
import game.model.Color;
import game.model.Move;
import game.model.Position;
import game.model.piece.Bishop;
import game.model.piece.Knight;
import game.model.piece.Pawn;
import game.model.piece.Piece;
import game.model.piece.PieceType;
import game.model.piece.Queen;
import game.model.piece.Rook;

public class Promotion {
	public void promote(Board board, Position position, PieceType pieceType, Move move) {
		Piece pawn = board.getPiece(position);
		
		if(!(pawn instanceof Pawn)) {
			throw new IllegalArgumentException("폰이 아닙니다.");
		}
		
		move.setOriginalPiece(pawn);
		move.setPromotionType(pieceType);
		
		Piece promotionPiece = createPiece(pieceType, pawn.getColor(), position);
		board.setPiece(position, promotionPiece);
	}
	
	private Piece createPiece(PieceType type, Color color, Position position) {
		switch(type) {
		case PieceType.ROOK:
			return new Rook(color, position);
		case PieceType.KNIGHT:
			return new Knight(color, position);
		case PieceType.BISHOP:
			return new Bishop(color, position);
		case PieceType.QUEEN:
			return new Queen(color, position);
		default:
			return null;
		}
	}
}