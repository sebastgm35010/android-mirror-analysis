package com.google.android.libraries.navigation.internal.yc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public final class aw extends ax {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient int f39745c;

    public aw() {
        super(new by(12));
        bo.d(3, "expectedValuesPerKey");
        this.f39745c = 3;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f39745c = 3;
        int i7 = objectInputStream.readInt();
        r(new by());
        mc.c(this, objectInputStream, i7);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        mc.e(this, objectOutputStream);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.j, com.google.android.libraries.navigation.internal.yc.ae
    public final /* bridge */ /* synthetic */ Collection a() {
        return new ArrayList(this.f39745c);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public /* bridge */ /* synthetic */ Collection v() {
        return super.v();
    }
}
