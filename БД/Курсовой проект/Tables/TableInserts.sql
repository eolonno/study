-- CinemaMerchant
DECLARE
    RESPONSE CLOB;
BEGIN
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaMerchant</Table><Fields>MerchantID, MerchantName, MerchantAddress, MerchantPhone, MerchantEmail, MerchantActiveStatus</Fields><Values>SYS_GUID(), ''Merchant 1'', ''London, 37 street'', ''+4456429906'', ''merchant1@email.com'', 0</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaMerchant</Table><Fields>MerchantID, MerchantName, MerchantAddress, MerchantPhone, MerchantEmail, MerchantActiveStatus</Fields><Values>SYS_GUID(), ''Merchant 2'', ''London, 30 street'', ''+4425324995'', ''merchant2@email.com'', 1</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaMerchant</Table><Fields>MerchantID, MerchantName, MerchantAddress, MerchantPhone, MerchantEmail, MerchantActiveStatus</Fields><Values>SYS_GUID(), ''Merchant 3'', ''London, 63 street'', ''+4445962789'', ''merchant3@email.com'', 0</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaMerchant</Table><Fields>MerchantID, MerchantName, MerchantAddress, MerchantPhone, MerchantEmail, MerchantActiveStatus</Fields><Values>SYS_GUID(), ''Merchant 4'', ''London, 99 street'', ''+4455009532'', ''merchant4@email.com'', 0</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaMerchant</Table><Fields>MerchantID, MerchantName, MerchantAddress, MerchantPhone, MerchantEmail, MerchantActiveStatus</Fields><Values>SYS_GUID(), ''Merchant 5'', ''London, 19 street'', ''+4493217480'', ''merchant5@email.com'', 1</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaMerchant</Table><Fields>MerchantID, MerchantName, MerchantAddress, MerchantPhone, MerchantEmail, MerchantActiveStatus</Fields><Values>SYS_GUID(), ''Merchant 6'', ''London, 98 street'', ''+4440114434'', ''merchant6@email.com'', 1</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaMerchant</Table><Fields>MerchantID, MerchantName, MerchantAddress, MerchantPhone, MerchantEmail, MerchantActiveStatus</Fields><Values>SYS_GUID(), ''Merchant 7'', ''London, 89 street'', ''+4474457517'', ''merchant7@email.com'', 1</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaMerchant</Table><Fields>MerchantID, MerchantName, MerchantAddress, MerchantPhone, MerchantEmail, MerchantActiveStatus</Fields><Values>SYS_GUID(), ''Merchant 8'', ''London, 39 street'', ''+4434221428'', ''merchant8@email.com'', 1</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaMerchant</Table><Fields>MerchantID, MerchantName, MerchantAddress, MerchantPhone, MerchantEmail, MerchantActiveStatus</Fields><Values>SYS_GUID(), ''Merchant 9'', ''London, 67 street'', ''+4428407422'', ''merchant9@email.com'', 1</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaMerchant</Table><Fields>MerchantID, MerchantName, MerchantAddress, MerchantPhone, MerchantEmail, MerchantActiveStatus</Fields><Values>SYS_GUID(), ''Merchant 10'', ''London, 55 street'', ''+4451920644'', ''merchant10@email.com'', 0</Values></Request>'),  Response);
END;
COMMIT;
SELECT * FROM CINEMAMERCHANT;

-- Cinema
DECLARE
    RESPONSE CLOB;
