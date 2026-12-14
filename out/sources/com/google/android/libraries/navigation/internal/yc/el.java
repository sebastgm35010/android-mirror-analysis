package com.google.android.libraries.navigation.internal.yc;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collection;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes4.dex */
final class el extends fu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient EnumSet f39859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f39860b;

    public el(EnumSet enumSet) {
        this.f39859a = enumSet;
    }

    static fu h(EnumSet enumSet) {
        int size = enumSet.size();
        if (size != 0) {
            return size != 1 ? new el(enumSet) : new mm((Enum) go.e(enumSet));
        }
        return lx.f40159a;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f39859a.contains(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        if (collection instanceof el) {
            collection = ((el) collection).f39859a;
        }
        return this.f39859a.containsAll(collection);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: e */
    public final nj listIterator() {
        return gx.a(this.f39859a.iterator());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof el) {
            obj = ((el) obj).f39859a;
        }
        return this.f39859a.equals(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i7 = this.f39860b;
        if (i7 != 0) {
            return i7;
        }
        int iHashCode = this.f39859a.hashCode();
        this.f39860b = iHashCode;
        return iHashCode;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f39859a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f39859a.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return this.f39859a.toString();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return new ek(this.f39859a);
    }
}
