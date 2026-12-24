package com.bookmyshow.BookMyShow.model.enums;

/** PENDING until the full amount is paid (partial payments, R12), then CONFIRMED. */
public enum TicketStatus {
    PENDING,
    CONFIRMED,
    CANCELLED
}