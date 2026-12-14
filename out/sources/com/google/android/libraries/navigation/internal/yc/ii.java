package com.google.android.libraries.navigation.internal.yc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes4.dex */
final class ii extends hw {
    private static final long serialVersionUID = 3;

    public ii(ij ijVar, ij ijVar2, com.google.android.libraries.navigation.internal.ya.y yVar, com.google.android.libraries.navigation.internal.ya.y yVar2, int i7, ConcurrentMap concurrentMap) {
        super(ijVar, ijVar2, yVar, i7, concurrentMap);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i7 = objectInputStream.readInt();
        hu huVar = new hu();
        int i8 = huVar.f40016b;
        com.google.android.libraries.navigation.internal.ya.ar.m(i8 == -1, "initial capacity was already set to %s", i8);
        com.google.android.libraries.navigation.internal.ya.ar.a(i7 >= 0);
        huVar.f40016b = i7;
        huVar.g(this.f40021a);
        huVar.h(this.f40022b);
        com.google.android.libraries.navigation.internal.ya.y yVar = huVar.f40020f;
        com.google.android.libraries.navigation.internal.ya.ar.o(yVar == null, "key equivalence was already set to %s", yVar);
        com.google.android.libraries.navigation.internal.ya.y yVar2 = this.f40023c;
        com.google.android.libraries.navigation.internal.ya.ar.q(yVar2);
        huVar.f40020f = yVar2;
        huVar.f40015a = true;
        int i9 = huVar.f40017c;
        com.google.android.libraries.navigation.internal.ya.ar.m(i9 == -1, "concurrency level was already set to %s", i9);
        int i10 = this.f40024d;
        com.google.android.libraries.navigation.internal.ya.ar.a(i10 > 0);
        huVar.f40017c = i10;
        this.f40025e = huVar.f();
        while (true) {
            Object object = objectInputStream.readObject();
            if (object == null) {
                return;
            } else {
                this.f40025e.put(object, objectInputStream.readObject());
            }
        }
    }

    private Object readResolve() {
        return this.f40025e;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.f40025e.size());
        for (Map.Entry entry : this.f40025e.entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
        objectOutputStream.writeObject(null);
    }
}
