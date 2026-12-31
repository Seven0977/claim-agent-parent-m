package com.claim.common.security;

public class AuthContext {

    private String operatorId;
    private OperatorType operatorType;

    public AuthContext() {
    }

    public AuthContext(String operatorId, OperatorType operatorType) {
        this.operatorId = operatorId;
        this.operatorType = operatorType;
    }

    public static AuthContext system() {
        return new AuthContext("system", OperatorType.SYSTEM);
    }

    public String getOperatorId() {
        return operatorId;
    }

    public void setOperatorId(String operatorId) {
        this.operatorId = operatorId;
    }

    public OperatorType getOperatorType() {
        return operatorType;
    }

    public void setOperatorType(OperatorType operatorType) {
        this.operatorType = operatorType;
    }
}
