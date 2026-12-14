package j$.nio.file;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: j$.nio.file.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC0861a {
    public static final EnumC0861a EXECUTE;
    public static final EnumC0861a READ;
    public static final EnumC0861a WRITE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ EnumC0861a[] f48067a;

    static {
        EnumC0861a enumC0861a = new EnumC0861a("READ", 0);
        READ = enumC0861a;
        EnumC0861a enumC0861a2 = new EnumC0861a("WRITE", 1);
        WRITE = enumC0861a2;
        EnumC0861a enumC0861a3 = new EnumC0861a("EXECUTE", 2);
        EXECUTE = enumC0861a3;
        f48067a = new EnumC0861a[]{enumC0861a, enumC0861a2, enumC0861a3};
    }

    public static EnumC0861a valueOf(String str) {
        return (EnumC0861a) Enum.valueOf(EnumC0861a.class, str);
    }

    public static EnumC0861a[] values() {
        return (EnumC0861a[]) f48067a.clone();
    }
}
