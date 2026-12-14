package net.easyconn.carman.common.base;

/* JADX INFO: loaded from: classes7.dex */
public enum h1 {
    STANDARD(1),
    SPLIT_SCREEN(2),
    TRUE_MIRROR(4),
    VIRTUAL_MAP(8);

    private int value;

    h1(int i7) {
        this.value = i7;
    }

    public int f() {
        return this.value;
    }
}
