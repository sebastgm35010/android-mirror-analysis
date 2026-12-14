package k6;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static int a(int i7) {
        return (i7 & 1) == 1 ? i7 + 1 : i7;
    }

    public static double b(float f7, float f8) {
        return Double.longBitsToDouble(d(Float.floatToIntBits(f7), Float.floatToIntBits(f8)));
    }

    public static double c(int i7, int i8) {
        return Double.longBitsToDouble(d(i7, i8));
    }

    public static long d(int i7, int i8) {
        return (((long) i7) & 4294967295L) | (((long) i8) << 32);
    }
}
