package dev.orion.core.domain.account.constant;

public enum EmployeeAccountStatus implements AccountStatus{
    PENDING("This account has been created but user has not verified yet."),
    ACTIVE("This account is fully operational. user can log in and use app."),
    REJECT("This account is rejected by super admin."),
    INACTIVE("This account is unutilized state or has been placed in dormant often by user choice or extended lack of use."),
    // used for wrong otp validation
    SUSPENDED("This account is temporarily lock out due to suspicious activity or policy violation."),
    LOCKED("This account is temporarily inaccessible due to too many failed login attempts often."),
    CLOSED("This account is permanently closed or deleted.")
    ;

    private final String description;

    EmployeeAccountStatus(String desc){description = desc;}

    @Override
    public String getName() {
        return name();
    }

    @Override
    public String getDisplayName() {
        return this.description;
    }
}
