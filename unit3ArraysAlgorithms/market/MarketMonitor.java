package unit3ArraysAlgorithms.market;

/*
Questions

1. The monitor does not need to remember every price. It only keeps a few numbers: the highest
price, the lowest price, how many prices it has seen, and the total of all the prices. Each new
price just updates those numbers. The average is the total divided by the count.

2. It would print Low: $0.00 every time. The low starts at 0, and no real price is smaller than 0,
so the low never gets replaced. The first price has to be saved as the low and the high.

3. The line never changes, so the loop keeps using the same line forever. It never stops.

4. Local variables disappear when the method ends. Instance variables stay with the object, so
the object remembers the high, low, total, and count between ticks.

5. No. The median is the middle price after sorting all the prices, so you would need to keep
every price. High, low, and total can't tell you what the middle price is.
*/

public class MarketMonitor {

    private double currentPrice;
    private double tickChange;
    private double highestPrice;
    private double lowestPrice;
    private int totalTicks;
    private double priceSum;

    public MarketMonitor() {
        currentPrice = 0;
        tickChange = 0;
        highestPrice = 0;
        lowestPrice = 0;
        totalTicks = 0;
        priceSum = 0;
    }

    public void processTick(double price) {

        if (totalTicks == 0) {
            tickChange = 0;
        } else {
            tickChange = price - currentPrice;
        }
        currentPrice = price;

        totalTicks++;
        priceSum += currentPrice;

        if (totalTicks == 1) {
            highestPrice = price;
            lowestPrice = price;
        } else if (price > highestPrice) {
            highestPrice = price;
        } else if (price < lowestPrice) {
            lowestPrice = price;
        }
    }

    public double getCurrentPrice(){
        return currentPrice;
    }

    public double getHighestPrice() {
        return highestPrice;
    }

    public double getLowestPrice(){
        return lowestPrice;
    }

    public int getTotalTicks(){
        return totalTicks;
    }

    public double getAveragePrice() {
        if (totalTicks == 0) {
            return 0.0;
        }
        return priceSum / totalTicks;
    }

    public String toString(){
        return String.format("Tick %d | Price: $%,.2f (%+.2f) | High: $%,.2f | Low: $%,.2f | Avg: $%,.2f",
                totalTicks, currentPrice, tickChange, highestPrice, lowestPrice, getAveragePrice());
    }
}