BEGIN
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>Cinema</Table><Fields>CinemaID, MerchantID, CinemaName, CinemaAddress, CinemaPhone, CinemaEmail, CinemaActiveStatus</Fields><Values>SYS_GUID(), ''F0C8CC6FBBDA459F8FF56AF2050FC675'', ''Cinema #1'', ''London, 25 street'', ''+4491474825'', ''cinema1@email.com'', 1</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>Cinema</Table><Fields>CinemaID, MerchantID, CinemaName, CinemaAddress, CinemaPhone, CinemaEmail, CinemaActiveStatus</Fields><Values>SYS_GUID(), ''E78BACCC14EB4710BC3B71C9C1636834'', ''Cinema #2'', ''London, 58 street'', ''+4414294061'', ''cinema2@email.com'', 0</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>Cinema</Table><Fields>CinemaID, MerchantID, CinemaName, CinemaAddress, CinemaPhone, CinemaEmail, CinemaActiveStatus</Fields><Values>SYS_GUID(), ''61323A097EFA4F92903339A8CAA048FF'', ''Cinema #3'', ''London, 81 street'', ''+4481268203'', ''cinema3@email.com'', 1</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>Cinema</Table><Fields>CinemaID, MerchantID, CinemaName, CinemaAddress, CinemaPhone, CinemaEmail, CinemaActiveStatus</Fields><Values>SYS_GUID(), ''1AA6D2FA13B04E509729386A6B2E8409'', ''Cinema #4'', ''London, 90 street'', ''+4495244060'', ''cinema4@email.com'', 0</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>Cinema</Table><Fields>CinemaID, MerchantID, CinemaName, CinemaAddress, CinemaPhone, CinemaEmail, CinemaActiveStatus</Fields><Values>SYS_GUID(), ''21D70DBB42CF4B3C9D98E4DE6AA52DC0'', ''Cinema #5'', ''London, 4 street'', ''+4420585057'', ''cinema5@email.com'', 1</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>Cinema</Table><Fields>CinemaID, MerchantID, CinemaName, CinemaAddress, CinemaPhone, CinemaEmail, CinemaActiveStatus</Fields><Values>SYS_GUID(), ''D169547C1A4D487A86D0510AB9FC1345'', ''Cinema #6'', ''London, 7 street'', ''+4466083638'', ''cinema6@email.com'', 0</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>Cinema</Table><Fields>CinemaID, MerchantID, CinemaName, CinemaAddress, CinemaPhone, CinemaEmail, CinemaActiveStatus</Fields><Values>SYS_GUID(), ''37EC19345DA14A5C86ECD0EB2B147037'', ''Cinema #7'', ''London, 31 street'', ''+4441254524'', ''cinema7@email.com'', 0</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>Cinema</Table><Fields>CinemaID, MerchantID, CinemaName, CinemaAddress, CinemaPhone, CinemaEmail, CinemaActiveStatus</Fields><Values>SYS_GUID(), ''79D655ECB1DC4F1D867424B2951F49A5'', ''Cinema #8'', ''London, 81 street'', ''+4424991859'', ''cinema8@email.com'', 0</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>Cinema</Table><Fields>CinemaID, MerchantID, CinemaName, CinemaAddress, CinemaPhone, CinemaEmail, CinemaActiveStatus</Fields><Values>SYS_GUID(), ''914E348C244F4CDCA415B378538E1EA1'', ''Cinema #9'', ''London, 15 street'', ''+4465954050'', ''cinema9@email.com'', 1</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>Cinema</Table><Fields>CinemaID, MerchantID, CinemaName, CinemaAddress, CinemaPhone, CinemaEmail, CinemaActiveStatus</Fields><Values>SYS_GUID(), ''3CB95D53DE8849A88447F8470F84E795'', ''Cinema #10'', ''London, 48 street'', ''+4441843925'', ''cinema10@email.com'', 0</Values></Request>'),  Response);
END;
COMMIT;
SELECT * FROM CINEMA;

-- CinemaTerminal
DECLARE
    RESPONSE CLOB;
