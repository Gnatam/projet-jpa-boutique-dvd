-- I-2) Insertion d'un nouveau film dans stock.film
-- (film_id auto-incrémenté ; language_id = 1 -> English, original_language_id = 5 -> French)
INSERT INTO stock.film
  (title, description, release_year, language_id, original_language_id,
   rental_duration, rental_rate, length, replacement_cost, rating, special_features)
VALUES
  ('TERANGA EXPRESS',
   'A Touching Story of a Young Engineer and a Taxi Driver who must cross Senegal from Thies to Saint-Louis',
   2026, 1, 5, 5, 2.99, 112, 17.99, 'PG-13', 'Trailers,Behind the Scenes');

SET @id = LAST_INSERT_ID();

-- Rattachement du film à une catégorie (Drama = 7) et à deux acteurs,
-- pour qu'il apparaisse avec toutes ses informations dans la vue film_list
INSERT INTO stock.film_category (film_id, category_id) VALUES (@id, 7);
INSERT INTO stock.film_actor (actor_id, film_id) VALUES (1, @id), (10, @id);

-- Vérifications (I-3)
SELECT film_id, title, release_year, rating FROM stock.film      WHERE film_id = @id;
SELECT film_id, title                       FROM stock.film_text WHERE film_id = @id;
SELECT FID, title, category, price, length, rating, actors FROM stock.film_list WHERE FID = @id;
