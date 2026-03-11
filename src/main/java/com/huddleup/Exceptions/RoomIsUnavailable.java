package com.huddleup.Exceptions;

public class RoomIsUnavailable extends BookingException {
    public RoomIsUnavailable() {
    }

    public RoomIsUnavailable(String message) {
        super(message);
    }

    public RoomIsUnavailable(String message, Throwable cause) {
        super(message, cause);
    }

    public RoomIsUnavailable(Throwable cause) {
        super(cause);
    }

    public RoomIsUnavailable(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
