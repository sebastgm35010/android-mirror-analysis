package kotlin.math;

/* JADX INFO: loaded from: classes7.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f49157a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final double f49158b = Math.log(2.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final double f49159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final double f49160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final double f49161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final double f49162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final double f49163g;

    static {
        double dUlp = Math.ulp(1.0d);
        f49159c = dUlp;
        double dSqrt = Math.sqrt(dUlp);
        f49160d = dSqrt;
        double dSqrt2 = Math.sqrt(dSqrt);
        f49161e = dSqrt2;
        double d7 = 1;
        f49162f = d7 / dSqrt;
        f49163g = d7 / dSqrt2;
    }

    private a() {
    }
}
