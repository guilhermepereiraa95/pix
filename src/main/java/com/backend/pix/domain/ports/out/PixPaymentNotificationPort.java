package com.backend.pix.domain.ports.out;

import com.backend.pix.application.model.PixPaymentModel;

public interface PixPaymentNotificationPort {
    void notifyPaymentCreated(PixPaymentModel payment);
}
