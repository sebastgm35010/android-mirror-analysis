package j$.nio.file;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
final class p {
    public static final p END_DIRECTORY;
    public static final p ENTRY;
    public static final p START_DIRECTORY;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ p[] f48118a;

    static {
        p pVar = new p("START_DIRECTORY", 0);
        START_DIRECTORY = pVar;
        p pVar2 = new p("END_DIRECTORY", 1);
        END_DIRECTORY = pVar2;
        p pVar3 = new p("ENTRY", 2);
        ENTRY = pVar3;
        f48118a = new p[]{pVar, pVar2, pVar3};
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f48118a.clone();
    }
}
