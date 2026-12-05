package quest;

import java.util.ArrayList;
import java.util.List;

import model.Color;

public class QuestManager {
	private List<Quest> blackQuests = new ArrayList<>();
	private List<Quest> whiteQuests = new ArrayList<>();
	
	public void generateQuest(Color color) {
		QuestGenerator generator = new QuestGenerator();
		
		Quest quest = generator.generatorQuest(color);
		addQuest(quest, color);
	}
	
	public void updateQuests(QuestEvent event, Color color) {
		List<Quest> quests = getQuests(color);
		
		for(Quest quest : quests) {
			quest.update(event);
		}
	}
	
	private void addQuest(Quest quest, Color color) {
		getQuests(color).add(quest);
	}
	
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