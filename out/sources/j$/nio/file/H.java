package j$.nio.file;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class H implements v {
    public static final H APPEND;
    public static final H CREATE;
    public static final H CREATE_NEW;
    public static final H DELETE_ON_CLOSE;
    public static final H DSYNC;
    public static final H READ;
    public static final H SPARSE;
    public static final H SYNC;
    public static final H TRUNCATE_EXISTING;
    public static final H WRITE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ H[] f48057a;

    static {
        H h7 = new H("READ", 0);
        READ = h7;
        H h8 = new H("WRITE", 1);
        WRITE = h8;
        H h9 = new H("APPEND", 2);
        APPEND = h9;
        H h10 = new H("TRUNCATE_EXISTING", 3);
        TRUNCATE_EXISTING = h10;
        H h11 = new H("CREATE", 4);
        CREATE = h11;
        H h12 = new H("CREATE_NEW", 5);
        CREATE_NEW = h12;
        H h13 = new H("DELETE_ON_CLOSE", 6);
        DELETE_ON_CLOSE = h13;
        H h14 = new H("SPARSE", 7);
        SPARSE = h14;
        H h15 = new H("SYNC", 8);
        SYNC = h15;
        H h16 = new H("DSYNC", 9);
        DSYNC = h16;
        f48057a = new H[]{h7, h8, h9, h10, h11, h12, h13, h14, h15, h16};
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) f48057a.clone();
    }
}
