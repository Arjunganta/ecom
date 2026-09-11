CREATE TABLE if not exists customers (
                           customer_id   BIGINT AUTO_INCREMENT PRIMARY KEY,
                           name          VARCHAR(100) NOT NULL,
                           email         VARCHAR(100) NOT NULL UNIQUE,
                           password      VARCHAR(255) NOT NULL
);

CREATE TABLE if not exists addresses (
                           address_id    BIGINT AUTO_INCREMENT PRIMARY KEY,
                           customer_id   BIGINT NOT NULL,
                           line1         VARCHAR(255) NOT NULL,
                           city          VARCHAR(100) NOT NULL,
                           state         VARCHAR(100) NOT NULL,
                           pincode       VARCHAR(10) NOT NULL,
                           FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

CREATE TABLE if not exists categories (
                            category_id   BIGINT AUTO_INCREMENT PRIMARY KEY,
                            name          VARCHAR(100) NOT NULL
);

CREATE TABLE if not exists products (
                          product_id    BIGINT AUTO_INCREMENT PRIMARY KEY,
                          category_id   BIGINT NOT NULL,
                          name          VARCHAR(150) NOT NULL,
                          price         DECIMAL(10,2) NOT NULL,
                          stock         INT NOT NULL,
                          FOREIGN KEY (category_id) REFERENCES categories(category_id)
);

CREATE TABLE if not exists cart (
                      cart_id       BIGINT AUTO_INCREMENT PRIMARY KEY,
                      customer_id   BIGINT NOT NULL UNIQUE,
                      FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

CREATE TABLE if not exists cart_items (
                            cart_item_id  BIGINT AUTO_INCREMENT PRIMARY KEY,
                            cart_id       BIGINT NOT NULL,
                            product_id    BIGINT NOT NULL,
                            quantity      INT NOT NULL,
                            FOREIGN KEY (cart_id) REFERENCES cart(cart_id),
                            FOREIGN KEY (product_id) REFERENCES products(product_id)
);

CREATE TABLE if not exists orders (
                        order_id      BIGINT AUTO_INCREMENT PRIMARY KEY,
                        customer_id   BIGINT NOT NULL,
                        address_id    BIGINT NOT NULL,
                        order_date    TIMESTAMP NOT NULL,
                        total_amount  DECIMAL(10,2) NOT NULL,
                        status        VARCHAR(20) NOT NULL,
                        FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
                        FOREIGN KEY (address_id) REFERENCES addresses(address_id)
);

CREATE TABLE if not exists order_items (
                             order_item_id BIGINT AUTO_INCREMENT PRIMARY KEY,
                             order_id      BIGINT NOT NULL,
                             product_id    BIGINT NOT NULL,
                             quantity      INT NOT NULL,
                             unit_price    DECIMAL(10,2) NOT NULL,
                             FOREIGN KEY (order_id) REFERENCES orders(order_id),
                             FOREIGN KEY (product_id) REFERENCES products(product_id)
);

CREATE TABLE if not exists payments (
                          payment_id     BIGINT AUTO_INCREMENT PRIMARY KEY,
                          order_id       BIGINT NOT NULL UNIQUE,
                          amount         DECIMAL(10,2) NOT NULL,
                          payment_method VARCHAR(30) NOT NULL,
                          payment_status VARCHAR(20) NOT NULL,
                          paid_at        TIMESTAMP,
                          FOREIGN KEY (order_id) REFERENCES orders(order_id)
);