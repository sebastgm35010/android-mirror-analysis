package j$.time.format;

/* JADX INFO: loaded from: classes2.dex */
final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f48233a;

    f(char c7) {
        this.f48233a = c7;
    }

    @Override // j$.time.format.h
    public final boolean n(s sVar, StringBuilder sb) {
        sb.append(this.f48233a);
        return true;
    }

    public final String toString() {
        char c7 = this.f48233a;
        if (c7 == '\'') {
            return "''";
        }
        return "'" + c7 + "'";
    }
}
