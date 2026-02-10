package prices;
import java.util.HashMap;
import java.util.Random;
public class ProductManager {
    private final HashMap<String, ProductBook> productMap=new HashMap();
    private static ProductManager instance;
    private ProductManager(){

    }
    public static ProductManager getInstance(){
        if(instance==null){
            instance=new ProductManager();
        }
        return instance;
    }
    public void addProduct(String symbol) throws DataValidationException, InvalidArgumentException {
        if(symbol==null||!symbol.matches("[A-Z0-9.]{1,5}")){
            throw new DataValidationException("Symbol cannot be null and must contain 1-5 alphanumeric"
                    + "characters"

                    );
        }
       ProductBook productObj=new ProductBook(symbol);
        productMap.put(symbol,productObj);
    }
    public ProductBook getProductBook(String symbol) throws DataValidationException {
        if(!productMap.containsKey(symbol)){
            throw new DataValidationException("Product does not exist");
        }
        return productMap.get(symbol);
    }
    public String getRandomProduct() throws DataValidationException {
        if(productMap.isEmpty()){
            throw new DataValidationException("No products exist");
        }
      String[] keys=productMap.keySet().toArray(new String[0]);
        int size= productMap.size();;
        Random random=new Random();
        int randomnum= random.nextInt(size);
        return keys[randomnum];

    }
    public TradableDTO addTradable(Tradable o) throws DataValidationException, InvalidPriceException, InvalidArgumentException {
        if(o==null){
            throw new DataValidationException("Tradable cannot be null");
        }
        String product=o.getProduct();
        String userId=o.getUser();
        TradableDTO tradableDTO=new TradableDTO(o);
        ProductBook prodBook=getProductBook(o.getProduct());
        prodBook.add(o);
        UserManager.getInstance().updateTradable(userId, tradableDTO);
        return tradableDTO;


    }
    public TradableDTO[] addQuote(Quote q) throws DataValidationException, InvalidPriceException, InvalidArgumentException {
        if(q==null){
            throw new DataValidationException("Quote cannot be null");
        }
        ProductBook productBook=getProductBook(q.getSymbol());
        productBook.removeQuotesForUser(q.getUser());
        TradableDTO buyDto=addTradable(q.getQuoteSide(GlobalConstants.BookSide.BUY));
        TradableDTO sellDto=addTradable(q.getQuoteSide(GlobalConstants.BookSide.SELL));
        TradableDTO[] array=new TradableDTO[2];
        array[0]=buyDto;
        array[1]=sellDto;
        return array;

    }

    public TradableDTO cancel(TradableDTO o) throws DataValidationException, InvalidPriceException {
        if(o==null){
            throw new DataValidationException("DTO cannot be null");
        }
       String prodSymb=o.product();
        ProductBook prodBook=getProductBook(prodSymb);
        TradableDTO dto=prodBook.cancel(o.side(),o.tradableId());
        if(dto==null){
            return null;
        }else{
            return dto;
        }


    }
    public TradableDTO[] cancelQuote(String symbol,String user) throws DataValidationException, InvalidPriceException {
        if(symbol==null){
            throw new DataValidationException("Symbol cannot be null");
        }
        if(user==null){
            throw new DataValidationException("User cannot be null");
        }
        if(!productMap.containsKey(symbol)){
            throw new DataValidationException("Product does not exist");
        }

        ProductBook prodBook=getProductBook(symbol);
        TradableDTO[] dtoArray=prodBook.removeQuotesForUser(user);
        return dtoArray;

    }

    @Override
    public String toString() {
        StringBuilder strb=new StringBuilder();
        for(ProductBook p: productMap.values()){
            strb.append(p.toString());
        }
        return strb.toString();

    }
}
