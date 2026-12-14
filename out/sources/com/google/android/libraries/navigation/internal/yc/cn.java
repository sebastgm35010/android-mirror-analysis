package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
final class cn extends cr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final cn f39802a = new cn();
    private static final long serialVersionUID = 0;

    private cn() {
        super("");
    }

    private Object readResolve() {
        return f39802a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cr
    /* JADX INFO: renamed from: a */
    public final int compareTo(cr crVar) {
        return crVar == this ? 0 : 1;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cr
    public final Comparable b() {
        throw new IllegalStateException("range unbounded on this side");
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cr
    public final void c(StringBuilder sb) {
        throw new AssertionError();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cr, java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((cr) obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cr
    public final void d(StringBuilder sb) {
        sb.append("+∞)");
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cr
    public final boolean e(Comparable comparable) {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cr
    public final int hashCode() {
        return System.identityHashCode(this);
    }

    public final String toString() {
        return "+∞";
    }
}
