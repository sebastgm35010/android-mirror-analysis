package com.google.android.libraries.navigation.internal.yc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class mc {
    static mb a(Class cls, String str) {
        try {
            return new mb(cls.getDeclaredField(str));
        } catch (NoSuchFieldException e7) {
            throw new AssertionError(e7);
        }
    }

    static void b(Map map, ObjectInputStream objectInputStream, int i7) throws IOException, ClassNotFoundException {
        for (int i8 = 0; i8 < i7; i8++) {
            map.put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    static void c(jz jzVar, ObjectInputStream objectInputStream, int i7) throws IOException, ClassNotFoundException {
        for (int i8 = 0; i8 < i7; i8++) {
            Collection collectionC = jzVar.c(objectInputStream.readObject());
            int i9 = objectInputStream.readInt();
            for (int i10 = 0; i10 < i9; i10++) {
                collectionC.add(objectInputStream.readObject());
            }
        }
    }

    static void d(Map map, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    static void e(jz jzVar, ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(jzVar.w().size());
        for (Map.Entry entry : jzVar.w().entrySet()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeInt(((Collection) entry.getValue()).size());
            Iterator it = ((Collection) entry.getValue()).iterator();
            while (it.hasNext()) {
                objectOutputStream.writeObject(it.next());
            }
        }
    }
}
