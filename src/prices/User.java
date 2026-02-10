package prices;
import java.util.HashMap;

public class User implements CurrentMarketObserver {
    private String userId;
    private final HashMap<String,TradableDTO> tradables=new HashMap<>();
    private final HashMap<String,CurrentMarketSide[]> currentMarkets=new HashMap<>();

    public User(String userId) throws InvalidArgumentException {
        setUserId(userId);
    }

    private void setUserId(String userId) throws InvalidArgumentException {
        if(!userId.matches("[A-Z]{3}")){
            throw new InvalidArgumentException("User ID must be 3 letters");

        }
        this.userId=userId;
    }
    public void updateTradable (TradableDTO o){
        if(o==null){
            return;
        }
        if(tradables.containsKey(o.tradableId())){
            tradables.replace(o.tradableId(),o);
        }else{
            tradables.put(o.tradableId(),o);
        }
    }

    @Override
    public String toString() {
        StringBuilder strb = new StringBuilder();
        strb.append("User Id: ").append(userId);


        for (TradableDTO t : tradables.values()) {
            strb.append("\n   Product: ").append(t.product())
                    .append(", Price: ").append(t.price())
                    .append(", OriginalVolume: ").append(t.originalVolume())
                    .append(", RemainingVolume: ").append(t.remainingVolume())
                    .append(", CancelledVolume: ").append(t.cancelledVolume())
                    .append(", FilledVolume: ").append(t.filledVolume())
                    .append(", User: ").append(t.user())
                    .append(", Side: ").append(t.side())
                    .append(", Id: ").append(t.tradableId());
        }

        return strb.toString();
    }

    @Override
    public void updateCurrentMarket(String symbol, CurrentMarketSide buySide, CurrentMarketSide sellSide) {
      CurrentMarketSide[] array=new CurrentMarketSide[]{buySide,sellSide};
      currentMarkets.put(symbol,array);
    }
    public String getUserId(){
        return userId;
    }
    public String getCurrentMarkets(){
        StringBuilder strb=new StringBuilder();
        for(String symbol: currentMarkets.keySet()){
            CurrentMarketSide[] side=currentMarkets.get(symbol);
            CurrentMarketSide buySide=side[0];
            CurrentMarketSide sellSide=side[1];


            strb.append(symbol).append(" ").append(buySide).append(" - ").append(sellSide).append("\n");
        }
        return strb.toString();



    }
}
