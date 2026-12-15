package unit3ArraysAlgorithms.market;

public class MarketRunner {
    public static void main(String[] args) throws Exception {
        PriceFeed feed = new PriceFeed("TSLA");
        MarketMonitor market = new MarketMonitor();

        while (true) {
            double price = feed.fetchPrice();
            market.processTick(price);
            System.out.println(market);
            Thread.sleep(5000);
        }
    }
}