BEGIN
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaTerminal</Table><Fields>TerminalID, CinemaID, TerminalDescription</Fields><Values>SYS_GUID(), ''C751EE36430840C997754D58D2B98EB9'', ''This is terminal #1''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaTerminal</Table><Fields>TerminalID, CinemaID, TerminalDescription</Fields><Values>SYS_GUID(), ''20E4EE9D7347406BB232316930EAB41C'', ''This is terminal #2''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaTerminal</Table><Fields>TerminalID, CinemaID, TerminalDescription</Fields><Values>SYS_GUID(), ''B115F5F7694C4E969ACB8741E353A7E0'', ''This is terminal #3''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaTerminal</Table><Fields>TerminalID, CinemaID, TerminalDescription</Fields><Values>SYS_GUID(), ''1DC4796E3D8D4B63B5B9A782E708BA6A'', ''This is terminal #4''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaTerminal</Table><Fields>TerminalID, CinemaID, TerminalDescription</Fields><Values>SYS_GUID(), ''F73F830680A0415787B333AD0793BE67'', ''This is terminal #5''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaTerminal</Table><Fields>TerminalID, CinemaID, TerminalDescription</Fields><Values>SYS_GUID(), ''0FD5E2776FE34433BD6605396744E054'', ''This is terminal #6''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaTerminal</Table><Fields>TerminalID, CinemaID, TerminalDescription</Fields><Values>SYS_GUID(), ''7AB4722036D54CC48698DF185B225040'', ''This is terminal #7''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaTerminal</Table><Fields>TerminalID, CinemaID, TerminalDescription</Fields><Values>SYS_GUID(), ''523443ED45724E4CAA08290149D635F5'', ''This is terminal #8''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaTerminal</Table><Fields>TerminalID, CinemaID, TerminalDescription</Fields><Values>SYS_GUID(), ''C9793FD700D54F96B32DAF5C9C0DC6BD'', ''This is terminal #9''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaTerminal</Table><Fields>TerminalID, CinemaID, TerminalDescription</Fields><Values>SYS_GUID(), ''322EF8A9CEDD46B2985EB449405E088D'', ''This is terminal #10''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaTerminal</Table><Fields>TerminalID, CinemaID, TerminalDescription</Fields><Values>SYS_GUID(), ''B115F5F7694C4E969ACB8741E353A7E0'', ''This is terminal #11''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaTerminal</Table><Fields>TerminalID, CinemaID, TerminalDescription</Fields><Values>SYS_GUID(), ''322EF8A9CEDD46B2985EB449405E088D'', ''This is terminal #12''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaTerminal</Table><Fields>TerminalID, CinemaID, TerminalDescription</Fields><Values>SYS_GUID(), ''7AB4722036D54CC48698DF185B225040'', ''This is terminal #13''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaTerminal</Table><Fields>TerminalID, CinemaID, TerminalDescription</Fields><Values>SYS_GUID(), ''7AB4722036D54CC48698DF185B225040'', ''This is terminal #14''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaTerminal</Table><Fields>TerminalID, CinemaID, TerminalDescription</Fields><Values>SYS_GUID(), ''322EF8A9CEDD46B2985EB449405E088D'', ''This is terminal #15''</Values></Request>'),  Response);
END;
COMMIT;
SELECT * FROM CINEMATERMINAL;

-- CinemaHall
DECLARE
    RESPONSE CLOB;
