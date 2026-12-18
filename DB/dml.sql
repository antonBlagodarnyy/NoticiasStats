USE news_scraper_db;

DELETE FROM newspapers;
ALTER TABLE newspapers AUTO_INCREMENT = 1;

INSERT INTO newspapers (name)
VALUES 
  ('RTVE'),
  ('20Minutos'),
  ('ElMundo'),
  ('LaRazon'),
  ('ElPais'),
  ('ABC'),
  ('ElDiario');

  INSERT INTO countries (name, code)
  VALUES
      ('España', 'ES'),
      ('Francia', 'FR'),
      ('Alemania', 'DE'),
      ('Italia', 'IT'),
      ('Portugal', 'PT'),
      ('Reino Unido', 'GB'),
      ('Estados Unidos', 'US'),
      ('Argentina', 'AR'),
      ('México', 'MX');