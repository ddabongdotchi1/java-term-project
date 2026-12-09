import java.util.ArrayList;
import java.io.*;

public class AssetManager {
  private ArrayList<Asset> assets = new ArrayList<>();
  private ArrayList<User> users = new ArrayList<>();
  public void addAsset(Asset asset) {
    assets.add(asset);
}
  public void addUser(User user) {
  users.add(user);
}
  public void printAssets() {for (Asset a : assets) { a.print(); 
    }
  }
    public Asset findAsset(String name) {
    for (Asset a : assets) {
      if (a.getName().equals(name)) {
        return a;
      }
    }
    return null;
  }
    public boolean removeAsset(String name) {
    Asset a = findAsset(name);
    if (a != null) {
      assets.remove(a);
      return true;
    }
    return false;
  }
    public User findUser(String name) {
    for (User u : users) {
      if (u.getName().equals(name)) {
        return u;
      }
    }
    return null;
  }

  public boolean assignAsset(String assetName, String userName) {
    Asset a = findAsset(assetName);
    User u = findUser(userName);
    if (a == null || u == null) return false;
    if (a.isAssigned() || !u.canReceive()) return false;
    a.assign();
    u.receive();
    return true;
  }
    public void saveAssets() {
    try {
      PrintWriter pw = new PrintWriter(new FileWriter("assets.txt"));
      for (Asset a : assets) {
        pw.println(a.getName() + "," + a.isAssigned());
      }
      pw.close();
      System.out.println("저장 완료");
    } catch (IOException e) {
      System.out.println("저장 실패");
    }
  }
    public boolean loadAssets() {
    try {
      BufferedReader br = new BufferedReader(new FileReader("assets.txt"));
      String line;
      while ((line = br.readLine()) != null) {
        String[] parts = line.split(",");
        Asset a = new Asset(parts[0]);
        if (parts[1].equals("true")) {
          a.assign();
        }
        assets.add(a);
      }
      br.close();
      System.out.println("불러오기 완료");
      return true;
    } catch (IOException e) {
      System.out.println("저장된 파일이 없습니다");
      return false;
    }
  }
  
}
