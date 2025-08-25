# OOD Stock Trading Platform

Requirements Followed:
1. A user can have many porfolios
2. Each portfolio can contain different stocks
3. Users can buy/sell stocks with trades
4. The total value of a portfolio can be calculated

### Nouns Identified
* User
* Portfolio
* Holdings
* Stocks
* Trade

### Responsibilities Defined

* A user owns portfolios
* Portfolios manage stocks, execute trades and calculate their total value
* Holdingsx represent ownership of stock
* Stocks contain information like ticker, price and company name
* Trade represents a buy or a sell, has information like date, quantity, and price.

### Class Diagram

![Basic Class Diagram for the Stock Trading Platform](image-1.png)

### Explaination

The users can have multiple portfolios meaning the user class has to handle a list of portfolios. Each portfolio has holdings and trades, this is to track the current positions held by a user but also the history of trades made by a user. Trade is abstract so it can be extended by different types of trades, currently buy and sell, but in the future things like dividends, options, etc. can be added. The design for stocks can be made extendable by making the Stock class more generalized into a Security class and abstract into ETFs and bonds possibly.

Not fully funcitonal but was meant to practice OOD.