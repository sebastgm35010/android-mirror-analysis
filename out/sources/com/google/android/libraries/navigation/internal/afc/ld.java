package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class ld extends kz implements Serializable, lb {
    private static final long serialVersionUID = -7046029254386353129L;

    protected ld(lb lbVar) {
        super(lbVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.kz, java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return this.f20099a.equals(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.kz, java.util.Collection
    public final int hashCode() {
        return this.f20099a.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.kz, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }
}
