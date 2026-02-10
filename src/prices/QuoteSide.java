package prices;

public class QuoteSide implements Tradable{
    private String user;
    private String product;

    private Price price;

    private GlobalConstants.BookSide side;

    private int originalVolume;

    private int remainingVolume;

    private int cancelledVolume;

    private int filledVolume;

    private String id;

    public QuoteSide(String user,String product,Price price,int originalVolume,GlobalConstants.BookSide side) throws InvalidPriceException, InvalidArgumentException {
        setUser(user);
        setProduct(product);
        setPrice(price);
        setSide(side);
        setOriginalVolume(originalVolume);

        setRemainingVolume(originalVolume);
        setCancelledVolume(0);
        setFilledVolume(0);
        setId(this.user + this.product + this.price + System.nanoTime());

    }

    private void setId(String id) throws InvalidArgumentException {
        if (id == null || id.isEmpty()) {
            throw new InvalidArgumentException("ID cannot be null or empty.");
        }
        this.id = id;
    }
    @Override
    public String getId() {
        return id;
    }



    @Override
    public int getRemainingVolume() {
        return remainingVolume;
    }


    @Override
    public void setCancelledVolume(int newVol) {
        this.cancelledVolume=newVol;

    }

    @Override
    public int getCancelledVolume() {
        return cancelledVolume;
    }

    @Override
    public void setRemainingVolume(int newVol) {
        this.remainingVolume = newVol;


    }


    @Override
    public TradableDTO makeTradableDTO() {
        return new TradableDTO(user, product, price, originalVolume, remainingVolume, cancelledVolume, filledVolume, side, id);
    }

    private void setPrice(Price price)throws InvalidPriceException{
        if(price==null){
            throw new InvalidPriceException("Price cannot be null");
        }
        this.price=price;

    }

    @Override
    public Price getPrice() {
        return price;
    }

    @Override
    public void setFilledVolume(int newVol) {
        this.filledVolume=newVol;

    }

    @Override
    public int getFilledVolume() {
        return filledVolume;
    }

    private void setSide(GlobalConstants.BookSide side) throws  InvalidArgumentException {
        if(side==null){
            throw new InvalidArgumentException("Side cannot be null");

        }
        this.side=side;

    }

    @Override
    public GlobalConstants.BookSide getSide() {
        return side;
    }

    private void setUser(String user) throws  InvalidArgumentException {
        if (!user.matches("[A-Z]{3}")) {
            throw new InvalidArgumentException("User must be exactly 3 uppercase letters (e.g., ABC, XYZ).");
        }
        this.user = user;
    }

    @Override
    public String getUser() {
        return user;
    }

    private void setProduct(String product) throws InvalidArgumentException {
        if (!product.matches("[A-Z0-9.]{1,5}")) {
            throw new InvalidArgumentException("Product must be 1 to 5 alphanumeric characters (e.g., WMT, F, 3M).");
        }
        this.product = product;
    }


    @Override
    public String getProduct() {
        return product;
    }
    private void setOriginalVolume(int originalVolume) throws InvalidArgumentException {
        if(originalVolume<=0||originalVolume>10000){
            throw new InvalidArgumentException("Original volume has to be greater than 0 and less then 10,000 ");

        }
        this.originalVolume=originalVolume;
    }

    @Override
    public int getOriginalVolume() {
        return originalVolume;
    }
    @Override
    public String toString() {
        return user + " " + side + " side quote for " + product + ": " + price +
                ", Orig Vol: " + originalVolume +
                ", Rem Vol: " + remainingVolume +
                ", Fill Vol: " + filledVolume +
                ", CXL Vol: " + cancelledVolume +
                ", ID: " + id;
    }
}
