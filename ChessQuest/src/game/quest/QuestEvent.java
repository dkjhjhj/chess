package game.quest;

import game.model.piece.Piece;
import game.model.piece.PieceType;

public class QuestEvent {
	private Piece piece;
	private Piece capturedPiece;		// CapturedQuest에 사용
	private PieceType promotionType;	// PromotionQuest에 사용
	private int castlingDirection;		// CastlingQuest에 사용
	
	
	public QuestEvent(Piece piece) {
		this.piece = piece;
	}
	
	public Piece getPiece() {
		return piece;
	}
	
	public void setPiece(Piece piece) {
		this.piece = piece;
	}
	
	public Piece getCapturedPiece () {
		return capturedPiece;
	}
	
	public void setCapturedPiece(Piece capturedPiece) {
		this.capturedPiece = capturedPiece;
	}
	
	public PieceType getPromotionType() {
		return promotionType;
	}
	
	public void setPromotionType(PieceType type) {
		this.promotionType = type;
	}

	public int getCastlingDirection() {
		return castlingDirection;
	}

	public void setCastlingDirection(int castlingDirection) {
		this.castlingDirection = castlingDirection;
	}
}