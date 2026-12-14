package net.easyconn.carman.common.base;

/* JADX INFO: loaded from: classes7.dex */
public enum b2 {
    START(1),
    END(2);

    private final int value;

    b2(int i7) {
        this.value = i7;
    }

    public static b2 a(int i7) {
        b2 b2Var = START;
        return i7 == b2Var.value ? b2Var : END;
    }

    public int f() {
        return this.value;
    }
}