BEGIN
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHall</Table><Fields>HallID, CinemaID, HallName, HallDescription, HallCapacity</Fields><Values>SYS_GUID(), ''C751EE36430840C997754D58D2B98EB9'', ''Hall #1'', ''This is hall #1'', 230</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHall</Table><Fields>HallID, CinemaID, HallName, HallDescription, HallCapacity</Fields><Values>SYS_GUID(), ''20E4EE9D7347406BB232316930EAB41C'', ''Hall #2'', ''This is hall #2'', 200</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHall</Table><Fields>HallID, CinemaID, HallName, HallDescription, HallCapacity</Fields><Values>SYS_GUID(), ''B115F5F7694C4E969ACB8741E353A7E0'', ''Hall #3'', ''This is hall #3'', 210</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHall</Table><Fields>HallID, CinemaID, HallName, HallDescription, HallCapacity</Fields><Values>SYS_GUID(), ''1DC4796E3D8D4B63B5B9A782E708BA6A'', ''Hall #4'', ''This is hall #4'', 240</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHall</Table><Fields>HallID, CinemaID, HallName, HallDescription, HallCapacity</Fields><Values>SYS_GUID(), ''F73F830680A0415787B333AD0793BE67'', ''Hall #5'', ''This is hall #5'', 240</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHall</Table><Fields>HallID, CinemaID, HallName, HallDescription, HallCapacity</Fields><Values>SYS_GUID(), ''0FD5E2776FE34433BD6605396744E054'', ''Hall #6'', ''This is hall #6'', 280</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHall</Table><Fields>HallID, CinemaID, HallName, HallDescription, HallCapacity</Fields><Values>SYS_GUID(), ''7AB4722036D54CC48698DF185B225040'', ''Hall #7'', ''This is hall #7'', 260</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHall</Table><Fields>HallID, CinemaID, HallName, HallDescription, HallCapacity</Fields><Values>SYS_GUID(), ''523443ED45724E4CAA08290149D635F5'', ''Hall #8'', ''This is hall #8'', 270</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHall</Table><Fields>HallID, CinemaID, HallName, HallDescription, HallCapacity</Fields><Values>SYS_GUID(), ''C9793FD700D54F96B32DAF5C9C0DC6BD'', ''Hall #9'', ''This is hall #9'', 210</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHall</Table><Fields>HallID, CinemaID, HallName, HallDescription, HallCapacity</Fields><Values>SYS_GUID(), ''322EF8A9CEDD46B2985EB449405E088D'', ''Hall #10'', ''This is hall #10'', 270</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHall</Table><Fields>HallID, CinemaID, HallName, HallDescription, HallCapacity</Fields><Values>SYS_GUID(), ''F73F830680A0415787B333AD0793BE67'', ''Hall #11'', ''This is hall #11'', 240</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHall</Table><Fields>HallID, CinemaID, HallName, HallDescription, HallCapacity</Fields><Values>SYS_GUID(), ''7AB4722036D54CC48698DF185B225040'', ''Hall #12'', ''This is hall #12'', 280</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHall</Table><Fields>HallID, CinemaID, HallName, HallDescription, HallCapacity</Fields><Values>SYS_GUID(), ''0FD5E2776FE34433BD6605396744E054'', ''Hall #13'', ''This is hall #13'', 200</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHall</Table><Fields>HallID, CinemaID, HallName, HallDescription, HallCapacity</Fields><Values>SYS_GUID(), ''322EF8A9CEDD46B2985EB449405E088D'', ''Hall #14'', ''This is hall #14'', 240</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHall</Table><Fields>HallID, CinemaID, HallName, HallDescription, HallCapacity</Fields><Values>SYS_GUID(), ''C751EE36430840C997754D58D2B98EB9'', ''Hall #15'', ''This is hall #15'', 220</Values></Request>'),  Response);
END;
COMMIT;
SELECT * FROM CINEMAHALL;

-- Cinema HallSeat
-- See InsertCinemaHallSeats.sql script
SELECT * FROM CINEMAHALLSEAT;

-- CinemaHallSector
DECLARE
    RESPONSE CLOB;
