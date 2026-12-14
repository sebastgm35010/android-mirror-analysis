package com.google.android.libraries.navigation.internal.aex;

/* JADX INFO: loaded from: classes4.dex */
public abstract class be extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f18924b;

    protected be(int i7) {
        this.f18924b = i7;
    }

    protected abstract byte a(int i7);

    @Override // com.google.android.libraries.navigation.internal.aex.j, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aK, reason: merged with bridge method [inline-methods] */
    public bd trySplit() {
        throw null;
    }

    protected abstract bd c(int i7, int i8);

    @Override // java.util.Spliterator
    public final int characteristics() {
        return 16720;
    }

    @Override // java.util.Spliterator.OfPrimitive
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void forEachRemaining(ah ahVar) {
        int iG = g();
        while (true) {
            int i7 = this.f18924b;
            if (i7 >= iG) {
                return;
            }
            ahVar.c(a(i7));
            this.f18924b++;
        }
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return ((long) g()) - ((long) this.f18924b);
    }

    @Override // java.util.Spliterator.OfPrimitive
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean tryAdvance(ah ahVar) {
        if (this.f18924b >= g()) {
            return false;
        }
        int i7 = this.f18924b;
        this.f18924b = i7 + 1;
        ahVar.c(a(i7));
        return true;
    }

    protected abstract int g();
}
