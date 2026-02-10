package prices;

import java.util.HashMap;
import java.util.ArrayList;
public class CurrentMarketPublisher {
    private final HashMap<String,ArrayList<CurrentMarketObserver>> filters=new HashMap();
    private static CurrentMarketPublisher instance;
    private CurrentMarketPublisher(){

    }
    public static CurrentMarketPublisher getInstance(){
        if(instance==null){
            instance=new CurrentMarketPublisher();
        }
        return instance;
    }
    public void subscribeCurrentMarket(String symbol, CurrentMarketObserver cmo){
        if(!filters.containsKey(symbol)){
            ArrayList<CurrentMarketObserver> stockArray=new ArrayList<>();
            filters.put(symbol,stockArray);


        }
            filters.get(symbol).add(cmo);

    }
    public void unSubscribeCurrentMarket(String symbol, CurrentMarketObserver cmo){
        if(!filters.containsKey(symbol)) {
            return;
        }
        ArrayList<CurrentMarketObserver> stockArray=filters.get(symbol);
        stockArray.remove(cmo);

    }
    public void acceptCurrentMarket(String symbol, CurrentMarketSide buySide, CurrentMarketSide sellSide){
        if(!filters.containsKey(symbol)){
            return;
        }
        ArrayList<CurrentMarketObserver> stockArray=filters.get(symbol);
        for(CurrentMarketObserver observer:stockArray){
            observer.updateCurrentMarket(symbol,buySide,sellSide);


        }
    }


}
