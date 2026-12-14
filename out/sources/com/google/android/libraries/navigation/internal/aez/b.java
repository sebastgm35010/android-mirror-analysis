package com.google.android.libraries.navigation.internal.aez;

import java.util.Set;
import java.util.Spliterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends a implements Cloneable, ai {
    protected b() {
    }

    @Override // com.google.android.libraries.navigation.internal.aez.a, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: a */
    public abstract v iterator();

    @Override // com.google.android.libraries.navigation.internal.aez.a, com.google.android.libraries.navigation.internal.aez.l
    /* JADX INFO: renamed from: b */
    public /* synthetic */ ao spliterator() {
        throw null;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (set.size() != size()) {
            return false;
        }
        return set instanceof ai ? f((ai) set) : containsAll(set);
    }

    @Override // com.google.android.libraries.navigation.internal.aez.a, com.google.android.libraries.navigation.internal.aez.l
    @Deprecated
    public final boolean g(float f7) {
        return k(f7);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        v it = iterator();
        int iFloatToRawIntBits = 0;
        for (int size = size(); size != 0; size--) {
            iFloatToRawIntBits += Float.floatToRawIntBits(it.a());
        }
        return iFloatToRawIntBits;
    }

    public boolean k(float f7) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.aez.a, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Spliterator spliterator() {
        return spliterator();
    }
}
