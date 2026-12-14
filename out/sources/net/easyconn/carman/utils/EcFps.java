package net.easyconn.carman.utils;

/* JADX INFO: loaded from: classes8.dex */
public enum EcFps {
    HIGH(16, 60),
    MIDDLE(17, 36),
    LOW(18, 25);

    private final int type;
    private final int value;

    EcFps(int i7, int i8) {
        this.type = i7;
        this.value = i8;
    }

    public static EcFps convert(int i7) {
        EcFps ecFps = LOW;
        if (i7 == ecFps.type) {
            return ecFps;
        }
        EcFps ecFps2 = HIGH;
        return i7 == ecFps2.type ? ecFps2 : MIDDLE;
    }

    public int type() {
        return this.type;
    }

    public int value() {
        return this.value;
    }
}
