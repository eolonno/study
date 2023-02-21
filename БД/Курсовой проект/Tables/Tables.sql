/* DROP ALL TABLES

DROP TABLE LoyaltyCustomerCard;
DROP TABLE LoyaltyCustomer;
DROP TABLE LoyaltyCard;
DROP TABLE LoyaltyCardStatus;
DROP TABLE TicketTransaction;
DROP TABLE Ticket;
DROP TABLE TicketOperation;
DROP TABLE TicketStatus;
DROP TABLE TicketPrice;
DROP TABLE MovieSession;
DROP TABLE MovieSessionType;
DROP TABLE Movie;
DROP TABLE MovieDistributionCompany;
DROP TABLE MovieAgeCategory;
DROP TABLE CinemaHallSector;
DROP TABLE CinemaHallSeat;
DROP TABLE CinemaHall;
DROP TABLE CinemaTerminal;
DROP TABLE Cinema;
DROP TABLE CinemaMerchant;
 */

-- CINEMA TABLES

CREATE TABLE CinemaMerchant (
    MerchantID RAW(32) PRIMARY KEY,
    MerchantName NVARCHAR2(128),
    MerchantAddress NVARCHAR2(256),
    MerchantPhone NVARCHAR2(50),
    MerchantEmail NVARCHAR2(50),
    MerchantActiveStatus INT
);

CREATE TABLE Cinema (
    CinemaID RAW(32) PRIMARY KEY,
    MerchantID RAW(32),
    CinemaName NVARCHAR2(128),
    CinemaAddress NVARCHAR2(256),
    CinemaPhone NVARCHAR2(50),
    CinemaEmail NVARCHAR2(50),
    CinemaActiveStatus INT,
    CONSTRAINT FK_Cinema_Merchant FOREIGN KEY (MerchantID) REFERENCES CinemaMerchant(MerchantID)
);

CREATE TABLE CinemaTerminal (
    TerminalID RAW(32) PRIMARY KEY,
    CinemaID RAW(32),
    TerminalDescription NVARCHAR2(256),
    CONSTRAINT FK_CinemaTerminal_Cinema FOREIGN KEY (CinemaID) REFERENCES Cinema(CinemaID)
);

CREATE TABLE CinemaHall (
    HallID RAW(32) PRIMARY KEY,
    CinemaID RAW(32),
    HallName NVARCHAR2(128),
    HallDescription NVARCHAR2(256),
    HallCapacity INT,
    CONSTRAINT FK_CinemaHall_Cinema FOREIGN KEY (CinemaID) REFERENCES Cinema(CinemaID)
);

CREATE TABLE CinemaHallSeat(
    SeatID RAW(32) PRIMARY KEY,
    HallID RAW(32),
    RowNumber INT,
    SeatNumber INT,
    CONSTRAINT FK_HallSeat_CinemaHall FOREIGN KEY (HallID) REFERENCES CinemaHall(HallID)
);

CREATE TABLE CinemaHallSector (
    HallSectorID RAW(32) PRIMARY KEY,
    HallID RAW(32),
    FirstSeatID RAW(32),
    LastSeatID RAW(32),
    HallSectorName NVARCHAR2(128),
    HallSectorMultiplier DECIMAL(5, 2),
    CONSTRAINT FK_HallSector_CinemaHall FOREIGN KEY (HallID) REFERENCES CinemaHall(HallID),
    CONSTRAINT FK_HallSector_FirstSeat FOREIGN KEY (FirstSeatID) REFERENCES CinemaHallSeat(SeatID),
    CONSTRAINT FK_HallSector_LastSeat FOREIGN KEY (LastSeatID) REFERENCES CinemaHallSeat(SeatID)
);

-- MOVIE

CREATE TABLE MovieAgeCategory (
    AgeCategoryID RAW(32) PRIMARY KEY,
    AgeCategoryName NVARCHAR2(5)
);

CREATE TABLE MovieDistributionCompany (
    DistributionCompanyID RAW(32) PRIMARY KEY,
    DistributionCompanyName NVARCHAR2(256)
);

CREATE TABLE Movie (
    MovieID RAW(32) PRIMARY KEY,
    MovieLicense NVARCHAR2(25),
    DistributionCompanyID RAW(32),
    MovieName NVARCHAR2(256),
    MovieDuration INT,
    MovieStartDate DATE,
    MovieEndDate DATE,
    AgeCategoryID RAW(32),
    CONSTRAINT FK_Movie_AgeCategory FOREIGN KEY (AgeCategoryID) REFERENCES MovieAgeCategory(AgeCategoryID),
    CONSTRAINT FK_Movie_DistributionCompany FOREIGN KEY (DistributionCompanyID) REFERENCES MovieDistributionCompany(DistributionCompanyID)
);

-- SESSION TABLES

CREATE TABLE MovieSessionType (
    SessionTypeID RAW(32) PRIMARY KEY,
    SessionTypeName NVARCHAR2(128),
    SessionTypeMultiplier DECIMAL(5, 2)
);

