CREATE TABLE IF NOT EXISTS person (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(50) NOT NULL,
    birth_date DATE NOT NULL
);

INSERT INTO person (first_name, last_name, birth_date) VALUES 
('Ashwin', 'Sharan', '2012-10-11'),
('Advik', 'Sharan', '2012-10-11'),
('Layne', 'Estes', '2011-12-16'),
('Mason', 'Boyd', '2003-04-20'),
('Babalu', 'Sharan', '1980-01-10');
