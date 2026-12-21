package com.iqkv.foundation.mail;

/**
 * Transport abstraction for outbound email delivery.
 *
 * <p>Callers own template rendering and subject resolution; once those are complete they
 * delegate the actual transport to the active implementation of this interface. Switching
 * providers (SMTP ↔ Resend) is therefore a configuration-only concern — no business code
 * changes required.
 *
 * <p>Implementations must throw {@link EmailDeliveryException} on delivery failure so that
 * the caller can handle or propagate it uniformly.
 */
public interface EmailSender {

  /**
   * Send a single email message.
   *
   * @param request the fully-resolved, ready-to-send message descriptor
   * @throws EmailDeliveryException if the underlying transport reports a failure
   */
  void send(EmailSendRequest request);
}
