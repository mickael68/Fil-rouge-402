-- Insertion des grilles
INSERT INTO grille (id, nom, taille) VALUES (1, 'Grille vide', 10);
INSERT INTO grille (id, nom, taille) VALUES (2, 'Grille avec formes', 10);

-- Insertion des formes pour la grille 2
INSERT INTO forme (id, type, position_x, position_y, grille_id, rayon) VALUES (1, 'Cercle', 1.0, 1.0, 2, 2.0);
INSERT INTO forme (id, type, position_x, position_y, grille_id, rayon) VALUES (2, 'Cercle', 3.0, 4.0, 2, 1.5);
INSERT INTO forme (id, type, position_x, position_y, grille_id) VALUES (3, 'Rectangle', 5.0, 5.0, 2);
INSERT INTO forme (id, type, position_x, position_y, grille_id) VALUES (4, 'Carre', 7.0, 8.0, 2);
