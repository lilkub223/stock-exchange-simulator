package prices;

public class Quote {
    private String user;

    private String product;

    private final QuoteSide buySide;

    private final QuoteSide sellSide;

    public Quote(String symbol, Price buyPrice, int buyVolume,Price sellPrice,int sellVolume,String userName) throws InvalidPriceException, InvalidArgumentException {
        setUser(userName);
        setProduct(symbol);
        this.buySide = new QuoteSide(userName, symbol, buyPrice, buyVolume, GlobalConstants.BookSide.BUY);
        this.sellSide = new QuoteSide(userName, symbol, sellPrice, sellVolume, GlobalConstants.BookSide.SELL);
    }


    private void setUser(String user) throws  InvalidArgumentException {
        if (!user.matches("[A-Z]{3}")) {
            throw new InvalidArgumentException("User must be exactly 3 uppercase letters (e.g., ABC, XYZ).");
        }
        this.user = user;
    }

    private void setProduct(String product) throws InvalidArgumentException {
        if (!product.matches("[A-Z0-9.]{1,5}")) {
            throw new InvalidArgumentException("Product must be 1 to 5 alphanumeric characters (e.g., WMT, F, 3M).");
        }
        this.product = product;

    }
    public QuoteSide getQuoteSide(GlobalConstants.BookSide sideIn) throws InvalidArgumentException {
        if(sideIn==GlobalConstants.BookSide.BUY){
            return buySide;
        }
        if (sideIn==GlobalConstants.BookSide.SELL){
            return sellSide;
        }

        throw new InvalidArgumentException("Invalid BookSide: Must be BUY or SELL.");


    }

    public String getSymbol(){
        return product;
    }

    public String getUser(){
        return user;
    }

}
