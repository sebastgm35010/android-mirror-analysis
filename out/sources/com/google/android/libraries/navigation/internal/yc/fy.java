package com.google.android.libraries.navigation.internal.yc;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class fy<K, V> extends fo<K, V> implements md<K, V> {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient fu f39915a;
    private final transient fu<V> emptySet;

    public fy(ez ezVar, int i7) {
        super(ezVar, i7);
        this.emptySet = E(null);
    }

    private static fu E(Comparator comparator) {
        return comparator == null ? lx.f40159a : gh.F(comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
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
            fs fsVar = comparator == null ? new fs() : new gf(comparator);
            for (int i11 = 0; i11 < i10; i11++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                fsVar.c(object2);
            }
            fu fuVarI = fsVar.i();
            if (fuVarI.size() != i10) {
                throw new InvalidObjectException("Duplicate key-value pairs exist for key ".concat(String.valueOf(object)));
            }
            evVar.e(object, fuVarI);
            i8 += i10;
        }
        try {
            fm.f39901a.b(this, evVar.d());
            fm.f39902b.a(this, i8);
            fx.f39914a.b(this, E(comparator));
        } catch (IllegalArgumentException e7) {
            throw ((InvalidObjectException) new InvalidObjectException(e7.getMessage()).initCause(e7));
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        fu<V> fuVar = this.emptySet;
        objectOutputStream.writeObject(fuVar instanceof gh ? ((gh) fuVar).f39936a : null);
        mc.e(this, objectOutputStream);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.md
    @Deprecated
    public final /* bridge */ /* synthetic */ Set D(Object obj) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fo
    public final /* bridge */ /* synthetic */ eg a(Object obj) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fo, com.google.android.libraries.navigation.internal.yc.an, com.google.android.libraries.navigation.internal.yc.jz
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final fu u() {
        fu fuVar = this.f39915a;
        if (fuVar != null) {
            return fuVar;
        }
        fw fwVar = new fw(this);
        this.f39915a = fwVar;
        return fwVar;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fo, com.google.android.libraries.navigation.internal.yc.jz
    public final /* bridge */ /* synthetic */ Collection c(Object obj) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.fo, com.google.android.libraries.navigation.internal.yc.jz
    @Deprecated
    public final /* bridge */ /* synthetic */ Collection d(Object obj) {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.md
    /* JADX INFO: renamed from: g */
    public final /* bridge */ /* synthetic */ Set u() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.md
    /* JADX INFO: renamed from: h */
    public final /* bridge */ /* synthetic */ Set c(Object obj) {
        throw null;
    }
}
