package quest.type.Move;

import model.Color;
import model.piece.Piece;
import quest.Quest;
import quest.QuestEvent;

public class CapturedQuest extends Quest{
	public CapturedQuest(String title, String description, int target, Color color,
			Class<? extends Piece> pieceType) {
		super(title, description, target, color, pieceType);
		this.score = 2;
	}
	
	@Override
	protected boolean isTarget(QuestEvent event) {
		Piece piece = event.getPiece();
		
		return piece.getClass() == pieceType
				&& event.getCapturedPiece() != null;
	}
}