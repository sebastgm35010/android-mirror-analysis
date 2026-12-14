package com.google.android.libraries.navigation.internal.yc;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class ac extends y implements Set {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ ae f39720f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac(ae aeVar, Object obj, Set set) {
        super(aeVar, obj, set, null);
        this.f39720f = aeVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.y, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zJ = ml.j((Set) this.f40237b, collection);
        if (zJ) {
            int size2 = this.f40237b.size();
            this.f39720f.f39723b += size2 - size;
            c();
        }
        return zJ;
    }
}
