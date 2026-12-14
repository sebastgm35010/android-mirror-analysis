package j$.time.format;

import j$.time.B;

/* JADX INFO: loaded from: classes2.dex */
final class j implements h {
    @Override // j$.time.format.h
    public final boolean n(s sVar, StringBuilder sb) {
        Long lE = sVar.e(j$.time.temporal.a.INSTANT_SECONDS);
        j$.time.temporal.m mVarD = sVar.d();
        j$.time.temporal.a aVar = j$.time.temporal.a.NANO_OF_SECOND;
        Long lValueOf = mVarD.d(aVar) ? Long.valueOf(sVar.d().f(aVar)) : null;
        int i7 = 0;
        if (lE == null) {
            return false;
        }
        long jLongValue = lE.longValue();
        int iY = aVar.Y(lValueOf != null ? lValueOf.longValue() : 0L);
        if (jLongValue >= -62167219200L) {
            long j7 = jLongValue - 253402300800L;
            long jFloorDiv = Math.floorDiv(j7, 315569520000L) + 1;
            j$.time.k kVarF0 = j$.time.k.f0(Math.floorMod(j7, 315569520000L) - 62167219200L, 0, B.f48140e);
            if (jFloorDiv > 0) {
                sb.append('+');
                sb.append(jFloorDiv);
            }
            sb.append(kVarF0);
            if (kVarF0.Z() == 0) {
                sb.append(":00");
            }
        } else {
            long j8 = jLongValue + 62167219200L;
            long j9 = j8 / 315569520000L;
            long j10 = j8 % 315569520000L;
            j$.time.k kVarF1 = j$.time.k.f0(j10 - 62167219200L, 0, B.f48140e);
            int length = sb.length();
            sb.append(kVarF1);
            if (kVarF1.Z() == 0) {
                sb.append(":00");
            }
            if (j9 < 0) {
                if (kVarF1.a0() == -10000) {
                    sb.replace(length, length + 2, Long.toString(j9 - 1));
                } else if (j10 == 0) {
                    sb.insert(length, j9);
                } else {
                    sb.insert(length + 1, Math.abs(j9));
                }
            }
        }
        if (iY > 0) {
            sb.append('.');
            int i8 = 100000000;
            while (true) {
                if (iY <= 0 && i7 % 3 == 0 && i7 >= -2) {
                    break;
                }
                int i9 = iY / i8;
                sb.append((char) (i9 + 48));
                iY -= i9 * i8;
                i8 /= 10;
                i7++;
            }
        }
        sb.append('Z');
        return true;
    }

    public final String toString() {
        return "Instant()";
    }
}
