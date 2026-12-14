package j$.time;

/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ int[] f48148a;

    static {
        int[] iArr = new int[j$.time.temporal.a.values().length];
        f48148a = iArr;
        try {
            iArr[j$.time.temporal.a.INSTANT_SECONDS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f48148a[j$.time.temporal.a.OFFSET_SECONDS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
