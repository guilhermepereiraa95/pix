package com.backend.pix.domain.ports.out;

import com.backend.pix.application.model.PixPaymentModel;

public interface PixPaymentRepositoryPort {
    void save(PixPaymentModel payment);
}
