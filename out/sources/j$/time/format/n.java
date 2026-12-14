package j$.time.format;

/* JADX INFO: loaded from: classes2.dex */
final class n implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f48249a;

    n(String str) {
        this.f48249a = str;
    }

    @Override // j$.time.format.h
    public final boolean n(s sVar, StringBuilder sb) {
        sb.append(this.f48249a);
        return true;
    }

    public final String toString() {
        return "'" + this.f48249a.replace("'", "''") + "'";
    }
}
