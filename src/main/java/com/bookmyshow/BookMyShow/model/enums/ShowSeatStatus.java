package com.bookmyshow.BookMyShow.model.enums;

/**
 * The status of one seat FOR ONE SHOW. It lives on ShowSeat, not on Seat: seat A1 can be BOOKED
 * for the 6 PM show and AVAILABLE for the 9 PM show at the same time.
 */
public enum ShowSeatStatus {
    AVAILABLE,
    BLOCKED,
    BOOKED
}