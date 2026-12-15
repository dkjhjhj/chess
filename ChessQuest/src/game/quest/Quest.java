package game.quest;

import java.io.Serializable;

import game.model.Color;
import game.model.piece.Piece;

public abstract class Quest  implements Serializable {
	private static final long serialVersionUID = 1L;
	protected String title;
	protected String description;
	protected Color color;
	protected Class<? extends Piece> pieceType;
	
	protected int target;
	protected int progress;
	
	protected int score;
	
	public Quest(String title, String description, int target, Color color,
			Class<? extends Piece> pieceType) {
		this.title = title;
		this.description = description;
		this.target = target;
		this.progress = 0;
		this.color = color;
		this.pieceType = pieceType;
	}
	
	protected abstract boolean isTarget(QuestEvent event);
	
	public boolean update(QuestEvent event) {
		if(!isCompleted() && isTarget(event)) {
			progress++;
			
			if(isCompleted()) {
				return true;
			}
		}
		
		return false;
	}
	
	public void undoUpdate(QuestEvent event) {
		if(progress > 0 && isTarget(event)) {
			progress--;
		}
	}
	
	public boolean isCompleted() {
		return target <= progress;
	}
	
	public String getTitle() {
		return title;
	}
	
	public String getDescription() {
		return description;
	}
	
	public int getTarget() {
		return target;
	}
	
	public int getProgress() {
		return progress;
	}
	
	public int getScore() {
		return score;
	}
	
	public void setScore(int score) {
		this.score = score;
	}
	
	public Color getColor() {
		return color;
	}
	
	public Class<? extends Piece> getPieceType() {
		return pieceType;
	}
	
	// 테스트용 함수 지울 예정
	@Override
	public String toString() {
	    return String.format(
	        "[%s] %s\n설명: %s\n진행도: %d / %d\n상태: %s",
	        color,
	        title,
	        description,
	        progress,
	        target,
	        isCompleted() ? "완료" : "진행 중"
	    );
	}
}