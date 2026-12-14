package com.google.android.libraries.navigation.internal.cr;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ba implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f21697a;

    public ba(List list) {
        this.f21697a = list;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f21697a.iterator();
    }
}