BEGIN
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHallSector</Table><Fields>HallSectorID, HallID, FirstSeatID, LastSeatID, HallSectorName, HallSectorMultiplier</Fields><Values>SYS_GUID(), ''89DE6A319D9C4634BBB8B469CCF5D9B6'', ''ADE88C10C96F4507AB2190D80D009E76'', ''2FFC132015A74D50BB9F37AD2994B0C6'', ''Hall sector #1'', 1.2</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHallSector</Table><Fields>HallSectorID, HallID, FirstSeatID, LastSeatID, HallSectorName, HallSectorMultiplier</Fields><Values>SYS_GUID(), ''AE4E24B084C846299216DC14E9F70E40'', ''A065859438FA4A4A8F5D25ADD159D56D'', ''FAE2B8AC27F048B9952A7ABB2D2D4992'', ''Hall sector #2'', 1.6</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHallSector</Table><Fields>HallSectorID, HallID, FirstSeatID, LastSeatID, HallSectorName, HallSectorMultiplier</Fields><Values>SYS_GUID(), ''FA48C2D337024ED3B82CAB512C7E96CD'', ''B8151D6CFD9B45CB9AC4BB7D8CA9E20B'', ''16BCBB9241F7471F8482F75C39DD6DC5'', ''Hall sector #3'', 1.5</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHallSector</Table><Fields>HallSectorID, HallID, FirstSeatID, LastSeatID, HallSectorName, HallSectorMultiplier</Fields><Values>SYS_GUID(), ''F4094BA6B6F840439770550066811CCE'', ''115238AE05C841F8A6B3B5C221403951'', ''7CC51184E64A4120A609D414B32365D5'', ''Hall sector #4'', 1.4</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHallSector</Table><Fields>HallSectorID, HallID, FirstSeatID, LastSeatID, HallSectorName, HallSectorMultiplier</Fields><Values>SYS_GUID(), ''C313F3DAF2A345419DD1CEB8E9C6A211'', ''2955ADB0385E43D48C237176E0EE92B8'', ''00AD8BA65E9B4C2397B965B4F3645450'', ''Hall sector #5'', 1.7</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHallSector</Table><Fields>HallSectorID, HallID, FirstSeatID, LastSeatID, HallSectorName, HallSectorMultiplier</Fields><Values>SYS_GUID(), ''382D275917054049BA3BEA3D6872FAA9'', ''454C36172A1A4C53B311C7ECAE992DB2'', ''D342FF49925F468C8749EE296E9C04D2'', ''Hall sector #6'', 0.8</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHallSector</Table><Fields>HallSectorID, HallID, FirstSeatID, LastSeatID, HallSectorName, HallSectorMultiplier</Fields><Values>SYS_GUID(), ''B3AA33E23897446DBA34B42E54CE14A4'', ''43749BACEB014C2B9EA3A2D46B5C158D'', ''237ED36346B9417D976380B2BA741DA2'', ''Hall sector #7'', 1.9</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHallSector</Table><Fields>HallSectorID, HallID, FirstSeatID, LastSeatID, HallSectorName, HallSectorMultiplier</Fields><Values>SYS_GUID(), ''028055F3CD4649AEBCB06244357AA596'', ''DD09926B4411401CB66F11CE222F3CD8'', ''0CFF4C5E6368434889CC14516E8A7274'', ''Hall sector #8'', 1.7</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHallSector</Table><Fields>HallSectorID, HallID, FirstSeatID, LastSeatID, HallSectorName, HallSectorMultiplier</Fields><Values>SYS_GUID(), ''E3ADF02C019E45888D11FC6B8E109297'', ''7532065F0FD041E39B41522B8174C7E1'', ''48E1E2E5252349A7979E171B7FE00E12'', ''Hall sector #9'', 0.6</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHallSector</Table><Fields>HallSectorID, HallID, FirstSeatID, LastSeatID, HallSectorName, HallSectorMultiplier</Fields><Values>SYS_GUID(), ''6B0FBC64591047DDBB835F64D16EB134'', ''4244854AD187474F96214ABA1544B540'', ''BC94189988644FA892912A56B3A59693'', ''Hall sector #10'', 1</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHallSector</Table><Fields>HallSectorID, HallID, FirstSeatID, LastSeatID, HallSectorName, HallSectorMultiplier</Fields><Values>SYS_GUID(), ''833EB296DF4F41048A7F8E8744C8ABC4'', ''0E4D4FA50241461F8C12BBCEEED01625'', ''FF67892E7606470B8826C51925C732BF'', ''Hall sector #11'', 1.9</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHallSector</Table><Fields>HallSectorID, HallID, FirstSeatID, LastSeatID, HallSectorName, HallSectorMultiplier</Fields><Values>SYS_GUID(), ''A5C0B7F042D7490B8C4ADB5823FD1F12'', ''BDB476C65BEB41B186ED94B18F188B1F'', ''652B0A1311A8453C80A0753048849811'', ''Hall sector #12'', 0.7</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHallSector</Table><Fields>HallSectorID, HallID, FirstSeatID, LastSeatID, HallSectorName, HallSectorMultiplier</Fields><Values>SYS_GUID(), ''288E5F6503494587BE6A372A954D70A7'', ''56F297CE283E4828A6296DAE8F8985A7'', ''EC8E91E69AAE4042A903415CC2C5CF30'', ''Hall sector #13'', 1.5</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHallSector</Table><Fields>HallSectorID, HallID, FirstSeatID, LastSeatID, HallSectorName, HallSectorMultiplier</Fields><Values>SYS_GUID(), ''FF6375B85B494497BFEA16EDC42184FB'', ''446FE92DEDFA4556995B64675A784B9E'', ''42B67CD565974F7AB9CF0532CED55693'', ''Hall sector #14'', 1.1</Values></Request>'),  Response);
TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>CinemaHallSector</Table><Fields>HallSectorID, HallID, FirstSeatID, LastSeatID, HallSectorName, HallSectorMultiplier</Fields><Values>SYS_GUID(), ''B24D7149F94349EEAFB443EC439695B2'', ''0E48D99210A042BB8201925311A955F2'', ''C66652EDD47B48E4A3E2F52C85C39E7D'', ''Hall sector #15'', 1.7</Values></Request>'),  Response);
END;
COMMIT;
SELECT * FROM CINEMAHALLSECTOR;

