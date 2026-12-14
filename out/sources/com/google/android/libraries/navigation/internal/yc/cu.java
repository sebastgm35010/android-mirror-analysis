package com.google.android.libraries.navigation.internal.yc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.EnumMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class cu extends g {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient Class f39807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    transient Class f39808d;

    public cu(Class cls, Class cls2) {
        super(new EnumMap(cls), new EnumMap(cls2));
        this.f39807c = cls;
        this.f39808d = cls2;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        this.f39807c = (Class) object;
        Object object2 = objectInputStream.readObject();
        Objects.requireNonNull(object2);
        this.f39808d = (Class) object2;
        i(new EnumMap(this.f39807c), new EnumMap(this.f39808d));
        mc.b(this, objectInputStream, objectInputStream.readInt());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.f39807c);
        objectOutputStream.writeObject(this.f39808d);
        mc.d(this, objectOutputStream);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.g
    public final /* synthetic */ Object a(Object obj) {
        Enum r6 = (Enum) obj;
        com.google.android.libraries.navigation.internal.ya.ar.q(r6);
        return r6;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.g
    public final /* synthetic */ Object b(Object obj) {
        Enum r6 = (Enum) obj;
        com.google.android.libraries.navigation.internal.ya.ar.q(r6);
        return r6;
    }
}
