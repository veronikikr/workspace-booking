CREATE TABLE bookings (
                          id           BIGINT      NOT NULL AUTO_INCREMENT,
                          user_id      BIGINT      NOT NULL,
                          resource_id  BIGINT      NOT NULL,
                          start_time   DATETIME    NOT NULL,
                          end_time     DATETIME    NOT NULL,
                          status       VARCHAR(20) NOT NULL,
                          created_at   DATETIME    NOT NULL,
                          cancelled_at DATETIME    NULL,          -- μόνο όταν ακυρωθεί

                          CONSTRAINT pk_bookings PRIMARY KEY (id),
                          CONSTRAINT ck_bookings_status CHECK (status IN ('CONFIRMED', 'CANCELLED', 'BLOCKED')),
                          CONSTRAINT ck_bookings_times CHECK (start_time < end_time),
                          CONSTRAINT fk_bookings_user
                              FOREIGN KEY (user_id) REFERENCES users (id),
                          CONSTRAINT fk_bookings_resource
                              FOREIGN KEY (resource_id) REFERENCES resources (id),

                          INDEX idx_bookings_resource_time (resource_id, start_time, end_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
