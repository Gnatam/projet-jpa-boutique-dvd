-- Correctif : la fonction stock.inventory_in_stock référençait `rental` et `inventory`
-- sans préfixe de schéma. Dans le schéma stock, `rental` n'existe pas
-- (la table est boutique.rental) -> ERROR 1146 à l'exécution.
DROP FUNCTION IF EXISTS stock.inventory_in_stock;
DELIMITER $$
CREATE FUNCTION stock.inventory_in_stock(p_inventory_id INT) RETURNS BOOLEAN
READS SQL DATA
BEGIN
    DECLARE v_rentals INT;
    DECLARE v_out     INT;

    SELECT COUNT(*) INTO v_rentals
    FROM boutique.rental
    WHERE inventory_id = p_inventory_id;

    IF v_rentals = 0 THEN
      RETURN TRUE;
    END IF;

    SELECT COUNT(r.rental_id) INTO v_out
    FROM stock.inventory i LEFT JOIN boutique.rental r USING(inventory_id)
    WHERE i.inventory_id = p_inventory_id
    AND r.return_date IS NULL;

    IF v_out > 0 THEN
      RETURN FALSE;
    ELSE
      RETURN TRUE;
    END IF;
END $$
DELIMITER ;

-- Correctif : le trigger upd_film utilisait l'opérateur != qui renvoie NULL
-- dès qu'une des deux valeurs est NULL. Une description passant de NULL à une
-- valeur n'était donc jamais recopiée dans film_text.
-- L'opérateur NULL-safe <=> règle le problème.
DROP TRIGGER IF EXISTS stock.upd_film;
DELIMITER ;;
CREATE TRIGGER stock.upd_film AFTER UPDATE ON stock.film FOR EACH ROW BEGIN
    IF NOT (old.title <=> new.title)
       OR NOT (old.description <=> new.description)
       OR NOT (old.film_id <=> new.film_id)
    THEN
        UPDATE stock.film_text
            SET title=new.title,
                description=new.description,
                film_id=new.film_id
        WHERE film_id=old.film_id;
    END IF;
END;;
DELIMITER ;
