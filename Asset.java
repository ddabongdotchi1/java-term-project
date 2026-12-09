public class Asset {
    private String assetName;
    private boolean isAssigned;
    
public Asset(String assetName){
            this.assetName = assetName;
        this.isAssigned = false;
    }
        public String getAssetName(){
        return assetName;
    }
        public boolean checkAssigned(){
        return isAssigned;
    }
        public void assign()
    {
        isAssigned = true;
    }
        public void withdraw()
    {
        isAssigned = false;
    }
     public void print()
    {
        System.out.println("자산 이름: " + assetName + ", 배정 여부: " + isAssigned);
    }
}
