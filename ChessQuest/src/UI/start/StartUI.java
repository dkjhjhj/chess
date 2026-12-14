package UI.start;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;
import ServerClient.Client;
import UI.room.RoomUI;

public class StartUI extends JPanel{
	private JButton b_start, b_exit;
	private JLabel title = new JLabel("체스 퀘스트");
	private Client client;
	public StartUI(Client client) {
		this.client = client;
		buildGUI();
	}
	public void buildGUI() {
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS)); //박스레이아웃에 대한 코드 외부검색
		add(titlePanel());
		add(Box.createVerticalStrut(10)); // 간격추가
		add(startPanel());
		add(Box.createVerticalStrut(10));
		add(exitPanel());
	}
	public JPanel titlePanel() {
		JPanel titlePanel = new JPanel();
		titlePanel.setPreferredSize(new Dimension(500, 300));//패널의 넓이
		titlePanel.setMaximumSize(new Dimension(500, 300));//패널의 최대 넓이
		titlePanel.setLayout(new BorderLayout());
		title.setHorizontalAlignment(0);
		title.setFont(new Font(null, Font.BOLD, 36));
		titlePanel.add(title, BorderLayout.CENTER);
		return titlePanel;
	}
	public JPanel startPanel() {
		JPanel startPanel = new JPanel();
		b_start = new JButton("게임 시작");
		b_start.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				client.connectToServer();
				//client.setFrame(new RoomUI(client));
			}
		});
		b_start.setPreferredSize(new Dimension(300, 70));
		b_start.setMaximumSize(new Dimension(300, 70));
		b_start.setFont(new Font(null, Font.PLAIN, 30));
		startPanel.add(b_start);
		return startPanel;
	}
	public JPanel exitPanel() {
		JPanel exitPanel = new JPanel();
		b_exit = new JButton("종료");
		b_exit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		b_exit.setPreferredSize(new Dimension(300, 70));
		b_exit.setMaximumSize(new Dimension(300, 70));
		b_exit.setFont(new Font(null, Font.PLAIN, 30));
		exitPanel.add(b_exit);
		return exitPanel;
	}
	public static void main(String[] args) {
		/*StartUI a = new StartUI();
		JFrame frame = new JFrame("ChessGUI");
		frame.add(a);
		frame.setSize(700, 600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);*/
	}
}
