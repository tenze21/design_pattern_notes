public class Agent {
  private String agentId;
  private Address workLocLocation;
  public Agent(String id, Address workLocation){
    this.agentId=id;
    this.workLocLocation=workLocation;
  }

  public String getAgentId() { return agentId; }
}
