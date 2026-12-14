package z0;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class d {
    public static /* synthetic */ long a(long j7, long j8) {
        if (j8 < 0) {
            return (j7 ^ Long.MIN_VALUE) < (j8 ^ Long.MIN_VALUE) ? j7 : j7 - j8;
        }
        if (j7 >= 0) {
            return j7 % j8;
        }
        long j9 = j7 - ((((j7 >>> 1) / j8) << 1) * j8);
        if ((j9 ^ Long.MIN_VALUE) < (j8 ^ Long.MIN_VALUE)) {
            j8 = 0;
        }
        return j9 - j8;
    }
}
