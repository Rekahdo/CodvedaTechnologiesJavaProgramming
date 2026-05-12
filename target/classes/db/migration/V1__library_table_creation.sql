USE library_db;

-- Create users table
CREATE TABLE users (
   id INT PRIMARY KEY AUTO_INCREMENT,
   username VARCHAR(50) NOT NULL,
   password VARCHAR(255) NOT NULL,
   email VARCHAR(100) NOT NULL UNIQUE,
   phone VARCHAR(15) NOT NULL,
   created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
   INDEX idx_username_email (username, email)
)ENGINE =InnoDB;

CREATE TABLE books(
  id INT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(50) NOT NULL,
  author VARCHAR(50) NOT NULL,
  quantity INT DEFAULT 0,
  isbn VARCHAR(17) NOT NULL UNIQUE,
  FULLTEXT idx_search_keyword (title, author),
  INDEX idx_isbn (isbn)
)ENGINE =InnoDB;

CREATE TABLE transactions(
     id INT PRIMARY KEY AUTO_INCREMENT,
     ref_no VARCHAR(50) NOT NULL,
     book_id INT NOT NULL,
     user_id INT NOT NULL,
     status VARCHAR(2) DEFAULT 's1',
     issue_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
     return_date DATETIME DEFAULT NULL,
     CONSTRAINT fk_book FOREIGN KEY (book_id) REFERENCES books(id),
     CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id),
     INDEX idx_ref_id_status(ref_no, status)
)ENGINE =InnoDB;