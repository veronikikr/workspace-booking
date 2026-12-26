CREATE TABLE resources (
                           id          BIGINT        NOT NULL AUTO_INCREMENT,
                           name        VARCHAR(255)  NOT NULL,
                           type        VARCHAR(20)   NOT NULL,
                           capacity    INT           NOT NULL,
                           hourly_rate DECIMAL(10,2) NOT NULL,
                           active      BOOLEAN       NOT NULL DEFAULT TRUE,

                           CONSTRAINT pk_resources PRIMARY KEY (id),
                           CONSTRAINT ck_resources_type CHECK (type IN ('MEETING_ROOM', 'DESK')),
                           CONSTRAINT ck_resources_capacity CHECK (capacity > 0),
                           CONSTRAINT ck_resources_hourly_rate CHECK (hourly_rate >= 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE resource_schedules (
                                    id          BIGINT      NOT NULL AUTO_INCREMENT,
                                    resource_id BIGINT      NOT NULL,
                                    day_of_week VARCHAR(10) NOT NULL,       -- MONDAY ... SUNDAY
                                    open_time   TIME        NOT NULL,
                                    close_time  TIME        NOT NULL,

                                    CONSTRAINT pk_resource_schedules PRIMARY KEY (id),
                                    CONSTRAINT uk_resource_schedules_resource_day UNIQUE (resource_id, day_of_week),
                                    CONSTRAINT ck_resource_schedules_day CHECK (day_of_week IN
                                                                                ('MONDAY', 'TUESDAY', 'WEDNESDAY', 'THURSDAY', 'FRIDAY', 'SATURDAY', 'SUNDAY')),
                                    CONSTRAINT ck_resource_schedules_hours CHECK (open_time < close_time),
                                    CONSTRAINT fk_resource_schedules_resource
                                        FOREIGN KEY (resource_id) REFERENCES resources (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
