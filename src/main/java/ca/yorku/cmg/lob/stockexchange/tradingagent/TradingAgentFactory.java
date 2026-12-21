
package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

public class TradingAgentFactory extends AbstractTradingAgentFactory {

    @Override
    public TradingAgent createAgent(
            String type,
            String style,
            Trader t,
            StockExchange e,
            NewsBoard n) {

        // Choose the trading strategy
        ITradingStrategy strategy;

        if (style.equals("Conservative")) {
            strategy = new TradingAgentConservativeStrategy(t, e);
        } else if (style.equals("Aggressive")) {
            strategy = new TradingAgentAggressiveStrategy(t, e);
        } else {
            throw new IllegalArgumentException("Unknown trading style: " + style);
        }

        // Choose the type of trading agent
        if (type.equals("Institutional")) {
            return new TradingAgentInstitutional(t, e, n, strategy);
        } else if (type.equals("Retail")) {
            return new TradingAgentRetail(t, e, n, strategy);
        } else {
            throw new IllegalArgumentException("Unknown agent type: " + type);
        }
    }
}
