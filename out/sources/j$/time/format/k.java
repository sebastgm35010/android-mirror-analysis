package j$.time.format;

import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C;
import j$.time.C0884c;
import okhttp3.internal.connection.RealConnection;

/* JADX INFO: loaded from: classes2.dex */
class k implements h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final long[] f48237f = {0, 10, 100, 1000, WorkRequest.MIN_BACKOFF_MILLIS, 100000, 1000000, 10000000, 100000000, C.NANOS_PER_SECOND, RealConnection.IDLE_CONNECTION_HEALTHY_NS};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final j$.time.temporal.p f48238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f48239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f48240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x f48241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f48242e;

    k(j$.time.temporal.p pVar, int i7, int i8, x xVar) {
        this.f48238a = pVar;
        this.f48239b = i7;
        this.f48240c = i8;
        this.f48241d = xVar;
        this.f48242e = 0;
    }

    protected k(j$.time.temporal.p pVar, int i7, int i8, x xVar, int i9) {
        this.f48238a = pVar;
        this.f48239b = i7;
        this.f48240c = i8;
        this.f48241d = xVar;
        this.f48242e = i9;
    }

    k b() {
        if (this.f48242e == -1) {
            return this;
        }
        return new k(this.f48238a, this.f48239b, this.f48240c, this.f48241d, -1);
    }

    k c(int i7) {
        int i8 = this.f48242e + i7;
        return new k(this.f48238a, this.f48239b, this.f48240c, this.f48241d, i8);
    }

    @Override // j$.time.format.h
    public boolean n(s sVar, StringBuilder sb) {
        j$.time.temporal.p pVar = this.f48238a;
        Long lE = sVar.e(pVar);
        if (lE == null) {
            return false;
        }
        long jLongValue = lE.longValue();
        v vVarB = sVar.b();
        String string = jLongValue == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(jLongValue));
        int length = string.length();
        int i7 = this.f48240c;
        if (length > i7) {
            throw new C0884c("Field " + pVar + " cannot be printed as the value " + jLongValue + " exceeds the maximum print width of " + i7);
        }
        vVarB.getClass();
        int i8 = this.f48239b;
        x xVar = this.f48241d;
        if (jLongValue >= 0) {
            int i9 = e.f48232a[xVar.ordinal()];
            if (i9 == 1 ? !(i8 >= 19 || jLongValue < f48237f[i8]) : i9 == 2) {
                sb.append('+');
            }
        } else {
            int i10 = e.f48232a[xVar.ordinal()];
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                sb.append('-');
            } else if (i10 == 4) {
                throw new C0884c("Field " + pVar + " cannot be printed as the value " + jLongValue + " cannot be negative according to the SignStyle");
            }
        }
        for (int i11 = 0; i11 < i8 - string.length(); i11++) {
            sb.append('0');
        }
        sb.append(string);
        return true;
    }

    public String toString() {
        int i7 = this.f48240c;
        j$.time.temporal.p pVar = this.f48238a;
        x xVar = this.f48241d;
        int i8 = this.f48239b;
        if (i8 == 1 && i7 == 19 && xVar == x.NORMAL) {
            return "Value(" + pVar + ")";
        }
        if (i8 == i7 && xVar == x.NOT_NEGATIVE) {
            return "Value(" + pVar + "," + i8 + ")";
        }
        return "Value(" + pVar + "," + i8 + "," + i7 + "," + xVar + ")";
    }
}
