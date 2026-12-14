package org.slf4j.helpers;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
abstract class e implements i6.a, Serializable {
    private static final long serialVersionUID = 7535258609338176893L;

    e() {
    }

    @Override // i6.a
    public abstract String getName();

    protected Object readResolve() throws ObjectStreamException {
        return i6.b.j(getName());
    }
}
