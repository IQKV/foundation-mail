package com.iqkv.foundation.mail;

/**
 * Thrown by an {@link EmailSender} when the underlying transport cannot deliver a message.
 */
public class EmailDeliveryException extends RuntimeException {

  public EmailDeliveryException(final String message, final Throwable cause) {
    super(message, cause);
  }
}