-- MovieAgeCategory
DECLARE
    RESPONSE CLOB;
BEGIN
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieAgeCategory</Table><Fields>AgeCategoryID, AgeCategoryName</Fields><Values>SYS_GUID(), ''0+''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieAgeCategory</Table><Fields>AgeCategoryID, AgeCategoryName</Fields><Values>SYS_GUID(), ''6+''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieAgeCategory</Table><Fields>AgeCategoryID, AgeCategoryName</Fields><Values>SYS_GUID(), ''12+''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieAgeCategory</Table><Fields>AgeCategoryID, AgeCategoryName</Fields><Values>SYS_GUID(), ''16+''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieAgeCategory</Table><Fields>AgeCategoryID, AgeCategoryName</Fields><Values>SYS_GUID(), ''18+''</Values></Request>'),  Response);
END;
COMMIT;
SELECT * FROM MOVIEAGECATEGORY;

-- MovieDistributionCompany
DECLARE
    RESPONSE CLOB;
BEGIN
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieDistributionCompany</Table><Fields>DistributionCompanyID, DistributionCompanyName</Fields><Values>SYS_GUID(), ''Distribution Company 1''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieDistributionCompany</Table><Fields>DistributionCompanyID, DistributionCompanyName</Fields><Values>SYS_GUID(), ''Distribution Company 2''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieDistributionCompany</Table><Fields>DistributionCompanyID, DistributionCompanyName</Fields><Values>SYS_GUID(), ''Distribution Company 3''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieDistributionCompany</Table><Fields>DistributionCompanyID, DistributionCompanyName</Fields><Values>SYS_GUID(), ''Distribution Company 4''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieDistributionCompany</Table><Fields>DistributionCompanyID, DistributionCompanyName</Fields><Values>SYS_GUID(), ''Distribution Company 5''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieDistributionCompany</Table><Fields>DistributionCompanyID, DistributionCompanyName</Fields><Values>SYS_GUID(), ''Distribution Company 6''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieDistributionCompany</Table><Fields>DistributionCompanyID, DistributionCompanyName</Fields><Values>SYS_GUID(), ''Distribution Company 7''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieDistributionCompany</Table><Fields>DistributionCompanyID, DistributionCompanyName</Fields><Values>SYS_GUID(), ''Distribution Company 8''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieDistributionCompany</Table><Fields>DistributionCompanyID, DistributionCompanyName</Fields><Values>SYS_GUID(), ''Distribution Company 9''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieDistributionCompany</Table><Fields>DistributionCompanyID, DistributionCompanyName</Fields><Values>SYS_GUID(), ''Distribution Company 10''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieDistributionCompany</Table><Fields>DistributionCompanyID, DistributionCompanyName</Fields><Values>SYS_GUID(), ''Distribution Company 11''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieDistributionCompany</Table><Fields>DistributionCompanyID, DistributionCompanyName</Fields><Values>SYS_GUID(), ''Distribution Company 12''</Values></Request>'),  Response);
END;
COMMIT;
SELECT * FROM MOVIEDISTRIBUTIONCOMPANY;

-- Movie
-- See InsertMovies.sql script
SELECT * FROM MOVIE;

-- MovieSessionType
DECLARE
    RESPONSE CLOB;
