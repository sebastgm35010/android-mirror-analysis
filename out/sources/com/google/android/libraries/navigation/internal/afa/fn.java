package com.google.android.libraries.navigation.internal.afa;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
final class fn implements fg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f19273a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final eh f19274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f19275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19276d = 1024;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private fg f19277e = null;

    public fn(eh ehVar, long j7, int i7) {
        this.f19274b = ehVar;
        this.f19275c = j7;
        this.f19273a = ((i7 & 4096) != 0 ? 256 : 16704) | i7;
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aL */
    public final fg trySplit() {
        if (!this.f19274b.hasNext()) {
            return null;
        }
        long j7 = this.f19275c;
        int iMin = j7 > 0 ? (int) Math.min(this.f19276d, j7) : this.f19276d;
        int[] iArrCopyOf = new int[iMin];
        int i7 = 0;
        while (i7 < iMin && this.f19274b.hasNext()) {
            iArrCopyOf[i7] = this.f19274b.nextInt();
            this.f19275c--;
            i7++;
        }
        if (iMin < this.f19276d && this.f19274b.hasNext()) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, this.f19276d);
            while (this.f19274b.hasNext() && i7 < this.f19276d) {
                iArrCopyOf[i7] = this.f19274b.nextInt();
                this.f19275c--;
                i7++;
            }
        }
        this.f19276d = Math.min(NTLMConstants.FLAG_UNIDENTIFIED_8, this.f19276d + 1024);
        int i8 = this.f19273a;
        di.a(iArrCopyOf, 0, i7);
        fi fiVar = new fi(iArrCopyOf, 0, i7, i8);
        if (this.f19274b.hasNext()) {
            return fiVar;
        }
        this.f19277e = fiVar;
        return fiVar.trySplit();
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19273a;
    }

    @Override // com.google.android.libraries.navigation.internal.afa.fg
    public final /* synthetic */ void d() {
        ff.c();
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        fg fgVar = this.f19277e;
        if (fgVar != null) {
            return fgVar.estimateSize();
        }
        if (!this.f19274b.hasNext()) {
            return 0L;
        }
        long j7 = this.f19275c;
        if (j7 >= 0) {
            return j7;
        }
        return Long.MAX_VALUE;
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        ff.a(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        d();
        return null;
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return ff.b(this, consumer);
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final void forEachRemaining(IntConsumer intConsumer) {
        fg fgVar = this.f19277e;
        if (fgVar != null) {
            fgVar.forEachRemaining(intConsumer);
            this.f19277e = null;
        }
        this.f19274b.forEachRemaining(intConsumer);
        this.f19275c = 0L;
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(IntConsumer intConsumer) {
        fg fgVar = this.f19277e;
        if (fgVar != null) {
            boolean zTryAdvance = fgVar.tryAdvance(intConsumer);
            if (!zTryAdvance) {
                this.f19277e = null;
            }
            return zTryAdvance;
        }
        if (!this.f19274b.hasNext()) {
            return false;
        }
        this.f19275c--;
        intConsumer.accept(this.f19274b.nextInt());
        return true;
    }
}
