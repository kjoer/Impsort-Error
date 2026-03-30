package org.example;

public class SwitchTest {
    private final Mode mode;

    private SwitchTest(Mode mode) {
        this.mode = mode;
    }

    public Object isReady(Object toCheck) {
        if (toCheck == null) return null;
//        return switch (mode){
//            case IS_ENUM -> null;
//            case IS_NOT_ENUM -> null;
//        };
        EnumMode m = (EnumMode) toCheck;
        return switch (m){
            case EnumMode.IS_ENUM -> null;
            case EnumMode.IS_NOT_ENUM -> null;
        };

    }


    private enum Mode {
        IS_ENUM, IS_NOT_ENUM
    }
}
