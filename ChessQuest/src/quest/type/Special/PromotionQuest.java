package quest.type.Special;

import model.Color;
import model.piece.Piece;
import model.piece.PieceType;
import quest.Quest;
import quest.QuestEvent;

public class PromotionQuest extends Quest{
	public PromotionQuest(String title, String description, Color color,
			Class<? extends Piece> pieceType) {
		super(title, description, 1, color, pieceType);
		this.score = 3;
	}
	
	@Override
	protected boolean isTarget(QuestEvent event) {
		Piece piece = event.getPiece();
		PieceType promotionType = event.getPromotionType();
		
		return promotionType != null
				&& pieceType == piece.getClass()
				&& this.color == piece.getColor();
	}
}