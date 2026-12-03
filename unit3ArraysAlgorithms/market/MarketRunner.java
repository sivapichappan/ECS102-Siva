package unit3ArraysAlgorithms.market;

public class MarketRunner {
    public static void main(String[] args) throws Exception {
        PriceFeed feed = new PriceFeed("AAPL");
        MarketMonitor market = new MarketMonitor();

        while (true) {
            double price = feed.fetchPrice();
            market.processTick(price);
            System.out.println(market);
            Thread.sleep(2000);
        }
    }
}
