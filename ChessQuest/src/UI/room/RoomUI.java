package UI.room;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

import ServerClient.Client;
import UI.start.StartUI;

public class RoomUI extends JPanel{
	private JButton b_craete, b_enter;
	private Client client;
	private JButton b_exit;
	
	public RoomUI(Client client) {
		this.client = client;
		buildGUI();
	}
	public void buildGUI() {
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		add(Box.createVerticalStrut(100));
		add(craetePanel());
		add(Box.createVerticalStrut(10));
		add(enterPanel());
		add(Box.createVerticalStrut(10));
		add(exitPanel());
	}
	public JPanel craetePanel() {
		JFrame frame = client.getFrame();
		JPanel craetePanel = new JPanel();
		b_craete = new JButton("방 만들기");
		b_craete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				client.setFrame(new RoomCreate(client));
			}
		});
		b_craete.setPreferredSize(new Dimension(300, 70));
		b_craete.setMaximumSize(new Dimension(300, 70));
		b_craete.setFont(new Font(null, Font.PLAIN, 30));
		craetePanel.add(b_craete);
		return craetePanel;
	}
	public JPanel enterPanel() {
		JFrame frame = client.getFrame();
		JPanel enterPanel = new JPanel();
		b_enter = new JButton("방 입장하기");
		b_enter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				client.setFrame(new RoomEnter(client));
			}
		});
		b_enter.setPreferredSize(new Dimension(300, 70));
		b_enter.setMaximumSize(new Dimension(300, 70));
		b_enter.setFont(new Font(null, Font.PLAIN, 30));
		enterPanel.add(b_enter);
		return enterPanel;
	}
	public JPanel exitPanel() {
		JPanel exitPanel = new JPanel();
		b_exit = new JButton("이전으로");
		b_exit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				client.disconnect();
				client.setFrame(new StartUI(client));
			}
		});
		b_exit.setPreferredSize(new Dimension(300, 70));
		b_exit.setMaximumSize(new Dimension(300, 70));
		b_exit.setFont(new Font(null, Font.PLAIN, 30));
		exitPanel.add(b_exit);
		return exitPanel;
	}
	public static void main(String[] args) {
		/*RoomUI a = new RoomUI();
		JFrame frame = new JFrame("ChessGUI");
		frame.add(a);
		frame.setSize(700, 600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);*/
	}
}
