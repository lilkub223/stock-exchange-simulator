package prices;

public class ProductBook {
    private final String product;
  private final ProductBookSide buySide;
    private final ProductBookSide sellSide;
    public ProductBook(String product) throws InvalidArgumentException {
        if (!product.matches("[A-Z0-9.]{1,5}")) {
            throw new InvalidArgumentException("Product must be 1 to 5 alphanumeric characters (e.g., WMT, F, 3M).");
        }
        else{
            this.product=product;
        }

        this.buySide=new ProductBookSide(GlobalConstants.BookSide.BUY);
        this.sellSide=new ProductBookSide(GlobalConstants.BookSide.SELL);




    }

    public TradableDTO add(Tradable t) throws InvalidPriceException, DataValidationException, InvalidArgumentException {
       // System.out.println("**ADD: "+t);
        if(t==null){
            throw new InvalidArgumentException("t cannot be null");
        }
        TradableDTO addedTradable;
        if (t.getSide() == GlobalConstants.BookSide.BUY) {
            addedTradable = buySide.add(t);
        } else {
            addedTradable = sellSide.add(t);
        }

        tryTrade();
        updateMarket();
        return addedTradable;

    }
    public TradableDTO[] add(Quote qte) throws InvalidPriceException, DataValidationException, InvalidArgumentException {
        removeQuotesForUser(qte.getUser());
        TradableDTO buyDTO = buySide.add(qte.getQuoteSide(GlobalConstants.BookSide.BUY));
        TradableDTO sellDTO = sellSide.add(qte.getQuoteSide(GlobalConstants.BookSide.SELL));
        /*if (buyDTO != null) {
            System.out.println("**ADD: " + qte.getQuoteSide(GlobalConstants.BookSide.BUY).toString());
        }
        if (sellDTO != null) {
            System.out.println("**ADD: " + qte.getQuoteSide(GlobalConstants.BookSide.SELL).toString());
        }*/
        tryTrade();
        return new TradableDTO[]{buyDTO, sellDTO};


    }
    public TradableDTO cancel(GlobalConstants.BookSide side,String orderId) throws DataValidationException, InvalidPriceException {
        if (side==GlobalConstants.BookSide.BUY) {
            TradableDTO dto=buySide.cancel(orderId);
            updateMarket();
            return dto;
        } else {
            TradableDTO dto=buySide.cancel(orderId);
            updateMarket();
            return dto;
        }


    }
    public TradableDTO[] removeQuotesForUser(String userName) throws DataValidationException, InvalidPriceException {
        TradableDTO buyDTO = buySide.removeQuotesForUser(userName);
        TradableDTO sellDTO = sellSide.removeQuotesForUser(userName);
        updateMarket();
        return new TradableDTO[]{buyDTO, sellDTO};

    }
    public String getTopOfBookString(GlobalConstants.BookSide side)  {
        Price topPrice;
        int topVolume;

        if (side == GlobalConstants.BookSide.BUY) {
            topPrice = buySide.topOfBookPrice();
            topVolume = buySide.topOfBookVolume();
        } else {
            topPrice = sellSide.topOfBookPrice();
            topVolume = sellSide.topOfBookVolume();
        }
        if (topPrice == null) {
            return "Top of " + side + " book: $0.00 x 0";
        }
        return "Top of " + side + " book: " + topPrice + " x " + topVolume;

    }
    public void tryTrade() throws InvalidPriceException, DataValidationException {
        Price topBuyPrice = buySide.topOfBookPrice();
        Price topSellPrice = sellSide.topOfBookPrice();
        if (topBuyPrice == null||topSellPrice==null) return;
        int totalToTrade = Math.max(
                buySide.topOfBookVolume(),
                sellSide.topOfBookVolume()
        );
        if(totalToTrade<=0) return;



        while(totalToTrade>0){
            topBuyPrice = buySide.topOfBookPrice();
            topSellPrice = sellSide.topOfBookPrice();

            if (topBuyPrice == null || topSellPrice == null) return;


            if (topSellPrice.greaterThan(topBuyPrice)) return;

            int toTrade=Math.min(buySide.topOfBookVolume(), sellSide.topOfBookVolume());


            buySide.tradeOut(topBuyPrice, toTrade);
            sellSide.tradeOut(topSellPrice, toTrade);
            totalToTrade=totalToTrade-toTrade;

        }

    }
    private void updateMarket() throws InvalidPriceException {
        Price buyTopPrice=buySide.topOfBookPrice();
        int buyTopVolume=buySide.topOfBookVolume();
        Price sellTopPrice=sellSide.topOfBookPrice();
        int sellTopVolume=sellSide.topOfBookVolume();
        CurrentMarketTracker.getInstance().updateMarket(product,buyTopPrice,buyTopVolume,sellTopPrice,sellTopVolume);

    }
    @Override
    public String toString() {
        return "--------------------------------------------\n" +
                "Product Book: " + product + "\n" +
                buySide.toString() + "\n" +
                sellSide.toString() +
                "\n--------------------------------------------";
    }
}





