package UI;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import game.manager.GameManager;
import game.model.Color;
import game.quest.Quest;

public class StatusPanel extends JPanel {
	private gameUI ui;
	private JLabel statusLabel = new JLabel();
	private JButton b_undo, b_reset;
	private JTextArea w_quest;
	private JTextArea b_quest;

	public StatusPanel(gameUI ui) {
		this.ui = ui;
		buildGUI();
	}
	public void buildGUI() {
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		//setLayout(new GridLayout(3,1));
		add(whiteQuest());
		add(middlePanel());
		add(blackQuest());
	}
	public JPanel middlePanel() {
		JPanel middlePanel = new JPanel();
		//middlePanel.setLayout(new BoxLayout(middlePanel, BoxLayout.Y_AXIS));
		b_undo = new JButton("무르기");
		b_undo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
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
		w_quest = new JTextArea(""+ui.getGame().getQuests(Color.WHITE));
		/*List<Quest> quests = ui.getGame().getQuests(ui.getClient().getMyColor());
		for(Quest quest:quests) {
			System.out.println(quest.getPieceType());
		}*/
		whiteQuest.add(w_quest);
		//ui.getGame().getQuests(ui.getClient().getMyColor())
		return whiteQuest;
	}
	public JPanel blackQuest() {
		JPanel blackQuest = new JPanel();
		b_quest = new JTextArea(""+ui.getGame().getQuests(Color.BLACK));
		blackQuest.add(b_quest);
		return blackQuest;
	}
	public void updateStatus() {
		Color turn = ui.getGame().getCurrentTurn();
		statusLabel.setText((turn == game.model.Color.WHITE ? "백" : "흑") + "의 차례");
	}
}
