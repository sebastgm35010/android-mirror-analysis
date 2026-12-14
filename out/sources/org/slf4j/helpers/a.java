package org.slf4j.helpers;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends e implements i6.a {
    private static final long serialVersionUID = 9044267456635152283L;

    @Override // org.slf4j.helpers.e, i6.a
    public abstract /* bridge */ /* synthetic */ String getName();

    public String toString() {
        return getClass().getName() + "(" + getName() + ")";
    }
}
