package game.quest.type.Special;

import game.model.Color;
import game.quest.Quest;
import game.quest.QuestEvent;
import model.piece.Piece;

public class CastlingQuest extends Quest{
	private int castlingDirection;
	
	public CastlingQuest(String title, String description, Color color,
			int castlingDirection) {
		super(title, description, 1, color, null);
		this.castlingDirection = castlingDirection;
		this.score = 3;
	}
	
	@Override
	protected boolean isTarget(QuestEvent event) {
		return castlingDirection == event.getCastlingDirection();
	}
}
