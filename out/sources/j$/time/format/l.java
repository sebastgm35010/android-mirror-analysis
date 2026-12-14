package j$.time.format;

import com.blankj.utilcode.constant.CacheConstants;

/* JADX INFO: loaded from: classes2.dex */
final class l implements h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String[] f48243d = {"+HH", "+HHmm", "+HH:mm", "+HHMM", "+HH:MM", "+HHMMss", "+HH:MM:ss", "+HHMMSS", "+HH:MM:SS", "+HHmmss", "+HH:mm:ss", "+H", "+Hmm", "+H:mm", "+HMM", "+H:MM", "+HMMss", "+H:MM:ss", "+HMMSS", "+H:MM:SS", "+Hmmss", "+H:mm:ss"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final l f48244e = new l("+HH:MM:ss", "Z");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f48245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f48246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f48247c;

    static {
        new l("+HH:MM:ss", "0");
    }

    l(String str, String str2) {
        int i7 = 0;
        while (true) {
            String[] strArr = f48243d;
            if (i7 >= 22) {
                throw new IllegalArgumentException("Invalid zone offset pattern: ".concat(str));
            }
            if (strArr[i7].equals(str)) {
                this.f48246b = i7;
                this.f48247c = i7 % 11;
                this.f48245a = str2;
                return;
            }
            i7++;
        }
    }

    private static void a(boolean z6, int i7, StringBuilder sb) {
        sb.append(z6 ? ":" : "");
        sb.append((char) ((i7 / 10) + 48));
        sb.append((char) ((i7 % 10) + 48));
    }

    @Override // j$.time.format.h
    public final boolean n(s sVar, StringBuilder sb) {
        Long lE = sVar.e(j$.time.temporal.a.OFFSET_SECONDS);
        boolean z6 = false;
        if (lE == null) {
            return false;
        }
        int intExact = Math.toIntExact(lE.longValue());
        String str = this.f48245a;
        if (intExact == 0) {
            sb.append(str);
        } else {
            int iAbs = Math.abs((intExact / CacheConstants.HOUR) % 100);
            int iAbs2 = Math.abs((intExact / 60) % 60);
            int iAbs3 = Math.abs(intExact % 60);
            int length = sb.length();
            sb.append(intExact < 0 ? "-" : "+");
            if (this.f48246b >= 11 && iAbs < 10) {
                sb.append((char) (iAbs + 48));
            } else {
                a(false, iAbs, sb);
            }
            int i7 = this.f48247c;
            if ((i7 >= 3 && i7 <= 8) || ((i7 >= 9 && iAbs3 > 0) || (i7 >= 1 && iAbs2 > 0))) {
                a(i7 > 0 && i7 % 2 == 0, iAbs2, sb);
                iAbs += iAbs2;
                if (i7 == 7 || i7 == 8 || (i7 >= 5 && iAbs3 > 0)) {
                    if (i7 > 0 && i7 % 2 == 0) {
                        z6 = true;
                    }
                    a(z6, iAbs3, sb);
                    iAbs += iAbs3;
                }
            }
            if (iAbs == 0) {
                sb.setLength(length);
                sb.append(str);
            }
        }
        return true;
    }

    public final String toString() {
        String strReplace = this.f48245a.replace("'", "''");
        return "Offset(" + f48243d[this.f48246b] + ",'" + strReplace + "')";
    }
}
