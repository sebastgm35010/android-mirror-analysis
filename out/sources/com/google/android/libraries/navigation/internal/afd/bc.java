package com.google.android.libraries.navigation.internal.afd;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Consumer;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
final class bc implements ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final aj f20131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f20132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20133c = 1024;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ay f20134d = null;

    public bc(aj ajVar, long j7) {
        this.f20131a = ajVar;
        this.f20132b = j7;
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aU */
    public final ay trySplit() {
        if (!this.f20131a.hasNext()) {
            return null;
        }
        long j7 = this.f20132b;
        int iMin = j7 > 0 ? (int) Math.min(this.f20133c, j7) : this.f20133c;
        short[] sArrCopyOf = new short[iMin];
        int i7 = 0;
        while (i7 < iMin && this.f20131a.hasNext()) {
            sArrCopyOf[i7] = this.f20131a.d();
            this.f20132b--;
            i7++;
        }
        if (iMin < this.f20133c && this.f20131a.hasNext()) {
            sArrCopyOf = Arrays.copyOf(sArrCopyOf, this.f20133c);
            while (this.f20131a.hasNext() && i7 < this.f20133c) {
                sArrCopyOf[i7] = this.f20131a.d();
                this.f20132b--;
                i7++;
            }
        }
        this.f20133c = Math.min(NTLMConstants.FLAG_UNIDENTIFIED_8, this.f20133c + 1024);
        p.a(sArrCopyOf, 0, i7);
        ba baVar = new ba(sArrCopyOf, 0, i7);
        if (this.f20131a.hasNext()) {
            return baVar;
        }
        this.f20134d = baVar;
        return baVar.trySplit();
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return 16720;
    }

    @Override // com.google.android.libraries.navigation.internal.afd.ay
    public final /* synthetic */ x d() {
        return ax.d();
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        ay ayVar = this.f20134d;
        if (ayVar != null) {
            return ayVar.estimateSize();
        }
        if (!this.f20131a.hasNext()) {
            return 0L;
        }
        long j7 = this.f20132b;
        if (j7 >= 0) {
            return j7;
        }
        return Long.MAX_VALUE;
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        ax.b(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        return d();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return ax.c(this, consumer);
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        ag agVar = (ag) obj;
        ay ayVar = this.f20134d;
        if (ayVar != null) {
            ayVar.forEachRemaining(agVar);
            this.f20134d = null;
        }
        this.f20131a.b(agVar);
        this.f20132b = 0L;
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        ag agVar = (ag) obj;
        ay ayVar = this.f20134d;
        if (ayVar != null) {
            boolean zTryAdvance = ayVar.tryAdvance(agVar);
            if (zTryAdvance) {
                return zTryAdvance;
            }
            this.f20134d = null;
            return zTryAdvance;
        }
        if (!this.f20131a.hasNext()) {
            return false;
        }
        this.f20132b--;
        agVar.d(this.f20131a.d());
        return true;
    }
}
