package com.google.android.libraries.geo.mapcore.renderer;

/* JADX INFO: loaded from: classes4.dex */
public enum dx {
    INVALID,
    IDLE,
    BEGIN_FRAME,
    UPDATE,
    PRE_DRAW,
    DRAW,
    POST_DRAW,
    END_FRAME;


    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static long f4936j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ThreadLocal f4935i = new ThreadLocal() { // from class: com.google.android.libraries.geo.mapcore.renderer.dw
        @Override // java.lang.ThreadLocal
        protected final /* synthetic */ Object initialValue() {
            return dx.INVALID;
        }
    };

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f4937k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final long[] f4938l = new long[values().length];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long[] f4939m = new long[values().length];

    static void a(dx dxVar, dx dxVar2) {
        if (dxVar == IDLE) {
            f4937k++;
        }
        long jNanoTime = System.nanoTime();
        long j7 = jNanoTime - f4936j;
        f4936j = jNanoTime;
        long[] jArr = f4938l;
        int iOrdinal = dxVar.ordinal();
        jArr[iOrdinal] = jArr[iOrdinal] + j7;
        long[] jArr2 = f4939m;
        int iOrdinal2 = dxVar.ordinal();
        jArr2[iOrdinal2] = jArr2[iOrdinal2] + (j7 * j7);
        f4935i.set(dxVar2);
    }

    public static void b() {
        if (!c()) {
            throw new IllegalStateException("Not on render thread");
        }
    }

    public static boolean c() {
        return f4935i.get() != INVALID;
    }
}
