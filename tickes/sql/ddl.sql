CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE SCHEMA IF NOT EXISTS "snack";
CREATE SCHEMA IF NOT EXISTS "sale";


CREATE TABLE "snack"."snack" (
  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  cinema_id UUID NOT NULL,
  image_url VARCHAR(255) NOT NULL,
  name VARCHAR(255) NOT NULL,
  price DECIMAL(10,2) NOT NULL,
  cost DECIMAL(10,2) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP
);

ALTER TABLE "snack"."snack" ADD COLUMN description VARCHAR(255) NOT NULL;
ALTER TABLE "snack"."snack" ADD COLUMN active BOOLEAN NOT NULL DEFAULT true;


CREATE TABLE "snack"."snack_sale" (
  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  cinema_id UUID NOT NULL,
  user_id UUID,
  purchase_date TIMESTAMP NOT NULL,
  promotion_id UUID,
  total_price DECIMAL(10,2) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP
);

CREATE TABLE "snack"."snack_sale_item" (
  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  snack_sale_id UUID,
  snack_id UUID NOT NULL,
  quantity INTEGER NOT NULL,
  unit_price DECIMAL(10,2) NOT NULL,
  discount_percentage DECIMAL(10,2) NOT NULL,
  unit_price_total DECIMAL(10,2) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP
);

CREATE TABLE "sale"."ticket_sale" (
  id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
  showtime_id UUID NOT NULL,
  seat_id UUID NOT NULL,
  user_id UUID NOT NULL,
  purchase_date TIMESTAMP NOT NULL,
  price DECIMAL(10,2) NOT NULL,
  discount_percentage DECIMAL(10,2) NOT NULL,
  price_total DECIMAL(10,2) NOT NULL,
  promotion_id UUID,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP
);

ALTER TABLE "snack"."snack_sale_item" ADD FOREIGN KEY ("snack_sale_id") REFERENCES "snack"."snack_sale" ("id");

ALTER TABLE "snack"."snack_sale_item" ADD FOREIGN KEY ("snack_id") REFERENCES "snack"."snack" ("id");

CREATE INDEX "idx_ticket_sales_showtime_id" ON "sale"."ticket_sale" ("showtime_id");

CREATE INDEX "idx_ticket_sales_user_id" ON "sale"."ticket_sale" ("user_id");