package ServerClient;

public class ClientInf {
	private Client user;
	private String code;
	
	public ClientInf(Client user, String code) {
		this.user = user;
		this.code = code;
	}
	public void setUser(Client user) {
		this.user = user;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public Client getUser() {
		return user;
	}
	public String getCode() {
		return code;
	}
}
