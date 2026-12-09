public class Main {
  public static void main(String[] args) {
    AssetManager manager = new AssetManager();

    boolean loaded = manager.loadAssets();
    if (!loaded) {
      manager.addAsset(new Asset("노트북"));
      manager.addAsset(new Asset("모니터"));
    }

    manager.addUser(new User("이원준"));
    manager.addUser(new User("홍길동"));

    manager.assignAsset("노트북", "이원준");
    manager.printAssets();

    manager.saveAssets();
  }
}
