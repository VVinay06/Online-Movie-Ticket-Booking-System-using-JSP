CREATE DATABASE moviebooking;
USE moviebooking;

CREATE TABLE movies (
  id INT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(100),
  showtime VARCHAR(50)
);

CREATE TABLE bookings (
  id INT AUTO_INCREMENT PRIMARY KEY,
  movie_id INT,
  seats INT
);

INSERT INTO movies (title, showtime) VALUES
('Avengers: Endgame', '7:00 PM'),
('Interstellar', '9:00 PM'),
('Inception', '6:30 PM');
