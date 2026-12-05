package quest;

import java.util.ArrayList;
import java.util.List;

import model.Color;
import model.Move;

public class QuestManager {
	
	/**
	 * ChessGame과 소통해야함!
	 * 
	 * 이동, 포획, 체크 등의 퀘스트가 존재할텐데
	 * 무엇을 받아야하는가.
	 * 움직인 기물?
	 * 포획의 경우 Move를 받아도 알 수 있네
	 * 아니면 기물을 잡았냐 안잡았냐만 알 수 있으면 좋을듯
	 * 
	 * 프로모션 퀘스트
	 */
	
	private List<Quest> blackQuests = new ArrayList<>();
	private List<Quest> whiteQuests = new ArrayList<>();
	
//	private QuestEvent move2Event(Move move) {
//		QuestEvent event;
//		
//		//ChessGame으로부터 move를 받아옴!
//		
//		
//		return event;
//	}
	
	public void generateQuest(Color color) {
		QuestGenerator generator = new QuestGenerator();
		
		Quest quest = generator.generatorQuest(color);
		addQuest(quest, color);
	}
	
	private void addQuest(Quest quest, Color color) {
		switch(color) {
		case Color.WHITE:
			whiteQuests.add(quest);
			break;
		case Color.BLACK:
			blackQuests.add(quest);
			break;
		default:		// 예외처리 필요
			return;
		}
	}
	
	public List<Quest> getWhiteQuests() {
		return whiteQuests;
	}
	
	public List<Quest> getBlackQuests() {
		return blackQuests;
	}
}