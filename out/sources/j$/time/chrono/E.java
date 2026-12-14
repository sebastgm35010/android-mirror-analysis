package j$.time.chrono;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class E implements n {
    public static final E BEFORE_ROC;
    public static final E ROC;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ E[] f48164a;

    static {
        E e7 = new E("BEFORE_ROC", 0);
        BEFORE_ROC = e7;
        E e8 = new E("ROC", 1);
        ROC = e8;
        f48164a = new E[]{e7, e8};
    }

    public static E valueOf(String str) {
        return (E) Enum.valueOf(E.class, str);
    }

    public static E[] values() {
        return (E[]) f48164a.clone();
    }

    @Override // j$.time.chrono.n
    public final int n() {
        return ordinal();
    }
}
