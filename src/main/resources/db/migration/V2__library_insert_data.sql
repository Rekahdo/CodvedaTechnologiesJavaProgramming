USE library_db;

INSERT INTO users (username, password, email, phone) VALUES
('admin', '$2a$12$Kc6x4yNwJCDUs5okaJ6zNeHVuCpqzwNcC0UBv/2w3e4G1K3Co.5NK','okaforrichard76@gmail.com', '+2349059405621'),
('rekahdo', '$2a$12$CQ19I4rvik7waqhgYrBuK.r4AapIJGQuhd.WU.nVjER/8l64qD5Fm', 'rekahdo1king2@gmail.com', '+2349097114626'),
('john', '$2a$12$TuIknSDC2si6937/3hPRROKQMXjcWIHIu.4m.q535y6dX4JzQnrpy', 'johnbilliongold@gmail.com', '+2348144396470'),
('mary', '$2a$12$ffG3hhzT5F0xoT4hFfSMW.5opKVK0maFxopUluUGBuPBr4hQmJFCu', 'mary.jane@domain.com', '+2349099887766');;

INSERT INTO books (title, author, quantity, isbn) VALUES
('The Pragmatic Programmer', 'Andrew Hunt', 5, '978-0135957059'),
('Clean Code', 'Robert C. Martin', 3, '978-0132350884'),
('Effective Java', 'Joshua Bloch', 1, '978-0134685991'),
('Design Patterns', 'Erich Gamma', 0, '978-0201633610'),
('Introduction to Algorithms', 'Thomas H. Cormen', 4, '978-0262033848'),
('Java Concurrency in Practice', 'Brian Goetz', 4, '978-0321349606'),
('Head First Design Patterns', 'Eric Freeman', 6, '978-1492040033'),
('Clean Architecture', 'Robert C. Martin', 5, '978-0134494166'),
('Test Driven Development', 'Kent Beck', 3, '978-0321146533'),
('Domain-Driven Design', 'Eric Evans', 2, '978-0321125217'),
('Database System Concepts', 'Abraham Silberschatz', 8, '978-0073523323'),
('Site Reliability Engineering', 'Betsy Beyer', 4, '978-1491929124'),
('Things Fall Apart', 'Chinua Achebe', 10, '978-0385474542'),
('The Richest Man in Babylon', 'George S. Clason', 15, '978-0451205360'),
('Atomic Habits', 'James Clear', 12, '978-0735211292'),
('The Alchemist', 'Paulo Coelho', 9, '978-0062315007'),
('Half of a Yellow Sun', 'Chimamanda Ngozi Adichie', 7, '978-1400095209');

INSERT INTO transactions (ref_no, book_id, user_id, status) VALUES
('26522021B1U4', 1, 4, 's1'),
('26522021B1U3', 1, 3, 's1'),
('26522000B1U2', 1, 2, 's2'),
('26522005B2U3', 2, 2, 's3'),
('26522010B3U3', 3, 3, 's2'),
('26522015B2U4', 2, 4, 's2');

UPDATE transactions SET status = 's3', return_date = '2026-03-05 14:30:00' WHERE id = 3;
UPDATE transactions SET status = 's3', return_date = '2026-05-10 14:30:00' WHERE id = 6;