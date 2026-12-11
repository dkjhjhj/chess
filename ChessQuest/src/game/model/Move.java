package game.model;

import game.model.piece.Piece;
import game.model.piece.PieceType;

public class Move {
	private Position from;
	private Position to;
	private Piece capturedPiece;
	
	// 프로모션 관련
	private Piece originalPiece;
	private PieceType promotionType;
	
	// 앙파상용
	private Piece previousEnPassant;
	
	// 캐슬링 관련
	private int castlingDirection;
	private Piece castlingRook;
	private boolean isFirstMove;
	
	public Move(Position from, Position to, Piece capturedPiece) {
		this.from = from;
		this.to = to;
		this.capturedPiece = capturedPiece;
	}
	
	public Position getFrom() {
		return from;
	}
	
	public Position getTo() {
		return to;
	}
	
	public Piece getCapturedPiece() {
		return capturedPiece;
	}
	
	public Piece getOriginalPiece() {
		return originalPiece;
	}
	
	public void setOriginalPiece(Piece original) {
		originalPiece = original;
	}
	
	public PieceType getPromotionType() {
		return promotionType;
	}
	
	public void setPromotionType(PieceType type) {
		promotionType = type;
	}
	
	public Piece getPreviousEnPassant() {
		return previousEnPassant;
	}
	
	public void setPreviousEnPassant(Piece pawn) {
		previousEnPassant = pawn;
	}
	
	public int getCastlingDirection() {
		return castlingDirection;
	}
	
	public void setCastlingDirection(int direction) {
		castlingDirection = direction;
	}
	
	public boolean isCastling() {
		return castlingDirection != 0;
	}
	
	public Piece getCastlingRook() {
		return castlingRook;
	}
	
	public void setCastlingRook(Piece rook) {
		castlingRook = rook;
	}
	
	public boolean getFirstMove() {
		return isFirstMove;
	}
	
	public void setFirstMove(boolean state) {
		isFirstMove = state;
	}
}