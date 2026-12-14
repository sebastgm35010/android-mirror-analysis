package com.google.android.libraries.navigation.internal.yc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class hj extends an implements Serializable, hk {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient hg f39998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public transient hg f39999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public transient Map f40000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public transient int f40001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public transient int f40002e;

    public hj() {
        this(12);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f40000c = new cc();
        int i7 = objectInputStream.readInt();
        for (int i8 = 0; i8 < i7; i8++) {
            t(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.f40001d);
        for (Map.Entry entry : u()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an, com.google.android.libraries.navigation.internal.yc.jz
    public final boolean A() {
        return this.f39998a == null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an, com.google.android.libraries.navigation.internal.yc.jz
    public final /* bridge */ /* synthetic */ boolean C(Object obj, Object obj2) {
        throw null;
    }

    public final hg a(Object obj, Object obj2, hg hgVar) {
        hg hgVar2 = new hg(obj, obj2);
        if (this.f39998a == null) {
            this.f39999b = hgVar2;
            this.f39998a = hgVar2;
            this.f40000c.put(obj, new hf(hgVar2));
            this.f40002e++;
        } else if (hgVar == null) {
            hg hgVar3 = this.f39999b;
            Objects.requireNonNull(hgVar3);
            hgVar3.f39982c = hgVar2;
            hgVar2.f39983d = this.f39999b;
            this.f39999b = hgVar2;
            hf hfVar = (hf) this.f40000c.get(obj);
            if (hfVar == null) {
                this.f40000c.put(obj, new hf(hgVar2));
                this.f40002e++;
            } else {
                hfVar.f39979c++;
                hg hgVar4 = hfVar.f39978b;
                hgVar4.f39984e = hgVar2;
                hgVar2.f39985f = hgVar4;
                hfVar.f39978b = hgVar2;
            }
        } else {
            hf hfVar2 = (hf) this.f40000c.get(obj);
            Objects.requireNonNull(hfVar2);
            hfVar2.f39979c++;
            hgVar2.f39983d = hgVar.f39983d;
            hgVar2.f39985f = hgVar.f39985f;
            hgVar2.f39982c = hgVar;
            hgVar2.f39984e = hgVar;
            hg hgVar5 = hgVar.f39985f;
            if (hgVar5 == null) {
                hfVar2.f39977a = hgVar2;
            } else {
                hgVar5.f39984e = hgVar2;
            }
            hg hgVar6 = hgVar.f39983d;
            if (hgVar6 == null) {
                this.f39998a = hgVar2;
            } else {
                hgVar6.f39982c = hgVar2;
            }
            hgVar.f39983d = hgVar2;
            hgVar.f39985f = hgVar2;
        }
        this.f40001d++;
        return hgVar2;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an, com.google.android.libraries.navigation.internal.yc.jz
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final List u() {
        return (List) super.u();
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final /* synthetic */ Collection c(Object obj) {
        return new gz(this, obj);
    }

    public final void e(Object obj) {
        gx.e(new hi(this, obj));
    }

    public final void f(hg hgVar) {
        hg hgVar2 = hgVar.f39983d;
        if (hgVar2 != null) {
            hgVar2.f39982c = hgVar.f39982c;
        } else {
            this.f39998a = hgVar.f39982c;
        }
        hg hgVar3 = hgVar.f39982c;
        if (hgVar3 != null) {
            hgVar3.f39983d = hgVar2;
        } else {
            this.f39999b = hgVar2;
        }
        if (hgVar.f39985f == null && hgVar.f39984e == null) {
            hf hfVar = (hf) this.f40000c.remove(hgVar.f39980a);
            Objects.requireNonNull(hfVar);
            hfVar.f39979c = 0;
            this.f40002e++;
        } else {
            hf hfVar2 = (hf) this.f40000c.get(hgVar.f39980a);
            Objects.requireNonNull(hfVar2);
            hfVar2.f39979c--;
            hg hgVar4 = hgVar.f39985f;
            if (hgVar4 == null) {
                hg hgVar5 = hgVar.f39984e;
                Objects.requireNonNull(hgVar5);
                hfVar2.f39977a = hgVar5;
            } else {
                hgVar4.f39984e = hgVar.f39984e;
            }
            hg hgVar6 = hgVar.f39984e;
            if (hgVar6 == null) {
                hg hgVar7 = hgVar.f39985f;
                Objects.requireNonNull(hgVar7);
                hfVar2.f39978b = hgVar7;
            } else {
                hgVar6.f39985f = hgVar.f39985f;
            }
        }
        this.f40001d--;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.hk
    /* JADX INFO: renamed from: g */
    public final List c(Object obj) {
        return new gz(this, obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final List d(Object obj) {
        List listUnmodifiableList = Collections.unmodifiableList(ht.c(new hi(this, obj)));
        e(obj);
        return listUnmodifiableList;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final int i() {
        return this.f40001d;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public final /* synthetic */ Collection j() {
        return new ha(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public final /* synthetic */ Collection k() {
        return new hd(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public final Iterator l() {
        throw null;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public final Map o() {
        return new ki(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an
    public final Set p() {
        return new hb(this);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final void q() {
        this.f39998a = null;
        this.f39999b = null;
        this.f40000c.clear();
        this.f40001d = 0;
        this.f40002e++;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.jz
    public final boolean s(Object obj) {
        return this.f40000c.containsKey(obj);
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an, com.google.android.libraries.navigation.internal.yc.jz
    public final boolean t(Object obj, Object obj2) {
        a(obj, obj2, null);
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.yc.an, com.google.android.libraries.navigation.internal.yc.jz
    public final /* bridge */ /* synthetic */ boolean y(Object obj, Object obj2) {
        throw null;
    }

    public hj(int i7) {
        this.f40000c = new by(i7);
    }

    public hj(jz jzVar) {
        this(jzVar.x().size());
        B(jzVar);
    }
}
