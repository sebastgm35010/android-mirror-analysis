package j$.time;

/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f48306a;

    static {
        int[] iArr = new int[j$.time.temporal.a.values().length];
        f48306a = iArr;
        try {
            iArr[j$.time.temporal.a.INSTANT_SECONDS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f48306a[j$.time.temporal.a.OFFSET_SECONDS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
