package com.samsung.ees.infra.mock.core.domain;

/**
 * Deterministic waveform pattern assigned to each sensor based on its seed hash.
 */
public enum MockPatternType {
    STEADY,
    SINE,
    STEP,
    DRIFT,
    ANOMALY
}
