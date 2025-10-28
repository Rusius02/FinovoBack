-- Création de la table User
CREATE TABLE IF NOT EXISTS users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL,
    password VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Création de la table Account
CREATE TABLE IF NOT EXISTS accounts (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL,
    balance DECIMAL(15,2) DEFAULT 0.0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id)
);

-- Exemple d'insertion de test
INSERT INTO users (username, email, password) VALUES
('adrien', 'adrien@example.com', 'password123'),
('alice', 'alice@example.com', 'password123'),
('admin', '$2a$10$Dow1GJz2m1y3n/KXZY/5bO0kNkpP0hzPq8yq/lhVqZlT5sf0z9b.a', 'ROLE_ADMIN');

INSERT INTO accounts (user_id, balance) VALUES
(1, 1000.50),
(2, 250.00);
