package com.google.android.libraries.navigation.internal.yc;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes4.dex */
final class ej extends ex {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient EnumMap f39857b;

    public ej(EnumMap enumMap) {
        this.f39857b = enumMap;
        com.google.android.libraries.navigation.internal.ya.ar.a(!enumMap.isEmpty());
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EnumSerializedForm");
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ex
    public final nj a() {
        return new jn(this.f39857b.entrySet().iterator());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez
    public final nj b() {
        return gx.a(this.f39857b.keySet().iterator());
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez
    public final boolean c() {
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f39857b.containsKey(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez, java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ej) {
            obj = ((ej) obj).f39857b;
        }
        return this.f39857b.equals(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ez, java.util.Map
    public final Object get(Object obj) {
        return this.f39857b.get(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f39857b.size();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.ex, com.google.android.libraries.navigation.internal.yc.ez
    public Object writeReplace() {
        return new ei(this.f39857b);
    }
}
