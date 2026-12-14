package com.google.android.libraries.navigation.internal.aex;

import java.util.Arrays;
import java.util.Comparator;
import java.util.function.Consumer;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* JADX INFO: loaded from: classes4.dex */
final class bh implements bd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ak f18931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f18932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18933c = 1024;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private bd f18934d = null;

    public bh(ak akVar, long j7) {
        this.f18931a = akVar;
        this.f18932b = j7;
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    /* JADX INFO: renamed from: aK */
    public final bd trySplit() {
        if (!this.f18931a.hasNext()) {
            return null;
        }
        long j7 = this.f18932b;
        int iMin = j7 > 0 ? (int) Math.min(this.f18933c, j7) : this.f18933c;
        byte[] bArrCopyOf = new byte[iMin];
        int i7 = 0;
        while (i7 < iMin && this.f18931a.hasNext()) {
            bArrCopyOf[i7] = this.f18931a.c();
            this.f18932b--;
            i7++;
        }
        if (iMin < this.f18933c && this.f18931a.hasNext()) {
            bArrCopyOf = Arrays.copyOf(bArrCopyOf, this.f18933c);
            while (this.f18931a.hasNext() && i7 < this.f18933c) {
                bArrCopyOf[i7] = this.f18931a.c();
                this.f18932b--;
                i7++;
            }
        }
        this.f18933c = Math.min(NTLMConstants.FLAG_UNIDENTIFIED_8, this.f18933c + 1024);
        q.a(bArrCopyOf, 0, i7);
        bf bfVar = new bf(bArrCopyOf, 0, i7);
        if (this.f18931a.hasNext()) {
            return bfVar;
        }
        this.f18934d = bfVar;
        return bfVar.trySplit();
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return 16720;
    }

    @Override // com.google.android.libraries.navigation.internal.aex.bd
    public final /* synthetic */ y d() {
        return bc.d();
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        bd bdVar = this.f18934d;
        if (bdVar != null) {
            return bdVar.estimateSize();
        }
        if (!this.f18931a.hasNext()) {
            return 0L;
        }
        long j7 = this.f18932b;
        if (j7 >= 0) {
            return j7;
        }
        return Long.MAX_VALUE;
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        bc.b(this, consumer);
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Comparator getComparator() {
        return d();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return bc.c(this, consumer);
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ void forEachRemaining(Object obj) {
        ah ahVar = (ah) obj;
        bd bdVar = this.f18934d;
        if (bdVar != null) {
            bdVar.forEachRemaining(ahVar);
            this.f18934d = null;
        }
        this.f18931a.forEachRemaining(ahVar);
        this.f18932b = 0L;
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        ah ahVar = (ah) obj;
        bd bdVar = this.f18934d;
        if (bdVar != null) {
            boolean zTryAdvance = bdVar.tryAdvance(ahVar);
            if (zTryAdvance) {
                return zTryAdvance;
            }
            this.f18934d = null;
            return zTryAdvance;
        }
        if (!this.f18931a.hasNext()) {
            return false;
        }
        this.f18932b--;
        ahVar.c(this.f18931a.c());
        return true;
    }
}
