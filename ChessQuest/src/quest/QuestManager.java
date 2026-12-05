package quest;

import java.util.ArrayList;
import java.util.List;

import model.Color;

public class QuestManager {
	private QuestGenerator generator;
	
	private List<Quest> blackQuests = new ArrayList<>();
	private List<Quest> whiteQuests = new ArrayList<>();
	
	public QuestManager() {
		generator = new QuestGenerator();
	}
	
	public void generateQuest(Color color) {
		Quest quest;
		
		do {
			quest = generator.generatorQuest(color);
		} while(isDuplicate(quest, color));
		
		addQuest(quest, color);
	}
	
	public void updateQuests(QuestEvent event, Color color) {
		List<Quest> quests = getQuests(color);
		
		for(Quest quest : quests) {
			quest.update(event);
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
	
	// TODO: 얕은 복사 구현
}