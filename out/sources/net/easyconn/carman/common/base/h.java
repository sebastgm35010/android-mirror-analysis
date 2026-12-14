package net.easyconn.carman.common.base;

/* JADX INFO: loaded from: classes7.dex */
public enum h {
    NI(1),
    LIGHT_VEHICLE_ENGINE(4),
    STANDARD(8),
    DA(16),
    TWICC(32),
    FWNCC(64);

    private int value;

    h(int i7) {
        this.value = i7;
    }

    public static h a(int i7) {
        h hVar = LIGHT_VEHICLE_ENGINE;
        if (i7 == hVar.value) {
            return hVar;
        }
        h hVar2 = DA;
        if (i7 == hVar2.value) {
            return hVar2;
        }
        h hVar3 = NI;
        if (i7 == hVar3.value) {
            return hVar3;
        }
        h hVar4 = TWICC;
        if (i7 == hVar4.value) {
            return hVar4;
        }
        h hVar5 = FWNCC;
        return i7 == hVar5.value ? hVar5 : STANDARD;
    }

    public int f() {
        return this.value;
    }
}
