package dev.faleite.scheduling.model;

/**
 *     id SERIAL PRIMARY KEY,
 *     title VARCHAR(120) NOT NULL,
 *     description TEXT,
 *     start_date TIMESTAMP NOT NULL,
 *     end_date TIMESTAMP NOT NULL,
 *     status VARCHAR(20) NOT NULL DEFAULT 'SCHEDULED',
 *     creat_at TIMESTAMP NOT NULL DEFAULT NOW(),
 *     update_at TIMESTAMP NOT NULL DEFAULT NOW(),
 */
public class Schedule {
}
