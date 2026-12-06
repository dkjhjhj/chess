package quest.type;

import model.Color;
import model.piece.Piece;
import quest.Quest;
import quest.QuestEvent;

public class MoveQuest extends Quest{
	public MoveQuest(String title, String description, int target, Color color,
			Class<? extends Piece> pieceType) {
		super(title, description, target, color, pieceType);
	}
	
	@Override
	protected boolean isTarget(QuestEvent event) {
		Piece piece = event.getPiece();
		
		return piece.getClass() == pieceType
				&& this.color == piece.getColor();
	}
}