public class AssetManager {
    public void assign(Asset asset, User user) {
        if (asset.checkAssigned() == true) {
            System.out.println("이미 배정된 자산입니다.");
            return;
        }
        if (user.canReceive() == false) {
            System.out.println("자산은 최대 3개까지 가질 수 있습니다.");
            return;
        }
        asset.assign();
        user.receive();
        System.out.println("배정 완료");
    }

    public void withdraw(Asset asset, User user) {
        if (asset.checkAssigned() == false) {
            System.out.println("배정되지 않은 자산은 회수할 수 없습니다.");
            return;
        }
        asset.withdraw();
        user.giveBack();
        System.out.println("회수 완료");
    }
}

