package com.google.android.libraries.navigation.internal.yc;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
abstract class fb extends fu {
    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use EntrySetSerializedForm");
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = h().get(entry.getKey());
            if (obj2 != null && obj2.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.eg
    public final boolean f() {
        return h().c();
    }

    public abstract ez h();

    @Override // com.google.android.libraries.navigation.internal.yc.fu, java.util.Collection, java.util.Set
    public final int hashCode() {
        return h().hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu
    public final boolean i() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return h().size();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fu, com.google.android.libraries.navigation.internal.yc.eg
    public Object writeReplace() {
        return new fa(h());
    }
}
