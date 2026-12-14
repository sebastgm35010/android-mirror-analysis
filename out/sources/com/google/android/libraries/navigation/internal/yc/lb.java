package com.google.android.libraries.navigation.internal.yc;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class lb extends dh implements Serializable, Map {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f40118a;

    public lb(Map map) {
        com.google.android.libraries.navigation.internal.ya.ar.q(map);
        this.f40118a = map;
    }

    public static void b(Class cls, Object obj) {
        com.google.android.libraries.navigation.internal.ya.ar.q(cls);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    private Object writeReplace() {
        return new la(this.f40118a);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, java.util.Map
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object put(Class cls, Object obj) {
        b(cls, obj);
        return super.put(cls, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, com.google.android.libraries.navigation.internal.yc.dk
    protected final /* synthetic */ Object aF() {
        return this.f40118a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, java.util.Map
    public final Set entrySet() {
        return new kz(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh
    protected final Map f() {
        return this.f40118a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.dh, java.util.Map
    public final void putAll(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            b((Class) entry.getKey(), entry.getValue());
        }
        super.putAll(linkedHashMap);
    }
}
