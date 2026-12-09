public class Asset {
  private String name;
  private boolean isAssigned;
  public Asset(String name) {
    this.name = name;
    this.isAssigned = false;  
    }
 public void assign() {
  this.isAssigned = true;
}
   public void unassign() {
  this.isAssigned = false;
}
  public boolean isAssigned() {
  return isAssigned;
}
  Asset.java를 열고 print() 위에 추가해요.
public String getName() {
return name;
}
   public void print() {
  System.out.println("자산 이름: " + name + ", 배정 여부: " + isAssigned);
   }
}
