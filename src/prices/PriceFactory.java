package prices;
import java.util.TreeMap;


public class PriceFactory {
    private static final TreeMap<Integer,Price> priceEntries=new TreeMap<>();
    public static Price makePrice(int value){
        if(priceEntries.containsKey(value)){
            return priceEntries.get(value);
        }
        Price price= new Price(value);
        priceEntries.put(value,price);
        return price;
    }


    public static Price makePrice(String stringValueIn) throws InvalidPriceException{
        if(stringValueIn==null|| stringValueIn.isEmpty()){
            throw new InvalidPriceException("Invalid input: Cannot be null or empty");
        }
        String newString = stringValueIn.replace("$", "").replace(",", "");

        int decimalCount = 0;
        for (char ch : newString.toCharArray()) {
            if (ch == '.') {
                decimalCount++;
                if (decimalCount > 1) {
                    throw new InvalidPriceException("Invalid price format: Cannot have more than 1 decimal.");
                }
            }
        }

        for (char ch : newString.toCharArray()) {
            if (!Character.isDigit(ch) && ch != '.' && ch != '-') {
                throw new InvalidPriceException("Invalid price format: Non-numeric characters found.");
            }
        }

        if (newString.contains(".")) {
            String[] moneyParts = newString.split("\\.");
            if (moneyParts.length == 1 || moneyParts[1].isEmpty()) {
                moneyParts = new String[] {moneyParts[0], "0"};
            }

            if (!moneyParts[1].equals("0") && (moneyParts[1].length() == 1 || moneyParts[1].length() > 2)) {
                throw new InvalidPriceException("Invalid price format: Incorrect number of digits after the decimal.");
            }
        }


        double valueInDollars = Double.parseDouble(newString);
        int cents = (int) Math.round(valueInDollars*100);
        if(priceEntries.containsKey(cents)){
            return priceEntries.get(cents);
        }
        Price price= new Price(cents);
        priceEntries.put(cents,price);
        return price;




    }


}
