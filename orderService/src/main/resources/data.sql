-- ORDER 1
INSERT INTO orders (id, order_status, total_price)
VALUES (1, 'PENDING', 89998.00);

-- ORDER 2
INSERT INTO orders (id, order_status, total_price)
VALUES (2, 'CONFIRMED', 74999.00);

-- ORDER 3
INSERT INTO orders (id, order_status, total_price)
VALUES (3, 'DELIVERED', 124998.00);


-- ORDER ITEMS FOR ORDER 1
INSERT INTO order_item (id, product_id, quantity, order_id)
VALUES
(1, 1, 1, 1),
(2, 5, 2, 1);


-- ORDER ITEMS FOR ORDER 2
INSERT INTO order_item (id, product_id, quantity, order_id)
VALUES
(3, 2, 1, 2);


-- ORDER ITEMS FOR ORDER 3
INSERT INTO order_item (id, product_id, quantity, order_id)
VALUES
(4, 3, 1, 3),
(5, 8, 1, 3);