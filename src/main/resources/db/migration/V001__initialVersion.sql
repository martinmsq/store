CREATE TABLE users (
    users_id UUID NOT NULL PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    enabled BOOLEAN NOT NULL,
    role VARCHAR(255) NOT NULL CONSTRAINT users_role_check CHECK (role IN ('ADMIN', 'USER'))
);

CREATE TABLE category (
    category_id UUID NOT NULL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE product (
     product_id UUID NOT NULL PRIMARY KEY,
     title VARCHAR(255) NOT NULL,
     description TEXT,
     price NUMERIC(38, 2) NOT NULL,
     stock INTEGER,
     enabled BOOLEAN NOT NULL,
     created_at TIMESTAMP(6) NOT NULL,
     thumbnail_url VARCHAR(255),
     file_url VARCHAR(255),
     file_size BIGINT,
     format VARCHAR(255),
     width DOUBLE PRECISION,
     height DOUBLE PRECISION,
     depth DOUBLE PRECISION,
     unit VARCHAR(255) CONSTRAINT product_unit_check CHECK (unit IN ('CM', 'MM', 'PX'))
);

CREATE TABLE product_category (
    product_id UUID NOT NULL CONSTRAINT fk_prod_cat_product REFERENCES product(product_id),
    category_id UUID NOT NULL CONSTRAINT fk_prod_cat_category REFERENCES category(category_id),
    PRIMARY KEY (product_id, category_id)
);

CREATE TABLE cart (
    cart_id UUID NOT NULL PRIMARY KEY,
    last_updated TIMESTAMP(6),
    users_id UUID UNIQUE CONSTRAINT fk_cart_users REFERENCES users(users_id)
);

CREATE TABLE cart_item (
    cart_item_id UUID NOT NULL PRIMARY KEY,
    quantity INTEGER NOT NULL,
    cart_id UUID NOT NULL CONSTRAINT fk_cart_item_cart REFERENCES cart(cart_id),
    product_id UUID NOT NULL CONSTRAINT fk_cart_item_product REFERENCES product(product_id)
);

CREATE TABLE orders (
    order_id UUID NOT NULL PRIMARY KEY,
    purchased_at TIMESTAMP(6) NOT NULL,
    total NUMERIC(38, 2) NOT NULL,
    status VARCHAR(255) NOT NULL CONSTRAINT orders_status_check CHECK (status IN ('PENDING', 'COMPLETED', 'CANCELLED')),
    users_id UUID NOT NULL CONSTRAINT fk_orders_users REFERENCES users(users_id)
);

CREATE TABLE order_item (
    order_item_id UUID NOT NULL PRIMARY KEY,
    purchase_at_price NUMERIC(38, 2) NOT NULL,
    quantity INTEGER NOT NULL,
    order_id UUID NOT NULL CONSTRAINT fk_order_item_orders REFERENCES orders(order_id),
    product_id UUID NOT NULL CONSTRAINT fk_order_item_product REFERENCES product(product_id)
);
