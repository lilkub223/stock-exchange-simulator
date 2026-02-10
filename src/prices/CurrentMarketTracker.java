package prices;

public class CurrentMarketTracker {
    private static CurrentMarketTracker instance;
    private CurrentMarketTracker(){

    }
    public static CurrentMarketTracker getInstance(){
        if(instance==null){
            instance=new CurrentMarketTracker();

        }
        return instance;

    }
    public void updateMarket(String symbol, Price buyPrice, int buyVolume, Price sellPrice, int sellVolume) throws InvalidPriceException {
        Price width;
        if(sellPrice==null||buyPrice==null){
            width= new Price(0);
        }else{
            width=sellPrice.subtract(buyPrice);
        }
        CurrentMarketSide buyMarketSide=new CurrentMarketSide(buyPrice,buyVolume);
        CurrentMarketSide sellMarketSide=new CurrentMarketSide(sellPrice,sellVolume);
        String buyString = (buyPrice == null) ? "$0.00" : buyPrice.toString();
        String sellString = (sellPrice == null) ? "$0.00" : sellPrice.toString();

        System.out.println("*********** Current Market ***********");
        System.out.println(symbol+" "+buyString+"x"+buyVolume+" - "+sellString+"x"
        +sellVolume+" "+"["+width+"]");
        System.out.println("**************************************");
        CurrentMarketPublisher.getInstance().acceptCurrentMarket(symbol,buyMarketSide,sellMarketSide);
    }
}
