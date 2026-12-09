public class User {
  private String name;
  private int assetCount;
  public User(String name) {
    this.name = name;
    assetCount = 0;  
    }
  public void receive(){
    assetCount = assetCount + 1;
      }
  public void giveBack(){
    assetCount = assetCount - 1;
  }
  public boolean canReceive(){
return assetCount < 3;
}
    public String getName() {
    return name;
  }
  public void print() {
    System.out.println("사용자 이름: " + name + ", 보유 자산 수: " + assetCount);
  }
}
