package com.google.android.libraries.navigation.internal.yc;

/* JADX INFO: loaded from: classes4.dex */
final class cq extends cr {
    private static final long serialVersionUID = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cq(Comparable comparable) {
        super(comparable);
        com.google.android.libraries.navigation.internal.ya.ar.q(comparable);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cr
    public final void c(StringBuilder sb) {
        sb.append('[');
        sb.append(this.f39804b);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cr
    public final void d(StringBuilder sb) {
        sb.append(this.f39804b);
        sb.append(')');
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cr
    public final boolean e(Comparable comparable) {
        return ln.b(this.f39804b, comparable) <= 0;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.cr
    public final int hashCode() {
        return this.f39804b.hashCode();
    }

    public final String toString() {
        return "\\" + String.valueOf(this.f39804b) + "/";
    }
}
