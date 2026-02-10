package prices;

import java.util.ArrayList;
import java.util.TreeMap;
import java.util.Collections;

public class ProductBookSide {
    private final GlobalConstants.BookSide side;

    private final TreeMap<Price, ArrayList<Tradable>> bookEntries;
    public ProductBookSide(GlobalConstants.BookSide side){
        this.side=side;
        if (side == GlobalConstants.BookSide.BUY) {
            bookEntries = new TreeMap<>(Collections.reverseOrder());
        } else {
            bookEntries = new TreeMap<>();
        }

    }

    public TradableDTO add(Tradable o) throws DataValidationException {
        if(!bookEntries.containsKey(o.getPrice())){
            bookEntries.put(o.getPrice(),new ArrayList<>());
        }
        bookEntries.get(o.getPrice()).add(o);
        UserManager.getInstance().updateTradable(o.getUser(),o.makeTradableDTO());
        return new TradableDTO(o);

    }

    public TradableDTO cancel(String orderId) throws DataValidationException {
        for(Price p: bookEntries.keySet()){
            ArrayList<Tradable> tradable = bookEntries.get(p);
            for(Tradable t:tradable){
                if (t.getId().equals(orderId)){
                    //System.out.println("**Cancel:"+t);
                    tradable.remove(t);
                    t.setCancelledVolume(t.getCancelledVolume()+t.getRemainingVolume());
                    t.setRemainingVolume(0);
                    if(tradable.isEmpty()){
                        bookEntries.remove(p);
                    }
                    UserManager.getInstance().updateTradable(t.getUser(),t.makeTradableDTO());
                    return new TradableDTO(t);


                }

            }
        }
        if (side == GlobalConstants.BookSide.BUY) {
            System.out.println("Failed to cancel BUY order");
        } else {
            System.out.println("Failed to cancel SELL order");

        }
        return null;

    }

    public TradableDTO removeQuotesForUser(String userName) throws DataValidationException {
        if(userName==null){
            System.out.println("Failed to cancel null quote");
        }
        for(Price p: bookEntries.keySet()){
            ArrayList<Tradable> tradable = bookEntries.get(p);
            for(Tradable t:tradable){
                if(t.getUser().equals(userName)){
                   TradableDTO dto=cancel(t.getId());
                   if(tradable.isEmpty()){
                       bookEntries.remove(p);
                   }
                   UserManager.getInstance().updateTradable(t.getUser(),t.makeTradableDTO());
                   return dto;
                }
            }
        }

        return null;
    }

    public Price topOfBookPrice() {
        if(bookEntries.isEmpty()){
            return null;
        } else{
            return bookEntries.firstKey();
        }
    }

    public int topOfBookVolume() {
        if (bookEntries.isEmpty()) {
            return 0;
        }
        Price topPrice= bookEntries.firstKey();


        ArrayList<Tradable> topTradables = bookEntries.get(topPrice);
        int totalVolume = 0;

        for (Tradable t : topTradables) {
            totalVolume += t.getRemainingVolume();
        }

        return totalVolume;
    }

    public void tradeOut(Price price, int volToTrade) throws InvalidPriceException, DataValidationException {
        Price top = topOfBookPrice();
        if (top == null) {
            return;
        }
        if (top.greaterThan(price)) {
            return;
        }

        ArrayList<Tradable> tradables = bookEntries.get(top);
        int totalVolAtPrice = 0;
        for (Tradable t : tradables) {
            totalVolAtPrice += t.getRemainingVolume();
        }
        if (volToTrade >= totalVolAtPrice) {
            for (Tradable t : new ArrayList<>(tradables)) {
                int rv = t.getRemainingVolume();
                String sideFormatted;

                if (t.getSide() == GlobalConstants.BookSide.BUY) {
                    sideFormatted = "BUY";
                } else {
                    sideFormatted = "SELL";
                }
                t.setFilledVolume(t.getOriginalVolume());
                t.setRemainingVolume(0);
                System.out.println("FULL FILL: (" + sideFormatted + " " + rv + ") " + t);

            }
            bookEntries.remove(top);
            for(Tradable t: new ArrayList<>(tradables)){
                UserManager.getInstance().updateTradable(t.getUser(),t.makeTradableDTO());
            }
            return;


        } else {
            int remainder = volToTrade;
            for (Tradable t : tradables) {
                double ratio = (double) t.getRemainingVolume() / totalVolAtPrice;
                int toTrade = (int) Math.ceil(volToTrade * ratio);
                toTrade = Math.min(toTrade, remainder);
                String sideFormatted;
                if (t.getSide() == GlobalConstants.BookSide.BUY) {
                    sideFormatted = "BUY";
                } else {
                    sideFormatted = "SELL";
                }


                t.setFilledVolume(t.getFilledVolume() + toTrade);
                t.setRemainingVolume(t.getRemainingVolume() - toTrade);
                System.out.println("PARTIAL FILL: (" + sideFormatted + " " + toTrade + ") " + t);
                remainder -= toTrade;



            }
            for(Tradable t: new ArrayList<>(tradables)){
                UserManager.getInstance().updateTradable(t.getUser(),t.makeTradableDTO());
            }
            return;
        }
    }
    @Override
    public String toString() {
        StringBuilder strb = new StringBuilder();
        strb.append("Side: ").append(side);

        if (bookEntries.isEmpty()) {
            strb.append("\n\t<Empty>");
            return strb.toString();
        }

        for (Price price : bookEntries.keySet()) {
            strb.append("\n\t").append(price).append(":");
            ArrayList<Tradable> tradables = bookEntries.get(price);

            for (Tradable t : tradables) {
                strb.append("\n\t\t").append(t.getUser()).append(" ");

                String type;
                if (t.getClass().getSimpleName().equals("QuoteSide")) {
                    type = t.getSide() == GlobalConstants.BookSide.BUY ? "BUY side quote" : "SELL side quote";
                } else {
                    type = t.getSide() == GlobalConstants.BookSide.BUY ? "BUY side order" : "SELL side order";
                }
                strb.append(type).append(" for ").append(t.getProduct()).append(": ")
                        .append("Price: ").append(t.getPrice()).append(", Orig Vol: ")
                        .append(t.getOriginalVolume()).append(", Rem Vol: ")
                        .append(t.getRemainingVolume()).append(", Fill Vol: ")
                        .append(t.getFilledVolume()).append(", CXL Vol: ")
                        .append(t.getCancelledVolume()).append(", ID: ")
                        .append(t.getId());
            }
        }

        return strb.toString();

    }
}
