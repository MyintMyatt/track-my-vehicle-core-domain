package dev.orion.core.domain.account.constant;

import dev.orion.commons.utils.EnumResponse;

public enum UserType implements EnumResponse {
    SUPER_ADMIN("super admin"),
    ADMIN("admin"),
    EMPLOYEE("employee"),
    DRIVER("driver")
    ;

    private String name;

    UserType(String n){
        name = n;
    }

    @Override
    public String getName() {
        return name();
    }

    @Override
    public String getDisplayName() {
        return this.name;
    }
}
