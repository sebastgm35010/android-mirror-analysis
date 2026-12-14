package com.google.android.libraries.navigation.internal.yc;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class gt implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator f39953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Iterator f39954b = gs.f39951a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Iterator f39955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Deque f39956d;

    public gt(Iterator it) {
        this.f39955c = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        while (true) {
            Iterator it2 = this.f39954b;
            com.google.android.libraries.navigation.internal.ya.ar.q(it2);
            if (it2.hasNext()) {
                return true;
            }
            while (true) {
                Iterator it3 = this.f39955c;
                if (it3 != null && it3.hasNext()) {
                    it = this.f39955c;
                    break;
                }
                Deque deque = this.f39956d;
                if (deque == null || deque.isEmpty()) {
                    it = null;
                    break;
                }
                this.f39955c = (Iterator) this.f39956d.removeFirst();
            }
            this.f39955c = it;
            if (it == null) {
                return false;
            }
            Iterator it4 = (Iterator) it.next();
            this.f39954b = it4;
            if (it4 instanceof gt) {
                gt gtVar = (gt) it4;
                this.f39954b = gtVar.f39954b;
                if (this.f39956d == null) {
                    this.f39956d = new ArrayDeque();
                }
                this.f39956d.addFirst(this.f39955c);
                if (gtVar.f39956d != null) {
                    while (!gtVar.f39956d.isEmpty()) {
                        this.f39956d.addFirst((Iterator) gtVar.f39956d.removeLast());
                    }
                }
                this.f39955c = gtVar.f39955c;
            }
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Iterator it = this.f39954b;
        this.f39953a = it;
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        Iterator it = this.f39953a;
        if (it == null) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        it.remove();
        this.f39953a = null;
    }
}
