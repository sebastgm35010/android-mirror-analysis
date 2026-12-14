package org.apache.mina.util;

import java.util.Collection;
import java.util.IdentityHashMap;

/* JADX INFO: loaded from: classes8.dex */
public class IdentityHashSet<E> extends MapBackedSet<E> {
    private static final long serialVersionUID = 6948202189467167147L;

    public IdentityHashSet() {
        super(new IdentityHashMap());
    }

    public IdentityHashSet(int i7) {
        super(new IdentityHashMap(i7));
    }

    public IdentityHashSet(Collection<E> collection) {
        super(new IdentityHashMap(), collection);
    }
}
