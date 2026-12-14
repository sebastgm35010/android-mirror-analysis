package j$.time.temporal;

import j$.time.C0884c;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements Serializable {
    private static final long serialVersionUID = -7317881728594519368L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f48345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f48346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f48347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f48348d;

    private u(long j7, long j8, long j9, long j10) {
        this.f48345a = j7;
        this.f48346b = j8;
        this.f48347c = j9;
        this.f48348d = j10;
    }

    private String c(long j7, p pVar) {
        if (pVar == null) {
            return "Invalid value (valid values " + this + "): " + j7;
        }
        return "Invalid value for " + pVar + " (valid values " + this + "): " + j7;
    }

    public static u j(long j7, long j8) {
        if (j7 <= j8) {
            return new u(j7, j7, j8, j8);
        }
        throw new IllegalArgumentException("Minimum value must be less than maximum value");
    }

    public static u k(long j7, long j8) {
        if (j7 > j8) {
            throw new IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        if (1 <= j8) {
            return new u(1L, 1L, j7, j8);
        }
        throw new IllegalArgumentException("Minimum value must be less than maximum value");
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        long j7 = this.f48345a;
        long j8 = this.f48346b;
        if (j7 > j8) {
            throw new InvalidObjectException("Smallest minimum value must be less than largest minimum value");
        }
        long j9 = this.f48347c;
        long j10 = this.f48348d;
        if (j9 > j10) {
            throw new InvalidObjectException("Smallest maximum value must be less than largest maximum value");
        }
        if (j8 > j10) {
            throw new InvalidObjectException("Minimum value must be less than maximum value");
        }
    }

    public final int a(long j7, p pVar) {
        if (h() && i(j7)) {
            return (int) j7;
        }
        throw new C0884c(c(j7, pVar));
    }

    public final void b(long j7, p pVar) {
        if (!i(j7)) {
            throw new C0884c(c(j7, pVar));
        }
    }

    public final long d() {
        return this.f48348d;
    }

    public final long e() {
        return this.f48345a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f48345a == uVar.f48345a && this.f48346b == uVar.f48346b && this.f48347c == uVar.f48347c && this.f48348d == uVar.f48348d;
    }

    public final long f() {
        return this.f48347c;
    }

    public final boolean g() {
        return this.f48345a == this.f48346b && this.f48347c == this.f48348d;
    }

    public final boolean h() {
        return this.f48345a >= -2147483648L && this.f48348d <= 2147483647L;
    }

    public final int hashCode() {
        long j7 = this.f48346b;
        long j8 = this.f48345a + (j7 << 16) + (j7 >> 48);
        long j9 = this.f48347c;
        long j10 = j8 + (j9 << 32) + (j9 >> 32);
        long j11 = this.f48348d;
        long j12 = j10 + (j11 << 48) + (j11 >> 16);
        return (int) ((j12 >>> 32) ^ j12);
    }

    public final boolean i(long j7) {
        return j7 >= this.f48345a && j7 <= this.f48348d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        long j7 = this.f48345a;
        sb.append(j7);
        long j8 = this.f48346b;
        if (j7 != j8) {
            sb.append('/');
            sb.append(j8);
        }
        sb.append(" - ");
        long j9 = this.f48347c;
        sb.append(j9);
        long j10 = this.f48348d;
        if (j9 != j10) {
            sb.append('/');
            sb.append(j10);
        }
        return sb.toString();
    }
}
