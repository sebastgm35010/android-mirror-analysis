package com.google.android.libraries.navigation.internal.afd;

/* JADX INFO: loaded from: classes4.dex */
public abstract class az extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f20124b;

    protected az(int i7) {
        this.f20124b = i7;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.i, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aU, reason: merged with bridge method [inline-methods] */
    public ay trySplit() {
        throw null;
    }

    protected abstract ay b(int i7, int i8);

    protected abstract short c(int i7);

    @Override // java.util.Spliterator
    public final int characteristics() {
        return 16720;
    }

    @Override // java.util.Spliterator.OfPrimitive
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void forEachRemaining(ag agVar) {
        int iG = g();
        while (true) {
            int i7 = this.f20124b;
            if (i7 >= iG) {
                return;
            }
            agVar.d(c(i7));
            this.f20124b++;
        }
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return ((long) g()) - ((long) this.f20124b);
    }

    @Override // java.util.Spliterator.OfPrimitive
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean tryAdvance(ag agVar) {
        if (this.f20124b >= g()) {
            return false;
        }
        int i7 = this.f20124b;
        this.f20124b = i7 + 1;
        agVar.d(c(i7));
        return true;
    }

    protected abstract int g();
}
