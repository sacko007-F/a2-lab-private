
package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.Event;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

/**
 * A trading agent that receives news and reacts by submitting ask or bid orders.
 */
public abstract class TradingAgent implements INewsObserver {

    protected Trader t;
    protected StockExchange exc;
    protected NewsBoard news;
    protected ITradingStrategy strategy;

    public TradingAgent(Trader t, StockExchange e, NewsBoard n,
                        ITradingStrategy strategy) {
        this.t = t;
        this.exc = e;
        this.news = n;
        this.strategy = strategy;

        // Register this agent to receive news notifications
        news.registerObserver(this);
    }

    /**
     * Existing polling method, retained for pollingTest().
     */
    public void timeAdvancedTo(long time) {
        pollForEvents(time);
    }

    /**
     * Receives an event pushed by NewsBoard.
     */
    @Override
    public void update(Event e) {
        examineEvent(e);
    }

    private void examineEvent(Event e) {
        int positionInSecurity =
            exc.getAccounts().getTraderAccount(t)
                .getPosition(e.getSecrity().getTicker());

        if (positionInSecurity > 0) {
            strategy.actOnEvent(
                e,
                positionInSecurity,
                exc.getPrice(e.getSecrity().getTicker())
            );
        }
    }

    private void pollForEvents(long time) {
        Event e = news.getEventAt(time);

        if (e != null) {
            examineEvent(e);
        }
    }
}
