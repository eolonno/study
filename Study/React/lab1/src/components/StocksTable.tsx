import React from 'react';

const StocksTable = () => {

    const stocks = [{
        stock_name: "EFX",
        company_name: "Equifax Inc",
        price: 163.55,
        currency: "USD",
        change: "+9.03"
    }, {
        stock_name: "IRM",
        company_name: "Iron Mountain Inc",
        price: 33.21,
        currency: "USD",
        change: "+1.42"
    }, {
        stock_name: "NTAP",
        company_name: "NetApp Inc",
        price: 54.81,
        currency: "USD",
        change: "-6.01"
    }, {
        stock_name: "CTL",
        company_name: "Centurylink Inc",
        price: 13.79,
        currency: "USD",
        change: "-1.37"
    }]

    return (
        <div style={{display: 'flex', justifyContent: 'center'}}>
            <table>
                <thead style={{fontWeight: 'bold'}}>
                <tr>
                    <td>Stock Name</td>
                    <td>Company Name</td>
                    <td>Price</td>
                    <td>Currency</td>
                    <td>Change</td>
                </tr>
                </thead>
                <tbody>
                    {stocks.map(stock =>
                        <tr key={stock.stock_name}>
                            <td>{stock.stock_name}</td>
                            <td>{stock.company_name}</td>
                            <td>{stock.price}</td>
                            <td>{stock.currency}</td>
                            <td style={{background: Number(stock.change) > 0 ? 'green' : 'red'}}>
                                {stock.change}
                            </td>
                        </tr>
                    )}
                </tbody>

            </table>
        </div>
    );
};

export default StocksTable;
