package j$.time.chrono;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements n {
    public static final s AH;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ s[] f48207a;

    static {
        s sVar = new s("AH", 0);
        AH = sVar;
        f48207a = new s[]{sVar};
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f48207a.clone();
    }

    @Override // j$.time.chrono.n, j$.time.temporal.m
    public final j$.time.temporal.u e(j$.time.temporal.p pVar) {
        return pVar == j$.time.temporal.a.ERA ? j$.time.temporal.u.j(1L, 1L) : super.e(pVar);
    }

    @Override // j$.time.chrono.n
    public final int n() {
        return 1;
    }
}
