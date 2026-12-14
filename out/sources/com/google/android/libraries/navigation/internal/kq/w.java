package com.google.android.libraries.navigation.internal.kq;

import android.util.Log;
import androidx.collection.LongSparseArray;
import androidx.collection.SimpleArrayMap;
import com.google.android.libraries.navigation.internal.kz.ba;
import com.mapbox.search.result.SearchAddress;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes4.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f27797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SimpleArrayMap f27798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ al f27800e;

    protected w(al alVar, w wVar) {
        this(alVar, wVar.f27796a);
        synchronized (wVar.f27797b) {
            this.f27799d = wVar.f27799d;
            SimpleArrayMap simpleArrayMap = this.f27798c;
            this.f27798c = wVar.f27798c;
            wVar.f27798c = simpleArrayMap;
            wVar.f27799d = 0;
        }
    }

    public final void a(final long j7, final long j8, ad adVar) {
        if (adVar == null) {
            adVar = al.f27706b;
        }
        com.google.android.libraries.navigation.internal.ya.aa aaVar = new com.google.android.libraries.navigation.internal.ya.aa() { // from class: com.google.android.libraries.navigation.internal.kq.v
            @Override // com.google.android.libraries.navigation.internal.ya.aa
            public final Object a(Object obj) {
                Boolean bool = Boolean.FALSE;
                w wVar = this.f27793a;
                Object obj2 = wVar.f27797b;
                long j9 = j7;
                ad adVar2 = (ad) obj;
                synchronized (obj2) {
                    try {
                        LongSparseArray longSparseArray = (LongSparseArray) wVar.f27798c.get(adVar2);
                        if (longSparseArray == null) {
                            longSparseArray = new LongSparseArray();
                            wVar.f27798c.put(adVar2, longSparseArray);
                        }
                        int i7 = wVar.f27799d;
                        if (i7 < 50) {
                            wVar.f27799d = i7 + 1;
                            long[] jArr = (long[]) longSparseArray.get(j9);
                            long j10 = j8;
                            if (jArr == null) {
                                longSparseArray.put(j9, new long[]{j10});
                            } else {
                                jArr[0] = jArr[0] + j10;
                            }
                        } else if (i7 == 50) {
                            Log.isLoggable("Counters", 3);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return bool;
            }
        };
        ba.j(adVar);
        if (al.f27707c.equals(adVar)) {
            adVar = this.f27800e.f27714i;
        }
        ReentrantReadWriteLock.ReadLock lock = this.f27800e.f27709d.readLock();
        lock.lock();
        try {
            if (!this.f27800e.f27715j.contains(adVar)) {
                lock.unlock();
                ReentrantReadWriteLock.WriteLock writeLock = this.f27800e.f27709d.writeLock();
                writeLock.lock();
                lock.lock();
                try {
                    this.f27800e.f27715j.add(adVar);
                    writeLock.unlock();
                } catch (Throwable th) {
                    writeLock.unlock();
                    throw th;
                }
            }
            ((Boolean) aaVar.a(adVar)).booleanValue();
            Future future = this.f27800e.f27711f;
            lock.unlock();
            int i7 = this.f27800e.f27710e;
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AbstractCounter(");
        sb.append(this.f27796a);
        sb.append(")[");
        synchronized (this.f27797b) {
            for (int i7 = 0; i7 < this.f27798c.size(); i7++) {
                try {
                    LongSparseArray longSparseArray = (LongSparseArray) this.f27798c.valueAt(i7);
                    sb.append(this.f27798c.keyAt(i7));
                    sb.append(" -> [");
                    for (int i8 = 0; i8 < longSparseArray.size(); i8++) {
                        sb.append(longSparseArray.keyAt(i8));
                        sb.append(" = ");
                        sb.append(((long[]) longSparseArray.valueAt(i8))[0]);
                        sb.append(SearchAddress.SEPARATOR);
                    }
                    sb.append("], ");
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        sb.append("]");
        return sb.toString();
    }

    protected w(al alVar, String str) {
        this.f27800e = alVar;
        this.f27797b = new Object();
        this.f27798c = new SimpleArrayMap();
        Object[] objArr = {str};
        if (!alVar.f27713h.containsKey(str)) {
            this.f27796a = str;
            return;
        }
        throw new IllegalStateException(String.format("counter/histogram already exists: %s", objArr));
    }
}
