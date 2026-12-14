package g0;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object[] f47565a = new Object[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class[] f47566b = new Class[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f47567c = new String[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long[] f47568d = new long[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Long[] f47569e = new Long[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f47570f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Integer[] f47571g = new Integer[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final short[] f47572h = new short[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Short[] f47573i = new Short[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final byte[] f47574j = new byte[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Byte[] f47575k = new Byte[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final double[] f47576l = new double[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Double[] f47577m = new Double[0];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final float[] f47578n = new float[0];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Float[] f47579o = new Float[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final boolean[] f47580p = new boolean[0];

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Boolean[] f47581q = new Boolean[0];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final char[] f47582r = new char[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Character[] f47583s = new Character[0];

    public static boolean a(Object[] objArr, Object[] objArr2) {
        if (objArr == null && objArr2 != null && objArr2.length > 0) {
            return false;
        }
        if (objArr2 != null || objArr == null || objArr.length <= 0) {
            return objArr == null || objArr2 == null || objArr.length == objArr2.length;
        }
        return false;
    }
}
