package prices;

public class CurrentMarketSide {
   private Price price;
   private int volume;

   public CurrentMarketSide(Price price, int volume){
       this.price=price;
       this.volume=volume;
   }

    @Override
    public String toString() {
        String priceString=(price == null) ? "$0.00" : price.toString();
        return priceString+"x"+volume;
    }
}
