package com.google.android.libraries.navigation.internal.yc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public final class ea extends eb {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient int f39850c;

    public ea() {
        super(new by(12));
        this.f39850c = 2;
        com.google.android.libraries.navigation.internal.ya.ar.a(true);
        this.f39850c = 2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f39850c = 2;
        int i7 = objectInputStream.readInt();
        r(new by(12));
        mc.c(this, objectInputStream, i7);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        mc.e(this, objectOutputStream);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.at, com.google.android.libraries.navigation.internal.yc.ae
    public final /* bridge */ /* synthetic */ Collection a() {
        return new ca(this.f39850c);
    }
}
