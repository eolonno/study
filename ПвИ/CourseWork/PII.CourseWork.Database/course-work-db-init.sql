USE [master]
GO
CREATE DATABASE [course-work-db]
GO
USE [course-work-db]

CREATE TABLE [dbo].[Colors] (
    [Id]   INT           IDENTITY (1, 1) NOT NULL,
    [Name] NVARCHAR (25) NOT NULL,
    PRIMARY KEY CLUSTERED ([Id] ASC)
);

CREATE TABLE [dbo].[Brands] (
    [Id]   INT           IDENTITY (1, 1) NOT NULL,
    [Name] NVARCHAR (25) NOT NULL,
    PRIMARY KEY CLUSTERED ([Id] ASC)
);

CREATE TABLE [dbo].[Cars] (
    [Id]              INT           IDENTITY (1, 1) NOT NULL,
    [Name]            NVARCHAR (50) NOT NULL,
    [BrandId]         INT           NOT NULL,
    [ColorId]         INT           NOT NULL,
    [DailyPrice]      DECIMAL (18)  NOT NULL,
    [ModelYear]       SMALLINT      NOT NULL,
    [Description]     NVARCHAR (50) NULL,
    PRIMARY KEY CLUSTERED ([Id] ASC),
    CONSTRAINT [FK_Cars_Brands] FOREIGN KEY ([BrandId]) REFERENCES [dbo].[Brands] ([Id]),
    CONSTRAINT [FK_Cars_Colors] FOREIGN KEY ([ColorId]) REFERENCES [dbo].[Colors] ([Id])
);

CREATE TABLE [dbo].[Users] (
    [Id]           INT             IDENTITY (1, 1) NOT NULL,
    [FirstName]    NVARCHAR (50)   NOT NULL,
    [LastName]     NVARCHAR (50)   NOT NULL,
    [Email]        NVARCHAR (50)   NOT NULL,
    [PasswordHash] VARBINARY (500) NOT NULL,
    [PasswordSalt] VARBINARY (500) NOT NULL,
    [Status]       BIT             NOT NULL,
    PRIMARY KEY CLUSTERED ([Id] ASC)
);

CREATE TABLE [dbo].[Customers] (
    [Id]          INT           IDENTITY (1, 1) NOT NULL,
    [UserId]      INT           NOT NULL,
    [CompanyName] NVARCHAR (50) NULL,
    PRIMARY KEY CLUSTERED ([Id] ASC),
    CONSTRAINT [FK_Customers_Users] FOREIGN KEY ([UserId]) REFERENCES [dbo].[Users] ([Id])
);

CREATE TABLE [dbo].[Rentals] (
    [Id]            INT      IDENTITY (1, 1) NOT NULL,
    [CarId]         INT      NOT NULL,
    [CustomerId]    INT      NOT NULL,
    [RentStartDate] DATETIME NOT NULL,
    [RentEndDate]   DATETIME NOT NULL,
    [ReturnDate]    DATETIME NULL,
    PRIMARY KEY CLUSTERED ([Id] ASC),
    CONSTRAINT [FK_Rentals_Customers] FOREIGN KEY ([CustomerId]) REFERENCES [dbo].[Customers] ([Id]),
    CONSTRAINT [FK_Rentals_Cars] FOREIGN KEY ([CarId]) REFERENCES [dbo].[Cars] ([Id])
);

CREATE TABLE [dbo].[CarImages] (
    [Id]        INT            NOT NULL IDENTITY,
    [CarId]     INT            NOT NULL,
    [ImagePath] NVARCHAR (MAX) NOT NULL,
    [Date]      DATETIME       NOT NULL,
    PRIMARY KEY CLUSTERED ([Id] ASC),
    CONSTRAINT [FK_CarImages_Cars] FOREIGN KEY ([CarId]) REFERENCES [dbo].[Cars] ([Id])
);

CREATE TABLE [dbo].[OperationClaims] (
    [Id]   INT           IDENTITY (1, 1) NOT NULL,
    [Name] VARCHAR (250) NOT NULL,
    PRIMARY KEY CLUSTERED ([Id] ASC)
);

CREATE TABLE [dbo].[UserOperationClaims] (
    [Id]               INT IDENTITY (1, 1) NOT NULL,
    [UserId]           INT NOT NULL,
    [OperationClaimId] INT NOT NULL,
    PRIMARY KEY CLUSTERED ([Id] ASC),
    CONSTRAINT [FK_UserOperationClaims_Users] FOREIGN KEY ([UserId]) REFERENCES [dbo].[Users] ([Id]),
    CONSTRAINT [FK_UserOperationClaims_OperationClaims] FOREIGN KEY ([OperationClaimId]) REFERENCES [dbo].[OperationClaims] ([Id])
);

CREATE TABLE [dbo].[CreditCards] (
    [Id]          INT            IDENTITY (1, 1) NOT NULL,
    [CustomerId]  INT            NOT NULL,
    [NameSurname] NVARCHAR (100) NOT NULL,
    [CardNumber]  NVARCHAR (25)  NOT NULL,
    [ExpMonth]    TINYINT        NOT NULL,
    [ExpYear]     TINYINT        NOT NULL,
    [Cvc]         NVARCHAR (3)   NOT NULL,
    [CardType]    NVARCHAR (20)  NOT NULL,
    PRIMARY KEY CLUSTERED ([Id] ASC),
    CONSTRAINT [FK_CreditCards_Customers] FOREIGN KEY ([CustomerId]) REFERENCES [dbo].[Customers] ([Id])
);

-- Rentals
ALTER TABLE [dbo].[Rentals] DROP CONSTRAINT [FK_Rentals_Customers]
GO

ALTER TABLE [dbo].[Rentals] DROP COLUMN [CustomerId]
GO

ALTER TABLE [dbo].[Rentals] ADD [UserId] INT NOT NULL FOREIGN KEY REFERENCES [dbo].[Users]([Id])

ALTER TABLE [dbo].[Rentals] ADD [IsCanceled] BIT NOT NULL DEFAULT 0
GO

-- Credit Card
ALTER TABLE [dbo].[CreditCards] DROP CONSTRAINT [FK_CreditCards_Customers]
GO

ALTER TABLE [dbo].[CreditCards] DROP COLUMN [CustomerId]
GO

ALTER TABLE [dbo].[CreditCards] ADD [UserId] INT NOT NULL FOREIGN KEY REFERENCES [dbo].[Users]([Id])
GO
-- User

ALTER TABLE [dbo].[Users] ADD [IsBanned] BIT NOT NULL DEFAULT 0
GO
-- Insert Claims


INSERT INTO [dbo].[OperationClaims] ([Name]) VALUES
('admin'),
('moderator'),
('user'),
('rental.get'),
('rental.add'),
('rental.update'),
('rental.delete'),
('customer.get'),
('customer.add'),
('customer.update'),
('customer.delete'),
('carimage.delete'),
('carimage.update'),
('brand.add'),
('brand.update'),
('brand.delete'),
('user.get'),
('user.delete'),
('user.update')
GO

