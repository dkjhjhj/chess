package UI;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import ServerClient.ChessInf;
import game.manager.GameManager;
import game.model.Color;
import game.quest.Quest;

public class StatusPanel extends JPanel {
	private gameUI ui;
	private JLabel statusLabel,w_score,b_score;
	private JButton b_undo, b_reset;
	private JTextArea w_quest;
	private JTextArea b_quest;
	//private JLabel statusLabel = new JLabel();

	public StatusPanel(gameUI ui) {
		this.ui = ui;
		buildGUI();
	}
	public void buildGUI() {
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		//setLayout(new GridLayout(3,1));
		add(blackQuest());
		add(middlePanel());
		add(whiteQuest());
	}
	public JPanel middlePanel() {
		JPanel middlePanel = new JPanel();
		statusLabel = new JLabel();
		//middlePanel.setLayout(new BoxLayout(middlePanel, BoxLayout.Y_AXIS));
		b_undo = new JButton("무르기");
		b_undo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//ui.getClient().sendMessage(new ChessInf(ui.getMyColor(),null,null,null,
				//		ui.getCode(),null,null));
				ui.undo();
			}
		});
		b_reset = new JButton("게임 초기화");
		b_reset.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ui.reset();
			}
		});
		middlePanel.add(statusLabel);
		middlePanel.add(Box.createVerticalStrut(10));
		middlePanel.add(b_undo);
		middlePanel.add(Box.createVerticalStrut(10));
		middlePanel.add(b_reset);
		return middlePanel;
	}
	public JPanel whiteQuest() {
		JPanel whiteQuest = new JPanel();
		whiteQuest.setLayout(new BoxLayout(whiteQuest, BoxLayout.Y_AXIS));
		w_score = new JLabel("백의 점수 : "+ui.getGame().getScore(Color.WHITE));
		w_quest = new JTextArea(""+ui.getGame().getQuests(Color.WHITE));
		/*List<Quest> quests = ui.getGame().getQuests(ui.getClient().getMyColor());
		for(Quest quest:quests) {
			System.out.println(quest.getPieceType());
		}*/
		whiteQuest.add(w_score);
		whiteQuest.add(w_quest);
		//ui.getGame().getQuests(ui.getClient().getMyColor())
		return whiteQuest;
	}
	public JPanel blackQuest() {
		JPanel blackQuest = new JPanel();
		blackQuest.setLayout(new BoxLayout(blackQuest, BoxLayout.Y_AXIS));
		b_score = new JLabel("흑의 점수 : "+ui.getGame().getScore(Color.BLACK));
		b_quest = new JTextArea(""+ui.getGame().getQuests(Color.BLACK));
		blackQuest.add(b_score);
		blackQuest.add(b_quest);
		return blackQuest;
	}
	public void updateStatus() {
		Color turn = ui.getGame().getCurrentTurn();
		w_score.setText("백의 점수 : "+ui.getGame().getScore(Color.WHITE));
		b_score.setText("흑의 점수 : "+ui.getGame().getScore(Color.BLACK));
		w_quest.setText(""+ui.getGame().getQuests(Color.WHITE));
		b_quest.setText(""+ui.getGame().getQuests(Color.BLACK));
		statusLabel.setText((turn == Color.WHITE ? "백" : "흑") + "의 차례");
	}
}
