import React from 'react';

const ChessTable = (props: any) => {

    let cells = new Array<React.ReactElement>();
    let symbolNodes = new Array<React.ReactElement>();
    let numberNodes = new Array<React.ReactElement>();
    let symbols : String = 'ABCDEFGH';
    let numbers : String = '12345678';

    let colorFlag = true;

    for (let i = 0; i < Math.pow(props.size, 2); i++) {
        cells.push(
            <div key={i} style={{
                background: colorFlag
                    ? '#c2c1c1'
                    : 'black'
            }} />);
        if((i + 1) % props.size !== 0)
        {
            colorFlag = !colorFlag;
        }
    }

    for (const symbol in symbols) {
        console.log(symbols)
        symbolNodes.push(<div style={{fontSize: 18}}>{symbols[symbol]}</div>)
    }

    for (const number in numbers) {
        numberNodes.push(<div style={{fontSize: 18}}>{number}</div>)
    }

    return (
        <div style={{
            display: "inline-grid",
            gridTemplateColumns: '0.1fr, 1fr, 0.1fr',
            gridTemplateRows: '0.1fr, 1fr, 0.1fr'
        }}>
            <div style={{
                gridColumn: '2',
                gridRow: '1',
                display: 'flex',
                justifyContent: "space-around",
                height: "100%",
                width: "100%"
            }}>
                {symbolNodes}
            </div>
            <div style={{
                gridColumn: '2',
                gridRow: '3',
                display: 'flex',
                justifyContent: "space-around",
                height: "100%",
                width: "100%"
            }}>
                {symbolNodes}
            </div>
            <div style={{
                gridColumn: '3',
                gridRow: '2',
                display: 'flex',
                flexDirection: "column",
                justifyContent: "space-around",
                height: "100%",
                width: "100%"
            }}>
                {numberNodes}
            </div>
            <div style={{
                gridColumn: '1',
                gridRow: '2',
                display: 'flex',
                flexDirection: "column",
                justifyContent: "space-around",
                height: "100%",
                width: "100%"
            }}>
                {numberNodes}
            </div>
            <div style={{
                padding: '10px',
                display: 'inline-grid',
                gridColumnStart: '2',
                gridRowStart: '2',
                width: props.size * 100,
                height: props.size * 100,
                gridTemplateColumns: 'repeat(' + props.size + ', 1fr)',
                gridTemplateRows: 'repeat(' + props.size + ', 1fr)'
            }}>
                {cells}
            </div>
        </div>
    );
};

export default ChessTable;
