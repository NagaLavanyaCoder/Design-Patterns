package chainofresponsibility;

public class Client {
	private CustomerHandler handler;
	
	public Client(CustomerHandler han) {
		this.handler = han;
	}
	public void raiseIssue(Issue issue) {
		handler.handleRequest(issue);
	}
}
