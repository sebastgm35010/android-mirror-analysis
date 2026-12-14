package com.google.android.libraries.navigation.internal.yc;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class et extends fo implements hk {
    private static final long serialVersionUID = 0;

    public et(ez ezVar, int i7) {
        super(ezVar, i7);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i7 = objectInputStream.readInt();
        if (i7 < 0) {
            throw new InvalidObjectException(com.google.android.libraries.navigation.internal.b.b.b(i7, "Invalid key count "));
        }
        ev evVar = new ev();
        int i8 = 0;
        for (int i9 = 0; i9 < i7; i9++) {
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            int i10 = objectInputStream.readInt();
            if (i10 <= 0) {
                throw new InvalidObjectException(com.google.android.libraries.navigation.internal.b.b.b(i10, "Invalid value count "));
            }
            em emVar = new em();
            for (int i11 = 0; i11 < i10; i11++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                emVar.h(object2);
            }
            evVar.e(object, emVar.g());
            i8 += i10;
        }
        try {
            fm.f39901a.b(this, evVar.d());
            fm.f39902b.a(this, i8);
        } catch (IllegalArgumentException e7) {
            throw ((InvalidObjectException) new InvalidObjectException(e7.getMessage()).initCause(e7));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        mc.e(this, objectOutputStream);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.hk
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final er c(Object obj) {
        er erVar = (er) this.map.get(obj);
        if (erVar != null) {
            return erVar;
        }
        int i7 = er.f39868d;
        return lr.f40142a;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fo, com.google.android.libraries.navigation.internal.yc.jz
    @Deprecated
    public final /* bridge */ /* synthetic */ Collection d(Object obj) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.hk
    @Deprecated
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ List d(Object obj) {
        throw null;
    }
}
