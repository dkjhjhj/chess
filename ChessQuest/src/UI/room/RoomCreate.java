package UI.room;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import ServerClient.ChessInf;
import ServerClient.Client;
import UI.gameUI;
import UI.start.StartUI;
import game.model.Color;

public class RoomCreate extends JPanel{
	private JButton b_roomcraete;
	private JTextField t_user, t_roomname, t_code;
	private JLabel l_user, l_roomname, l_code;
	private Client client;
	private GhestRoom ghestroom;
	private ChessInf data;
	private JButton b_exit;
	
	public RoomCreate(Client client) {
		this.client = client;
		buildGUI();
	}
	public void buildGUI() {
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		add(Box.createVerticalStrut(70));
		add(textPanel());
		add(Box.createVerticalStrut(10));
		add(roomCraetePanel());
		add(Box.createVerticalStrut(10));
		add(exitPanel());
	}
	public JPanel textPanel() {
		JPanel textPanel = new JPanel();
		textPanel.setLayout(new GridLayout(3,2));
		t_user = new JTextField("");
		t_user.setFont(new Font(null, Font.PLAIN, 30));
		t_roomname = new JTextField("");
		t_roomname.setFont(new Font(null, Font.PLAIN, 30));
		t_code = new JTextField("");
		t_code.setFont(new Font(null, Font.PLAIN, 30));
		
		l_user = new JLabel("닉네임:");
		l_user.setFont(new Font(null, Font.PLAIN, 30));
		l_user.setHorizontalAlignment(0);
		l_roomname = new JLabel("방 이름:");
		l_roomname.setFont(new Font(null, Font.PLAIN, 30));
		l_roomname.setHorizontalAlignment(0);
		l_code = new JLabel("방 코드:");
		l_code.setFont(new Font(null, Font.PLAIN, 30));
		l_code.setHorizontalAlignment(0);
		
		textPanel.add(l_user);
		textPanel.add(t_user);
		textPanel.add(l_roomname);
		textPanel.add(t_roomname);
		textPanel.add(l_code);
		textPanel.add(t_code);
		return textPanel;
	}
	public JPanel roomCraetePanel() {
		
		JFrame frame = client.getFrame();
		JPanel roomCraetePanel = new JPanel();
		b_roomcraete = new JButton("생성하기");
		b_roomcraete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//ghestroom = new GhestRoom(client);
				data = new ChessInf(Color.WHITE,null,null,t_user.getText(),t_code.getText(),t_roomname.getText(),null,"방생성");
				client.sendMessage(data);
				//client.setGhestRoom(ghestroom);
				//client.setFrame(ghestroom);
				//System.out.println(t_code.getText());
			}
		});
		b_roomcraete.setPreferredSize(new Dimension(300, 70));
		b_roomcraete.setMaximumSize(new Dimension(300, 70));
		b_roomcraete.setFont(new Font(null, Font.PLAIN, 30));
		roomCraetePanel.add(b_roomcraete);
		return roomCraetePanel;
	}
	public JPanel exitPanel() {
		JPanel exitPanel = new JPanel();
		b_exit = new JButton("이전으로");
		b_exit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				client.setFrame(new RoomUI(client));
			}
		});
		b_exit.setPreferredSize(new Dimension(300, 70));
		b_exit.setMaximumSize(new Dimension(300, 70));
		b_exit.setFont(new Font(null, Font.PLAIN, 30));
		exitPanel.add(b_exit);
		return exitPanel;
	}
	public static void main(String[] args) {
		/*RoomCreate a = new RoomCreate();
		JFrame frame = new JFrame("ChessGUI");
		frame.add(a);
		frame.setSize(700, 600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);*/
	}
}
