package com.backend.pix.domain.ports.in;

import com.backend.pix.application.model.PixPaymentModel;

public interface PixPaymentInputPort {
    void execute(PixPaymentModel payment);
}