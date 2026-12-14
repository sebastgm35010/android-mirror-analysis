package com.google.android.libraries.navigation.internal.afb;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
final class hr implements hl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f19596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gs f19597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f19598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19599d = 1024;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private hl f19600e = null;

    public hr(gs gsVar, long j7, int i7) {
        this.f19597b = gsVar;
        this.f19598c = j7;
        this.f19596a = ((i7 & 4096) != 0 ? 256 : 16704) | i7;
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aO */
    public final hl trySplit() {
        if (!this.f19597b.hasNext()) {
            return null;
        }
        long j7 = this.f19598c;
        int iMin = j7 > 0 ? (int) Math.min(this.f19599d, j7) : this.f19599d;
        long[] jArrCopyOf = new long[iMin];
        int i7 = 0;
        while (i7 < iMin && this.f19597b.hasNext()) {
            jArrCopyOf[i7] = this.f19597b.nextLong();
            this.f19598c--;
            i7++;
        }
        if (iMin < this.f19599d && this.f19597b.hasNext()) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, this.f19599d);
            while (this.f19597b.hasNext() && i7 < this.f19599d) {
                jArrCopyOf[i7] = this.f19597b.nextLong();
                this.f19598c--;
                i7++;
            }
        }
        this.f19599d = Math.min(NTLMConstants.FLAG_UNIDENTIFIED_8, this.f19599d + 1024);
        int i8 = this.f19596a;
        fz.a(jArrCopyOf, 0, i7);
        hn hnVar = new hn(jArrCopyOf, 0, i7, i8);
        if (this.f19597b.hasNext()) {
            return hnVar;
        }
        this.f19600e = hnVar;
        return hnVar.trySplit();
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19596a;
    }

    @Override // com.google.android.libraries.navigation.internal.afb.hl
    public final /* synthetic */ gk d() {
        return hk.d();
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        hl hlVar = this.f19600e;
        if (hlVar != null) {
            return hlVar.estimateSize();
        }
        if (!this.f19597b.hasNext()) {
            return 0L;
        }
        long j7 = this.f19598c;
        if (j7 >= 0) {
            return j7;
        }
        return Long.MAX_VALUE;
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        hk.b(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        return d();
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return hk.c(this, consumer);
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final void forEachRemaining(LongConsumer longConsumer) {
        hl hlVar = this.f19600e;
        if (hlVar != null) {
            hlVar.forEachRemaining(longConsumer);
            this.f19600e = null;
        }
        this.f19597b.forEachRemaining(longConsumer);
        this.f19598c = 0L;
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(LongConsumer longConsumer) {
        hl hlVar = this.f19600e;
        if (hlVar != null) {
            boolean zTryAdvance = hlVar.tryAdvance(longConsumer);
            if (!zTryAdvance) {
                this.f19600e = null;
            }
            return zTryAdvance;
        }
        if (!this.f19597b.hasNext()) {
            return false;
        }
        this.f19598c--;
        longConsumer.accept(this.f19597b.nextLong());
        return true;
    }
}