BEGIN
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieSessionType</Table><Fields>SessionTypeID, SessionTypeName, SessionTypeMultiplier</Fields><Values>SYS_GUID(), ''Session Type #1'', 1.0</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieSessionType</Table><Fields>SessionTypeID, SessionTypeName, SessionTypeMultiplier</Fields><Values>SYS_GUID(), ''Session Type #2'', 1.2</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieSessionType</Table><Fields>SessionTypeID, SessionTypeName, SessionTypeMultiplier</Fields><Values>SYS_GUID(), ''Session Type #3'', 1.5</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieSessionType</Table><Fields>SessionTypeID, SessionTypeName, SessionTypeMultiplier</Fields><Values>SYS_GUID(), ''Session Type #5'', 1.8</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>MovieSessionType</Table><Fields>SessionTypeID, SessionTypeName, SessionTypeMultiplier</Fields><Values>SYS_GUID(), ''Session Type #6'', 2.0</Values></Request>'),  Response);
END;
COMMIT;
SELECT * FROM MOVIESESSIONTYPE;

-- MovieSession
-- See InsertMovieSession.sql script
SELECT * FROM MOVIESESSION;

-- TicketPrice
-- See InsertTicketPrice.sql script
SELECT * FROM TICKETPRICE;

-- TicketStatus
DECLARE
    RESPONSE CLOB;
BEGIN
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>TicketStatus</Table><Fields>TicketStatusID, TicketStatusName</Fields><Values>SYS_GUID(), ''Reserved''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>TicketStatus</Table><Fields>TicketStatusID, TicketStatusName</Fields><Values>SYS_GUID(), ''Bought''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>TicketStatus</Table><Fields>TicketStatusID, TicketStatusName</Fields><Values>SYS_GUID(), ''New''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>TicketStatus</Table><Fields>TicketStatusID, TicketStatusName</Fields><Values>SYS_GUID(), ''Returned''</Values></Request>'),  Response);
END;
SELECT * FROM TICKETSTATUS;

-- TicketOperation
DECLARE
    RESPONSE CLOB;
BEGIN
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>TicketOperation</Table><Fields>OperationID, OperationName</Fields><Values>SYS_GUID(), ''Reservation''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>TicketOperation</Table><Fields>OperationID, OperationName</Fields><Values>SYS_GUID(), ''Purchase''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>TicketOperation</Table><Fields>OperationID, OperationName</Fields><Values>SYS_GUID(), ''Refund''</Values></Request>'),  Response);
END;
SELECT * FROM TICKETOPERATION;

-- Ticket
-- See InsertTicket.sql script
SELECT * FROM TICKET;

-- TicketTransaction
-- See InsertTicketTransaction.sql script
SELECT * FROM TICKETTRANSACTION;

-- LoyaltyCardStatus
DECLARE
    RESPONSE CLOB;
BEGIN
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>LoyaltyCardStatus</Table><Fields>CardStatusID, CardStatus</Fields><Values>SYS_GUID(), ''Basic''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>LoyaltyCardStatus</Table><Fields>CardStatusID, CardStatus</Fields><Values>SYS_GUID(), ''Premium''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>LoyaltyCardStatus</Table><Fields>CardStatusID, CardStatus</Fields><Values>SYS_GUID(), ''VIP''</Values></Request>'),  Response);
    TrafficCop(XMLTYPE('<Request><RequestType>INSERT</RequestType><Table>LoyaltyCardStatus</Table><Fields>CardStatusID, CardStatus</Fields><Values>SYS_GUID(), ''Employee''</Values></Request>'),  Response);
END;
SELECT * FROM LOYALTYCARDSTATUS;

-- LoyaltyCard
-- See InsertLoyaltyCard.sql
SELECT * FROM LOYALTYCARD;

-- LoyaltyCustomer
-- See InsertLoyaltyCustomer.sql
SELECT * FROM LOYALTYCUSTOMER;

-- LoyaltyCustomerCard
-- See InsertLoyaltyCustomerCard.sql script
SELECT * FROM LOYALTYCUSTOMERCARD;
