package game.model;

// 자바의 열거형에 대한 지식의 부재로 AI를 활용했습니다.
public enum Color {
	WHITE(1),
	BLACK(2),
	BOTH(3);
	
	private final int value;
	
	private Color(int value) {
		this.value = value;
	}
	
	public int getValue() {
		return value;
	}
}