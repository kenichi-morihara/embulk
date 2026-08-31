package org.embulk.spi;

/**
 * Describes what happened to an Embulk bulk load job, passed to {@link NotifierPlugin#notify}.
 */
public final class NotifierEvent {
    public enum Status {
        STARTED,
        SUCCESS,
        FAILURE,
    }

    private final Status status;
    private final String message;
    private final Throwable exception;

    private NotifierEvent(final Status status, final String message, final Throwable exception) {
        this.status = status;
        this.message = message;
        this.exception = exception;
    }

    public static NotifierEvent started(final String message) {
        return new NotifierEvent(Status.STARTED, message, null);
    }

    public static NotifierEvent success(final String message) {
        return new NotifierEvent(Status.SUCCESS, message, null);
    }

    public static NotifierEvent failure(final String message, final Throwable exception) {
        return new NotifierEvent(Status.FAILURE, message, exception);
    }

    public Status getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    /**
     * The exception that caused the job to fail. Always {@code null} unless {@link #getStatus} is {@code FAILURE}.
     */
    public Throwable getException() {
        return exception;
    }
}
