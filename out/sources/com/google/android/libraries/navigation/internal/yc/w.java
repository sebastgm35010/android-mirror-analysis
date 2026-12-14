package com.google.android.libraries.navigation.internal.yc;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes4.dex */
class w extends r implements SortedSet {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ae f40232c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(ae aeVar, SortedMap sortedMap) {
        super(aeVar, sortedMap);
        this.f40232c = aeVar;
    }

    public SortedMap b() {
        return (SortedMap) this.f40089d;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return b().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return b().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new w(this.f40232c, b().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return b().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new w(this.f40232c, b().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new w(this.f40232c, b().tailMap(obj));
    }
}
