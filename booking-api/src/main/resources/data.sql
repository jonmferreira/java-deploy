MERGE INTO customers (id, name, phone_number) KEY(id)
    VALUES ('11111111-1111-1111-1111-111111111111', 'João Silva', '+5511999999999');
MERGE INTO barbers (id, name, location) KEY(id)
    VALUES ('22222222-2222-2222-2222-222222222222', 'Pedro Barber', 'Rua Central, 123');
MERGE INTO services (id, name, duration_minutes) KEY(id)
    VALUES ('33333333-3333-3333-3333-333333333333', 'Corte Masculino', 30);