CREATE TABLE MovieSession (
    MovieSessionID RAW(32) PRIMARY KEY,
    HallID RAW(32),
    MovieID RAW(32),
    SessionTypeID RAW(32),
    SessionDate DATE,
    SessionDuration INT,
    CONSTRAINT FK_Session_CinemaHall FOREIGN KEY (HallID) REFERENCES CinemaHall(HallID),
    CONSTRAINT FK_Session_SessionType FOREIGN KEY (SessionTypeID) REFERENCES MovieSessionType(SessionTypeID),
    CONSTRAINT FK_Session_Movie FOREIGN KEY (MovieID) REFERENCES Movie(MovieID)
);

-- TICKET TABLES

CREATE TABLE TicketPrice (
    TicketPriceID RAW(32) PRIMARY KEY,
    HallSectorID RAW(32),
    MovieSessionID RAW(32),
    TicketBasePrice NUMERIC(19, 4),
    CONSTRAINT FK_TicketPrice_HallSector FOREIGN KEY (HallSectorID) REFERENCES CinemaHallSector(HallSectorID),
    CONSTRAINT FK_TicketPrice_MovieSession FOREIGN KEY (MovieSessionID) REFERENCES MovieSession(MovieSessionID)
);

CREATE TABLE TicketStatus (
    TicketStatusID RAW(32) PRIMARY KEY,
    TicketStatusName NVARCHAR2(128)
);

CREATE TABLE TicketOperation (
    OperationID RAW(32) PRIMARY KEY,
    OperationName NVARCHAR2(128)
);

CREATE TABLE Ticket (
    TicketID RAW(32) PRIMARY KEY,
    TicketNumber NUMERIC(10, 0),
    Barcode NUMERIC(20, 0),
    SeatID RAW(32),
    MovieSessionID RAW(32),
    TicketStatusID RAW(32),
    CONSTRAINT FK_Ticket_Seat FOREIGN KEY (SeatID) REFERENCES CinemaHallSeat(SeatID),
    CONSTRAINT FK_Ticket_MovieSession FOREIGN KEY (MovieSessionID) REFERENCES MovieSession(MovieSessionID),
    CONSTRAINT FK_Ticket_TicketStatus FOREIGN KEY (TicketStatusID) REFERENCES TicketStatus(TicketStatusID)
);

CREATE TABLE TicketTransaction (
    TransactionID RAW(32) PRIMARY KEY,
    TransactionDate DATE,
    TicketID RAW(32),
    OperationID RAW(32),
    TerminalID RAW(32),
    CONSTRAINT FK_TicketTransaction_Ticket FOREIGN KEY (TicketID) REFERENCES Ticket(TicketID),
    CONSTRAINT FK_TicketTransaction_Operation FOREIGN KEY (OperationID) REFERENCES TicketOperation(OperationID),
    CONSTRAINT FK_TicketTransaction_Terminal FOREIGN KEY (TerminalID) REFERENCES CinemaTerminal(TerminalID)
);

ALTER TABLE TicketTransaction ADD (
    LoyaltyCardId RAW(32)
    );

ALTER TABLE TicketTransaction ADD
    CONSTRAINT FK_TicketTransaction_Card FOREIGN KEY (LoyaltyCardId) REFERENCES LoyaltyCard(CardID);

-- LOYALTY

CREATE TABLE LoyaltyCardStatus (
    CardStatusID RAW(32) PRIMARY KEY,
    CardStatus NVARCHAR2(128)
);

CREATE TABLE LoyaltyCard (
    CardID RAW(32) PRIMARY KEY,
    OriginalCardNumber NUMERIC(20, 0),
    CinemaID RAW(32),
    ActivateDate DATE,
    LastUsedDate DATE,
    ExpirationDate DATE,
    InitBalance NUMERIC(19, 4),
    CurrentBalance NUMERIC(19, 4),
    TotalBalance NUMERIC(19, 4),
    TotalRedeemBalance NUMERIC(19, 4),
    CardStatusID RAW(32),
    CONSTRAINT FK_LoyaltyCard_Cinema FOREIGN KEY (CinemaID) REFERENCES Cinema(CinemaID),
    CONSTRAINT FK_LoyaltyCard_CardStatus FOREIGN KEY (CardStatusID) REFERENCES LoyaltyCardStatus(CardStatusID)
);
/*
CREATE TABLE LoyaltyCustomer (
    CustomerID RAW(32) PRIMARY KEY,
    FirstName NVARCHAR2(128),
    LastName NVARCHAR2(128),
    MobilePhone NVARCHAR2(15),
    Email NVARCHAR2(128),
    Birthday DATE,
    Gender NUMBER(1, 0)
);*/

CREATE TABLE LoyaltyCustomer (
    CustomerID RAW(32) PRIMARY KEY,
    FirstName RAW(256),
    LastName RAW(256),
    MobilePhone RAW(128),
    Email RAW(256),
    Birthday RAW(128),
    Gender RAW(64)
);

CREATE TABLE LoyaltyCustomerCard (
    CardID RAW(32),
    CustomerID RAW(32),
    AddDate DATE,
    CONSTRAINT PK PRIMARY KEY (CardID, CustomerID),
    CONSTRAINT FK_CustomerCard_Card FOREIGN KEY (CardID) REFERENCES LoyaltyCard(CardID),
    CONSTRAINT FK_CustomerCard_Customer FOREIGN KEY (CustomerID) REFERENCES LoyaltyCustomer(CustomerID)
);