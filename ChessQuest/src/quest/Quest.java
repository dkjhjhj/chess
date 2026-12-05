package quest;

import model.Color;
import model.piece.Piece;

public abstract class Quest {
	protected String title;
	protected String description;
	protected Color color;
	
	protected int target;
	protected int progress;
	
	public Quest(String title, String description, int target, Color color) {
		this.title = title;
		this.description = description;
		this.target = target;
		this.progress = 0;
		this.color = color;
	}
	
	/**
	 * 퀘스트 종류
	 */
	
	public abstract void update(QuestEvent event);
	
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
	
	public Color getColor() {
		return color;
	}
}