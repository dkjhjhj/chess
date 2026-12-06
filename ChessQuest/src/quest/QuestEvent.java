package quest;

import model.piece.Piece;
import model.piece.PieceType;

public class QuestEvent {
	private Piece piece;
	private Piece capturedPiece;	// CapturedQuest에 사용
	private PieceType promotionType;
	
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
}