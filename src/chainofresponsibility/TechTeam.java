package chainofresponsibility;

public class TechTeam implements CustomerHandler{

	@Override
	public void handleRequest(Issue issue) {
		// TODO Auto-generated method stub
		if("LEVEL3".equals(issue.getPriority())) {
			System.out.println("tech team resolved the issue");
			issue.setStatus("SUCCESS");
		} else {
			System.out.println("Issue Could not be resolved");
			issue.setStatus("FAILED");
		}
	}
}
