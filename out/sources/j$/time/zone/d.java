package j$.time.zone;

import net.easyconn.carman.bridge.VMBridge;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    public static final d STANDARD;
    public static final d UTC;
    public static final d WALL;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ d[] f48370a;

    static {
        d dVar = new d("UTC", 0);
        UTC = dVar;
        d dVar2 = new d("WALL", 1);
        WALL = dVar2;
        d dVar3 = new d(VMBridge.CONNECT_TYPE_STANDARD, 2);
        STANDARD = dVar3;
        f48370a = new d[]{dVar, dVar2, dVar3};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f48370a.clone();
    }
}
