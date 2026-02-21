ALTER TABLE tarifas.faixa_consumo
RENAME COLUMN inicio TO limite_inferior;

ALTER TABLE tarifas.faixa_consumo
RENAME COLUMN fim TO limite_superior;

ALTER TABLE tarifas.faixa_consumo
RENAME COLUMN valor_unitario TO valor;
