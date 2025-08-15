/**
 * Author:  danil
 * Created: 15 de ago. de 2025
 */

-- data.sql (sem id!)
insert into tasks (title, description, status, due_date, created_at, updated_at) values
  ('Estudar Spring', 'Revisar Controllers e Validation', 'PENDING', '2025-08-20', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
  ('Escrever testes', 'Cobrir camada de serviço', 'IN_PROGRESS', null, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);