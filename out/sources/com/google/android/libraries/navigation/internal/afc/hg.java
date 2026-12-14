package com.google.android.libraries.navigation.internal.afc;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class hg extends gh implements Serializable, hd {
    private static final long serialVersionUID = -7046029254386353129L;

    public hg(hd hdVar) {
        super(hdVar);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gh, java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return this.f19892a.equals(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gh, java.util.Collection
    public final int hashCode() {
        return this.f19892a.hashCode();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.gh, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException();
    }
}
