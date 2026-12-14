package com.google.android.libraries.navigation.internal.adh;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bh extends ap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final cy f15123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f15124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final cy f15125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bg f15126d;

    public bh(cy cyVar, Object obj, cy cyVar2, bg bgVar) {
        if (cyVar == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
        if (bgVar.f15121c == es.f15293k && cyVar2 == null) {
            throw new IllegalArgumentException("Null messageDefaultInstance");
        }
        this.f15123a = cyVar;
        this.f15124b = obj;
        this.f15125c = cyVar2;
        this.f15126d = bgVar;
    }

    public final int a() {
        return this.f15126d.f15120b;
    }

    public final es b() {
        return this.f15126d.f15121c;
    }

    public final Object c(Object obj) {
        bg bgVar = this.f15126d;
        if (!bgVar.f15122d) {
            return d(obj);
        }
        if (bgVar.c() != et.ENUM) {
            return obj;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) obj).iterator();
        while (it.hasNext()) {
            arrayList.add(d(it.next()));
        }
        return arrayList;
    }

    final Object d(Object obj) {
        if (this.f15126d.c() != et.ENUM) {
            return obj;
        }
        bg bgVar = this.f15126d;
        return bgVar.f15119a.a(((Integer) obj).intValue());
    }

    final Object e(Object obj) {
        return this.f15126d.c() == et.ENUM ? Integer.valueOf(((bm) obj).a()) : obj;
    }

    public final boolean f() {
        return this.f15126d.f15122d;
    }
}
