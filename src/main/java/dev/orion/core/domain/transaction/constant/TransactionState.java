package dev.orion.core.domain.transaction.constant;


import dev.orion.commons.utils.EnumResponse;

/**
 *
 * <p>
 * This enum is shared across microservices to ensure a consistent
 * transaction status contract when communicating through events,
 * messages, or APIs.
 * </p>
 *
 * @author orion
 */
public enum TransactionState implements EnumResponse {
    PENDING,
    SUCCESS,
    FAIL,
    TIME_OUT;

    @Override
    public String getName() {
        return name();
    }

    @Override
    public String getDisplayName() {
        return name();
    }
}
