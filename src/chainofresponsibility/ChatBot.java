package chainofresponsibility;

public class ChatBot implements CustomerHandler{

	private CustomerHandler cush;
	
	
	public ChatBot(CustomerHandler handler) {
		this.cush = handler;
	}


	@Override
	public void handleRequest(Issue issue) {
		// TODO Auto-generated method stub
		if("LEVEL1".equals(issue.getPriority())) {
			System.out.println("Chatbot resolved the issue");
			issue.setStatus("SUCCESS");
		} else {
			System.out.println("Not resolved in by chatbot, moving to the next handler");
			cush.handleRequest(issue);
			issue.setStatus("PENDING");
		}
	}

}
