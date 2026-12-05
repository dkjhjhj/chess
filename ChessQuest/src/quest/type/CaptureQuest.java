package quest.type;

import model.Color;
import model.piece.Piece;
import quest.Quest;
import quest.QuestEvent;

public class CaptureQuest extends Quest {
	private Class<? extends Piece> pieceType;
	
	public CaptureQuest(String title, String description, int target, 
			Class<? extends Piece> pieceType) {
		super(title, description, target);
		this.pieceType = pieceType;
		this.color = color;
	}
	
	@Override
	public void update(QuestEvent event) {
		Piece attacker = event.getPiece();
		Piece capturedPiece = event.getCapturedPiece();
		
		if(capturedPiece == null) {								// 잡은 기물이 없다면
			return;
		}
		
		if(pieceType != attacker.getClass()) {					// 기물의 타입이 다르다면
			return;
		}
		
		progress++;
	}
}
