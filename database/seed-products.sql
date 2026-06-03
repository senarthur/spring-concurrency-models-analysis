INSERT INTO products (name, description, price, category, created_at)
SELECT 
    'Product ' || i,
    'Description for product ' || i,
    (random() * 1000)::numeric(10,2),
    (ARRAY['Electronics', 'Books', 'Clothing', 'Home', 'Toys'])[floor(random() * 5) + 1],
    NOW() - (random() * (interval '365 days'))
FROM generate_series(1, 10000) s(i);