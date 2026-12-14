package kotlinx.coroutines.internal;

/* JADX INFO: loaded from: classes7.dex */
public class k extends m {
    public final boolean C() {
        return r() == this;
    }

    public final Void D() {
        throw new IllegalStateException("head cannot be removed".toString());
    }

    @Override // kotlinx.coroutines.internal.m
    public boolean w() {
        return false;
    }

    @Override // kotlinx.coroutines.internal.m
    public /* bridge */ /* synthetic */ boolean x() {
        return ((Boolean) D()).booleanValue();
    }
}
