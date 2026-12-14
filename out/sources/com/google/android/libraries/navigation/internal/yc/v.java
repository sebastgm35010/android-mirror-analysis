package com.google.android.libraries.navigation.internal.yc;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
class v extends o implements SortedMap {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    SortedSet f40230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ ae f40231e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ae aeVar, SortedMap sortedMap) {
        super(aeVar, sortedMap);
        this.f40231e = aeVar;
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return h().comparator();
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return h().firstKey();
    }

    public SortedMap h() {
        return (SortedMap) ((o) this).f40217a;
    }

    public SortedMap headMap(Object obj) {
        return new v(this.f40231e, h().headMap(obj));
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jx
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public SortedSet g() {
        return new w(this.f40231e, h());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.o, com.google.android.libraries.navigation.internal.yc.jx, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f40230d;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetG = g();
        this.f40230d = sortedSetG;
        return sortedSetG;
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return h().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new v(this.f40231e, h().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new v(this.f40231e, h().tailMap(obj));
    }
}
