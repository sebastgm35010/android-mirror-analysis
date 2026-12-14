package com.google.android.libraries.navigation.internal.afc;

import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
final class hb implements hj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f19922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f19923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f19924c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f19925d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f19926e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ hc f19927f;

    public hb(hc hcVar) {
        this.f19927f = hcVar;
        this.f19922a = 0;
        this.f19923b = hcVar.f19932d;
        this.f19924c = 0;
        this.f19925d = hcVar.f19931c;
        this.f19926e = false;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.hj
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ hj trySplit() {
        throw null;
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f19926e ? 1 : 65;
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        if (!this.f19926e) {
            return this.f19927f.f19935g - this.f19924c;
        }
        hc hcVar = this.f19927f;
        return Math.min(hcVar.f19935g - this.f19924c, ((long) ((((double) hcVar.a()) / ((double) this.f19927f.f19932d)) * ((double) (this.f19923b - this.f19922a)))) + (this.f19925d ? 1L : 0L));
    }

    @Override // java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        hc hcVar = this.f19927f;
        Object[] objArr = hcVar.f19929a;
        if (this.f19925d) {
            this.f19925d = false;
            consumer.accept(objArr[hcVar.f19932d]);
            this.f19924c++;
        }
        while (true) {
            int i7 = this.f19922a;
            if (i7 >= this.f19923b) {
                return;
            }
            Object obj = objArr[i7];
            if (obj != null) {
                consumer.accept(obj);
                this.f19924c++;
            }
            this.f19922a++;
        }
    }

    @Override // java.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        if (this.f19925d) {
            this.f19925d = false;
            this.f19924c++;
            hc hcVar = this.f19927f;
            consumer.accept(hcVar.f19929a[hcVar.f19932d]);
            return true;
        }
        Object[] objArr = this.f19927f.f19929a;
        while (true) {
            int i7 = this.f19922a;
            if (i7 >= this.f19923b) {
                return false;
            }
            int i8 = i7 + 1;
            Object obj = objArr[i7];
            if (obj != null) {
                this.f19924c++;
                this.f19922a = i8;
                consumer.accept(obj);
                return true;
            }
            this.f19922a = i8;
        }
    }

    @Override // java.util.Spliterator
    public final /* bridge */ /* synthetic */ Spliterator trySplit() {
        int i7;
        int i8 = this.f19923b;
        int i9 = this.f19922a;
        if (i9 >= i8 - 1 || (i7 = (i8 - i9) >> 1) <= 1) {
            return null;
        }
        int i10 = i7 + i9;
        hb hbVar = new hb(this.f19927f, i9, i10, this.f19925d);
        this.f19922a = i10;
        this.f19925d = false;
        this.f19926e = true;
        return hbVar;
    }

    public hb(hc hcVar, int i7, int i8, boolean z6) {
        this.f19927f = hcVar;
        this.f19924c = 0;
        this.f19922a = i7;
        this.f19923b = i8;
        this.f19925d = z6;
        this.f19926e = true;
    }
}
