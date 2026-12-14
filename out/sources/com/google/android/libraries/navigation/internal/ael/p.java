package com.google.android.libraries.navigation.internal.ael;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f18189a = g.b(Collections.emptySet());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f18190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f18191c;

    public p(List list, List list2) {
        this.f18190b = list;
        this.f18191c = list2;
    }

    @Override // com.google.android.libraries.navigation.internal.aff.a, com.google.android.libraries.navigation.internal.afe.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Set a() {
        List list = this.f18191c;
        int size = this.f18190b.size();
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = this.f18191c.size();
        for (int i7 = 0; i7 < size2; i7++) {
            Collection collection = (Collection) ((k) this.f18191c.get(i7)).a();
            size += collection.size();
            arrayList.add(collection);
        }
        HashSet hashSet = new HashSet(c.a(size));
        int size3 = this.f18190b.size();
        for (int i8 = 0; i8 < size3; i8++) {
            Object objA = ((k) this.f18190b.get(i8)).a();
            j.b(objA);
            hashSet.add(objA);
        }
        int size4 = arrayList.size();
        for (int i9 = 0; i9 < size4; i9++) {
            for (Object obj : (Collection) arrayList.get(i9)) {
                j.b(obj);
                hashSet.add(obj);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }
}
