package prices;

public class Price implements Comparable<Price> {
    private final int cents;

    public Price(int cents){
        this.cents=cents;
    }
    public Price add(Price p) throws InvalidPriceException{
        if(p==null){
            throw new InvalidPriceException("The price cannot be null");

        }
        return new Price(this.cents+ p.cents);

    }
    public boolean isNegative(){
        return this.cents < 0;
    }



    public Price subtract(Price p) throws InvalidPriceException{
        if(p==null){
            throw new InvalidPriceException("The price cannot be null");

        }
        return new Price(this.cents-p.cents);
    }
    public Price multiply(int n){
        return new Price(this.cents*n);

    }
    public boolean greaterOrEqual(Price p)throws InvalidPriceException{
        if(p==null){
            throw new InvalidPriceException("The price cannot be null");

        }
        return this.cents>=p.cents;
    }
    public boolean lessOrEqual(Price p) throws InvalidPriceException{
        if(p==null){
            throw new InvalidPriceException("The price cannot be null");

        }
        return this.cents<=p.cents;
    }

    public boolean greaterThan(Price p)throws InvalidPriceException{
        if(p==null){
            throw new InvalidPriceException("The price cannot be null");

        }
        return this.cents>p.cents;

    }
    public boolean lessThan(Price p)throws InvalidPriceException{
        if(p==null){
            throw new InvalidPriceException("The price cannot be null");

        }
        return this.cents<p.cents;

    }

    @Override
    public boolean equals(Object o) {
        if(o==null||getClass()!=o.getClass()){
            return false;
        }
        Price other=(Price) o;
        return other.cents == this.cents;



    }
    @Override
    public int hashCode() {
        return Integer.hashCode(this.cents);
    }




    @Override
    public int compareTo(Price p) {
        if (p==null) {
            return -1;
        }
        return this.cents-p.cents;
    }

    @Override
    public String toString() {
        return String.format("$%,.2f",cents/100.0);
    }
}
