/*
----------------------------------
- Create your migration scripts here
----------------------------------
*/

DROP TABLE IF EXISTS subscriptions;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS orders;

CREATE TABLE users
(
    id               VARCHAR not null PRIMARY KEY,
    SubscriptionId   INTEGER,
    FOREIGN KEY (SubscriptionId) REFERENCES subscriptions(subscriptionId)
);

CREATE TABLE subscriptions
(
    subscriptionId       INTEGER  not null primary key autoincrement,
    subscriptionType     VARCHAR(255) NOT NULL CHECK (subscriptionType IN ('Individual User', 'Small Businesses', 'Government & Large Organisations')),
    subscriptionPlan     VARCHAR(255) NOT NULL,
    hours                INTEGER NOT NULL,
    range                INTEGER NOT NULL,
    intensity            VARCHAR(255) NOT NULL,
    extraInformation     VARCHAR(255),
    requestInformation   VARCHAR(255),
    subscriptionSupport  VARCHAR(255) NOT NULL,
    price                DECIMAL(10, 2) NOT NULL
);

CREATE TABLE orders
(
    orderId      INTEGER  not null primary key autoincrement,
    latitude     DOUBLE   NOT NULL,
    longitude    DOUBLE   NOT NULL,
    intensity    VARCHAR(255) NOT NULL,
    startingtime DATETIME NOT NULL,
    userid       VARCHAR  NOT NULL,
    FOREIGN KEY (userid) REFERENCES users(id)
);

/* Individual User Subscriptions */
INSERT INTO subscriptions (subscriptionType, subscriptionPlan, hours, range, intensity, extraInformation, requestInformation, subscriptionSupport, price)
VALUES (
           'Individual User',
           'Basic Plan',
           30,
           50,
           'Low',
           'Suitable for personal use',
           'Request light for small locations',
           'Basic Subscription',
           500.00);

INSERT INTO subscriptions (subscriptionType, subscriptionPlan, hours, range, intensity, extraInformation, requestInformation, subscriptionSupport, price)
VALUES (
           'Individual User',
           'Standard Plan',
           100,
           100,
           'Medium',
           'Adjustable intensity.',
           'Accept/Refuse light requests sent by others.',
           'Premium Support',
           1500.00);

INSERT INTO subscriptions (subscriptionType, subscriptionPlan, hours, range, intensity, extraInformation, requestInformation, subscriptionSupport, price)
VALUES (
           'Individual User',
           'Premium Plan',
           -1,
           150,
           'Customized scheduling and intensity control.',
           'Adjustable intensity.',
           'Full control over light requests, including large spaces.',
           '24/24 Support',
           3000.00);

/* Small Businesses Subscriptions */
INSERT INTO subscriptions (subscriptionType, subscriptionPlan, hours, range, intensity, extraInformation, requestInformation, subscriptionSupport, price)
VALUES (
           'Small Businesses',
           'Starter Plan',
           150,
           50,
           'Medium',
           'Adjustable intensity.',
           'Automated scheduling.',
           'Basic Subscription',
           5000.00);

INSERT INTO subscriptions (subscriptionType, subscriptionPlan, hours, range, intensity, extraInformation, requestInformation, subscriptionSupport, price)
VALUES (
           'Small Businesses',
           'Pro Plan',
           400,
           100,
           'High',
           'Adjustable intensity.',
           'Advanced scheduling and multi-location management.',
           'Premium Support',
           15000.00);

INSERT INTO subscriptions (subscriptionType, subscriptionPlan, hours, range, intensity, extraInformation, requestInformation, subscriptionSupport, price)
VALUES (
           'Small Businesses',
           'Enterprise Plan',
           -1,
           500,
           'Ultra-High',
           'Full control over range and intensity for large industrial operations.',
           'Full control over light requests, including large spaces.',
           '24/24 Support',
           30000.00);

/* Government & Large Organisations Subscriptions */
INSERT INTO subscriptions (subscriptionType, subscriptionPlan, hours, range, intensity, extraInformation, requestInformation, subscriptionSupport, price)
VALUES (
           'Government & Large Organisations',
           'Basic Plan',
           400,
           750,
           'Medium',
           'Basic reporting and control over brightness and range.',
           'Suitable for small-scale government projects or public safety initiatives.',
           'Basic Subscription',
           50000.00);

INSERT INTO subscriptions (subscriptionType, subscriptionPlan, hours, range, intensity, extraInformation, requestInformation, subscriptionSupport, price)
VALUES (
           'Government & Large Organisations',
           'Plus Plan',
           500,
           1000,
           'High',
           'Advanced scheduling and multi-location management.',
           'Suitable for larger operations.',
           'Premium Support',
           150000.00);

INSERT INTO subscriptions (subscriptionType, subscriptionPlan, hours, range, intensity, extraInformation, requestInformation, subscriptionSupport, price)
VALUES (
           'Government & Large Organisations',
           'Unlimited Plan',
           -1,
           2000,
           'Ultra-High',
           'Full control over range and intensity for large industrial operations.',
           'Full control over light requests, including large spaces.',
           '24/24 Support',
           300000.00);
