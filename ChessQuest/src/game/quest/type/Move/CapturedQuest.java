package game.quest.type.Move;

import game.model.Color;
import game.model.piece.Piece;
import game.quest.Quest;
import game.quest.QuestEvent;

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