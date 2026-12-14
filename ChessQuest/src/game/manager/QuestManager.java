package game.manager;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import game.model.Color;
import game.model.Move;
import game.model.piece.Piece;
import game.quest.Quest;
import game.quest.QuestEvent;
import game.quest.QuestGenerator;

public class QuestManager {
	private GameManager manager;
	private QuestGenerator generator;
	
	private List<Quest> blackQuests = new ArrayList<>();
	private List<Quest> whiteQuests = new ArrayList<>();
	private Stack<QuestEvent> events = new Stack<>();
	
	private Color[] colors = {
			Color.WHITE,
			Color.BLACK
	};
	
	public QuestManager(GameManager manager) {
		this.manager = manager;
		generator = new QuestGenerator();
	}
	
	private QuestEvent toQuestEvent(Move move) {
		Piece piece = manager.getPiece(move.getTo());
		
		QuestEvent event = new QuestEvent(piece);
		event.setCapturedPiece(move.getCapturedPiece());
		event.setPromotionType(move.getPromotionType());
		event.setCastlingDirection(move.getCastlingDirection());
		
		return event;
	}
	
	public void generateQuest(Color color) {
		Quest quest;
		
		do {
			quest = generator.generatorQuest(color);
		} while(isDuplicate(quest, color));
		
		addQuest(quest, color);
	}
	
	public int updateQuests(Move move, Color color) {
		QuestEvent event = toQuestEvent(move);
		List<Quest> quests = getQuests(color);
		
		int score = 0;
		
		for(Quest quest : quests) {
			quest.update(event);
			
			if(quest.isCompleted()) {
				score += quest.getScore();
			}
		}
		
		events.add(event);
		
		return score;
	}
	
	public void undoUpdateQuests() {
		if(events.empty()) { // TODO: 예외처리
			return;
		}
		
		QuestEvent event = events.pop();
		
		for(Color color : colors) {
			List<Quest> quests = getQuests(color);
			
			for(Quest quest : quests) {
				quest.undoUpdate(event);
			}
		}
	}
	
	private boolean isDuplicate(Quest newQuest, Color color) {
		for(Quest quest : getQuests(color)) {
			if(quest.getClass() != newQuest.getClass()) {
				continue;
			}
			
			if(newQuest.getPieceType() != quest.getPieceType()) {
				continue;
			}
			
			return true;
		}
		
		return false;
	}
	
	private void addQuest(Quest quest, Color color) {
		getQuests(color).add(quest);
	}
	
	// TODO: 퀘스트 UNDO 기능도 필요
	
	public List<Quest> getQuests(Color color) {
		switch(color) {
		case Color.WHITE:
			return whiteQuests;
		case Color.BLACK:
			return blackQuests;
		default:		// TODO: 예외처리 필요
			return null;
		}
	}
	//
	public void setQuests(List<Quest> quests, Color color) {
		switch(color) {
		case Color.WHITE:
			this.whiteQuests = quests;
		case Color.BLACK:
			this.blackQuests = quests;
		}
	}
	//
	// TODO: 얕은 복사 구현
}