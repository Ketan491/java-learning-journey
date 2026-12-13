CREATE DATABASE Vehicle_db;

USE Vehicle_db;

CREATE TABLE Car_Chalan_Details (
    Brand VARCHAR(100),
    Vehicle_id INT PRIMARY KEY,
    Chassis_no BIGINT UNIQUE,
    No_of_Chalan INT NOT NULL,
    Chalan_category VARCHAR(100),
    Chalan_category_Amount INT NOT NULL,
    Total_amount INT NOT NULL,
    Vehicle_Owner VARCHAR(100),
    Vehicle_Owner_Number BIGINT NOT NULL
);