package com.google.android.libraries.navigation.internal.yc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class d extends g {
    private static final long serialVersionUID = 0;

    public d(Map map, g gVar) {
        super(map, gVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        this.f39918b = (g) object;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.f39918b);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.g
    public final Object a(Object obj) {
        return this.f39918b.b(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.g
    public final Object b(Object obj) {
        return this.f39918b.a(obj);
    }

    Object readResolve() {
        return this.f39918b.d();
    }
}
