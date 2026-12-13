package UI.room;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import game.model.Color;
import ServerClient.ChessInf;
import ServerClient.Client;
import UI.gameUI;

public class GhestRoom extends JPanel{
	private JButton b_roomcraete;
	private JTextArea t_display;
	private JLabel l_user, l_roomname;
	private Client client;
	private ChessInf data;
	private Color myturn;
	
	public GhestRoom(Client client) {
		this.client = client;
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
				//client.setFrame(client.getGameUI());
				client.sendMessage(new ChessInf(data.getMyColor(),null,null,null,data.getCode(),data.getRoomname(),null));
			}
		});
		b_roomcraete.setPreferredSize(new Dimension(300, 70));
		b_roomcraete.setMaximumSize(new Dimension(300, 70));
		b_roomcraete.setFont(new Font(null, Font.PLAIN, 30));
		gameStartPanel.add(b_roomcraete);
		return gameStartPanel;
	}
	public void printDisplay(String msg) {
		t_display.append(msg + "\n");
		t_display.setCaretPosition(t_display.getDocument().getLength());
	}
	public void setData(ChessInf data) {
		this.data=data;
		l_roomname.setText("방 이름 : "+data.getRoomname());
	}
	public void setMyTurn(Color color) {
		this.myturn = color;
	}
	public static void main(String[] args) {
		GhestRoom a = new GhestRoom(new Client("127.0.0.2", 7777));
		JFrame frame = new JFrame("ChessGUI");
		frame.add(a);
		frame.setSize(700, 600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
}
