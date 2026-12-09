public class Main {
  public static void main(String[] args) {
    AssetManager manager = new AssetManager();

    Asset laptop = new Asset("노트북");
    Asset monitor = new Asset("모니터");
    manager.addAsset(laptop);
    manager.addAsset(monitor);

    manager.addUser(new User("이원준"));

    manager.printAssets();
  }
}
