package l0;

import androidx.work.WorkRequest;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f53243a = 100;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f53244b = WorkRequest.MIN_BACKOFF_MILLIS;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53245c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f53246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f53247e;

    public long a() {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(this.f53243a);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(this.f53245c);
        int i7 = this.f53247e;
        this.f53247e = i7 + 1;
        BigInteger bigIntegerMultiply = bigIntegerValueOf.multiply(bigIntegerValueOf2.pow(i7));
        if (this.f53246d != 0.0d) {
            double dRandom = Math.random();
            BigInteger bigInteger = BigDecimal.valueOf(dRandom).multiply(BigDecimal.valueOf(this.f53246d)).multiply(new BigDecimal(bigIntegerMultiply)).toBigInteger();
            bigIntegerMultiply = (((int) Math.floor(dRandom * 10.0d)) & 1) == 0 ? bigIntegerMultiply.subtract(bigInteger) : bigIntegerMultiply.add(bigInteger);
        }
        return bigIntegerMultiply.min(BigInteger.valueOf(this.f53244b)).longValue();
    }

    public int b() {
        return this.f53247e;
    }

    public void c() {
        this.f53247e = 0;
    }

    public a d(double d7) {
        this.f53246d = d7;
        return this;
    }

    public a e(long j7) {
        this.f53244b = j7;
        return this;
    }

    public a f(long j7) {
        this.f53243a = j7;
        return this;
    }
}
