package UI.room;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import game.manager.GameManager;
import game.model.Color;
import ServerClient.ChessInf;
import ServerClient.Client;
import UI.StatusPanel;
import UI.gameUI;

public class GhestRoom extends JPanel{
	private JButton b_roomcraete;
	private JTextArea t_display;
	private JLabel l_user, l_roomname;
	private Client client;
	private ChessInf data;
	private int count;
	private JButton b_exit;
	private String code;
	
	public GhestRoom(Client client, int count) {
		this.client = client;
		this.count=count;
		buildGUI();
	}
	public void buildGUI() {
		l_roomname = new JLabel("방 이름 : ");
		l_roomname.setFont(new Font(null, Font.PLAIN, 30));
		l_user = new JLabel("참여목록");
		l_user.setFont(new Font(null, Font.PLAIN, 30));
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		add(Box.createVerticalStrut(70));
		add(l_roomname);
		add(Box.createVerticalStrut(10));
		add(l_user);
		add(Box.createVerticalStrut(10));
		add(textAreaPanel());
		add(Box.createVerticalStrut(10));
		add(gameStartPanel());
		add(Box.createVerticalStrut(10));
		add(exitPanel());
	}
	public JPanel textAreaPanel() {
		JPanel textAreaPanel = new JPanel(new BorderLayout());
		t_display = new JTextArea("");
		t_display.setEditable(false);
		textAreaPanel.add(t_display);
		return textAreaPanel;
	}
	public JPanel gameStartPanel() {
		JPanel gameStartPanel = new JPanel();
		b_roomcraete = new JButton("게임시작");
		b_roomcraete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//퀘스트 공유
				client.sendMessage(new ChessInf(Color.WHITE,client.getGameUI().getGame().getQuests(Color.WHITE), data.getCode(),true,"퀘스트갱신"));
				client.sendMessage(new ChessInf(Color.BLACK,client.getGameUI().getGame().getQuests(Color.BLACK), data.getCode(),true,"퀘스트갱신"));
				client.sendMessage(new ChessInf(data.getMyColor(),null,null,null,
						data.getCode(),data.getRoomname(),null,"게임시작"));
			}
		});
		if(count == 0) {
			b_roomcraete.setEnabled(false);
		}
		b_roomcraete.setPreferredSize(new Dimension(300, 70));
		b_roomcraete.setMaximumSize(new Dimension(300, 70));
		b_roomcraete.setFont(new Font(null, Font.PLAIN, 30));
		gameStartPanel.add(b_roomcraete);
		return gameStartPanel;
	}
	public JPanel exitPanel() {
		JPanel exitPanel = new JPanel();
		b_exit = new JButton("방 나가기");
		b_exit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				client.sendMessage(new ChessInf(null,null,code,"방나가기"));
				client.setFrame(new RoomUI(client));
			}
		});
		b_exit.setPreferredSize(new Dimension(300, 70));
		b_exit.setMaximumSize(new Dimension(300, 70));
		b_exit.setFont(new Font(null, Font.PLAIN, 30));
		exitPanel.add(b_exit);
		return exitPanel;
	}
	public void printDisplay(String msg) {
		t_display.append(msg + "\n");
		t_display.setCaretPosition(t_display.getDocument().getLength());
	}
	public void setDataInf(ChessInf data) {
		this.data=data;
		l_roomname.setText("방 이름 : "+data.getRoomname());
		this.code = data.getCode();
	}
	/*public void setMyTurn(Color color) {
		this.myturn = color;
	}*/

}
