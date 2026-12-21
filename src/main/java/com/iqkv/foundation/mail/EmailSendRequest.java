package com.iqkv.foundation.mail;

/**
 * Transport-layer descriptor for a single outbound email.
 *
 * <p>Produced by the caller after template rendering and i18n subject resolution are complete.
 * Each {@link EmailSender} implementation receives one of these and is responsible only for
 * delivering it — no knowledge of the templating engine or the caller's event model required.
 *
 * @param from     the sender address (e.g. {@code "noreply@iqkv.com"})
 * @param fromName the sender display name (used for SMTP; Resend expects it embedded in {@code from})
 * @param replyTo  optional reply-to address; {@code null} or blank means none
 * @param to       the recipient address
 * @param subject  the fully-resolved, localised email subject
 * @param htmlBody the fully-rendered HTML body
 */
public record EmailSendRequest(
    String from,
    String fromName,
    String replyTo,
    String to,
    String subject,
    String htmlBody
) {
}
