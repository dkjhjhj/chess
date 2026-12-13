package UI.room;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import ServerClient.ChessInf;
import ServerClient.Client;
import UI.gameUI;
import game.model.Color;

public class RoomEnter extends JPanel{
	private JButton b_roomcraete;
	private JTextField t_user, t_code;
	private JLabel l_user, l_code;
	private Client client;
	private ChessInf data;
	
	public RoomEnter(Client client) {
		this.client = client;
		buildGUI();
	}
	public void buildGUI() {
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		add(Box.createVerticalStrut(70));
		add(textPanel());
		add(Box.createVerticalStrut(10));
		add(roomEnterPanel());
	}
	public JPanel textPanel() {
		JPanel textPanel = new JPanel();
		textPanel.setLayout(new GridLayout(2,2));
		t_user = new JTextField("");
		t_user.setFont(new Font(null, Font.PLAIN, 30));
		t_code = new JTextField("");
		t_code.setFont(new Font(null, Font.PLAIN, 30));
		
		l_user = new JLabel("닉네임:");
		l_user.setFont(new Font(null, Font.PLAIN, 30));
		l_user.setHorizontalAlignment(0);
		l_code = new JLabel("방 코드:");
		l_code.setFont(new Font(null, Font.PLAIN, 30));
		l_code.setHorizontalAlignment(0);
		
		textPanel.add(l_user);
		textPanel.add(t_user);
		textPanel.add(l_code);
		textPanel.add(t_code);
		return textPanel;
	}
	public JPanel roomEnterPanel() {
		JFrame frame = client.getFrame();
		JPanel roomEnterPanel = new JPanel();
		b_roomcraete = new JButton("입장하기");
		b_roomcraete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				data = new ChessInf(Color.BLACK,null,null,t_user.getText(),t_code.getText(),null,null);
				client.sendMessage(data);
			}
		});
		b_roomcraete.setPreferredSize(new Dimension(300, 70));
		b_roomcraete.setMaximumSize(new Dimension(300, 70));
		b_roomcraete.setFont(new Font(null, Font.PLAIN, 30));
		roomEnterPanel.add(b_roomcraete);
		return roomEnterPanel;
	}
	public static void main(String[] args) {
		/*RoomEnter a = new RoomEnter();
		JFrame frame = new JFrame("ChessGUI");
		frame.add(a);
		frame.setSize(700, 600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);*/
	}
}
