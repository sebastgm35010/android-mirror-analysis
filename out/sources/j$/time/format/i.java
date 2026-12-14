package j$.time.format;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class i extends k {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f48236g;

    i(j$.time.temporal.a aVar) {
        this(aVar, 0, 9, true, 0);
        Objects.requireNonNull(aVar, "field");
        if (aVar.v().g()) {
            return;
        }
        throw new IllegalArgumentException("Field must have a fixed set of values: " + aVar);
    }

    i(j$.time.temporal.p pVar, int i7, int i8, boolean z6, int i9) {
        super(pVar, i7, i8, x.NOT_NEGATIVE, i9);
        this.f48236g = z6;
    }

    @Override // j$.time.format.k
    final k b() {
        if (this.f48242e == -1) {
            return this;
        }
        return new i(this.f48238a, this.f48239b, this.f48240c, this.f48236g, -1);
    }

    @Override // j$.time.format.k
    final k c(int i7) {
        return new i(this.f48238a, this.f48239b, this.f48240c, this.f48236g, this.f48242e + i7);
    }

    @Override // j$.time.format.k, j$.time.format.h
    public final boolean n(s sVar, StringBuilder sb) {
        j$.time.temporal.p pVar = this.f48238a;
        Long lE = sVar.e(pVar);
        if (lE == null) {
            return false;
        }
        v vVarB = sVar.b();
        long jLongValue = lE.longValue();
        j$.time.temporal.u uVarV = pVar.v();
        uVarV.b(jLongValue, pVar);
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(uVarV.e());
        BigDecimal bigDecimalAdd = BigDecimal.valueOf(uVarV.d()).subtract(bigDecimalValueOf).add(BigDecimal.ONE);
        BigDecimal bigDecimalSubtract = BigDecimal.valueOf(jLongValue).subtract(bigDecimalValueOf);
        RoundingMode roundingMode = RoundingMode.FLOOR;
        BigDecimal bigDecimalDivide = bigDecimalSubtract.divide(bigDecimalAdd, 9, roundingMode);
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (bigDecimalDivide.compareTo(bigDecimal) != 0) {
            bigDecimal = bigDecimalDivide.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimalDivide.stripTrailingZeros();
        }
        int iScale = bigDecimal.scale();
        boolean z6 = this.f48236g;
        int i7 = this.f48239b;
        if (iScale != 0) {
            String strSubstring = bigDecimal.setScale(Math.min(Math.max(bigDecimal.scale(), i7), this.f48240c), roundingMode).toPlainString().substring(2);
            vVarB.getClass();
            if (z6) {
                sb.append('.');
            }
            sb.append(strSubstring);
            return true;
        }
        if (i7 <= 0) {
            return true;
        }
        if (z6) {
            vVarB.getClass();
            sb.append('.');
        }
        for (int i8 = 0; i8 < i7; i8++) {
            vVarB.getClass();
            sb.append('0');
        }
        return true;
    }

    @Override // j$.time.format.k
    public final String toString() {
        return "Fraction(" + this.f48238a + "," + this.f48239b + "," + this.f48240c + (this.f48236g ? ",DecimalPoint" : "") + ")";
    }
}
