package game.quest;

import game.manager.QuestManager;
import game.model.Color;
import game.model.Position;
import game.model.piece.Pawn;

public class QuestManagerTest {

    public static void main(String[] args) {

        QuestManager manager = new QuestManager();

        // 1. 퀘스트 생성
        manager.generateQuest(Color.WHITE);
        manager.generateQuest(Color.BLACK);
//        manager.generateQuest(Color.BLACK);

        // 2. 생성 결과 확인
        System.out.println("===== 퀘스트 생성 테스트 =====");

        System.out.println("백색 퀘스트 개수: "
                + manager.getQuests(Color.WHITE).size());

        System.out.println("흑색 퀘스트 개수: "
                + manager.getQuests(Color.BLACK).size());

        // 3. 추가 생성 테스트
        manager.generateQuest(Color.WHITE);

        System.out.println("\n===== 추가 생성 테스트 =====");

        System.out.println("백색 퀘스트 개수: "
                + manager.getQuests(Color.WHITE).size());

        System.out.println("흑색 퀘스트 개수: "
                + manager.getQuests(Color.BLACK).size());
        
        System.out.println("===== 백색 퀘스트 =====");

        for (Quest quest : manager.getQuests(Color.WHITE)) {
            System.out.println(quest);
            System.out.println("--------------------");
        }

        System.out.println("===== 흑색 퀘스트 =====");

        for (Quest quest : manager.getQuests(Color.BLACK)) {
            System.out.println(quest);
            System.out.println("--------------------");
        }
        
//        QuestEvent event = new QuestEvent(new Pawn(Color.BLACK, new Position(1,1)));
//        manager.updateQuests(event, Color.BLACK);
//        
//        System.out.println("===== 흑색 퀘스트 =====");
//
//        for (Quest quest : manager.getQuests(Color.BLACK)) {
//            System.out.println(quest);
//            System.out.println("--------------------");
//        }
    }
}