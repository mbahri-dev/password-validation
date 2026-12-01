package org.example;

import java.util.List;

public class ValidationResult {

    private final List<String> reasons;

    public ValidationResult(List<String> reasons) {
        this.reasons = List.copyOf(reasons);
    }

    public boolean isValid() {
        return reasons.isEmpty();
    }

    public List<String> getReasons() {
        return reasons;
    }
}