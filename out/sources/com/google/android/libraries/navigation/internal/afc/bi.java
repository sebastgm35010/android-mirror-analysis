package com.google.android.libraries.navigation.internal.afc;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import net.easyconn.carman.utils.TwinSpaceCacheUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class bi extends b implements Serializable, Cloneable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected transient Object[] f19654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected transient float[] f19655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected transient int f19656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected transient boolean f19657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected transient int f19658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected transient int f19659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final transient int f19660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected int f19661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected transient hd f19662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected transient com.google.android.libraries.navigation.internal.aez.l f19663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient bd f19664k;

    public bi() {
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(16, 0.75f);
        this.f19658e = iA;
        this.f19660g = iA;
        this.f19656c = iA - 1;
        this.f19659f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        int i7 = iA + 1;
        this.f19654a = new Object[i7];
        this.f19655b = new float[i7];
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        int i7;
        objectInputStream.defaultReadObject();
        int iA = com.google.android.libraries.navigation.internal.aew.e.a(this.f19661h, 0.75f);
        this.f19658e = iA;
        this.f19659f = com.google.android.libraries.navigation.internal.aew.e.d(iA, 0.75f);
        this.f19656c = iA - 1;
        int i8 = iA + 1;
        Object[] objArr = new Object[i8];
        this.f19654a = objArr;
        float[] fArr = new float[i8];
        this.f19655b = fArr;
        int i9 = this.f19661h;
        while (true) {
            int i10 = i9 - 1;
            if (i9 == 0) {
                return;
            }
            Object object = objectInputStream.readObject();
            float f7 = objectInputStream.readFloat();
            if (object == null) {
                i7 = this.f19658e;
                this.f19657d = true;
            } else {
                int iE = com.google.android.libraries.navigation.internal.aew.e.e(object.hashCode());
                int i11 = this.f19656c;
                while (true) {
                    i7 = iE & i11;
                    if (objArr[i7] != null) {
                        iE = i7 + 1;
                        i11 = this.f19656c;
                    }
                }
            }
            objArr[i7] = object;
            fArr[i7] = f7;
            i9 = i10;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object[] objArr = this.f19654a;
        float[] fArr = this.f19655b;
        aw awVar = new aw(this);
        objectOutputStream.defaultWriteObject();
        for (int i7 = this.f19661h; i7 != 0; i7--) {
            int iD = awVar.d();
            objectOutputStream.writeObject(objArr[iD]);
            objectOutputStream.writeFloat(fArr[iD]);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.a, com.google.android.libraries.navigation.internal.afc.am
    public final float a(Object obj, float f7) {
        int i7;
        if (obj == null) {
            i7 = this.f19657d ? this.f19658e : -(this.f19658e + 1);
        } else {
            Object[] objArr = this.f19654a;
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19656c;
            Object obj2 = objArr[iE];
            if (obj2 != null) {
                if (!obj.equals(obj2)) {
                    while (true) {
                        iE = (iE + 1) & this.f19656c;
                        Object obj3 = objArr[iE];
                        if (obj3 == null) {
                            i7 = -(iE + 1);
                        } else if (obj.equals(obj3)) {
                        }
                    }
                }
                i7 = iE;
            } else {
                i7 = -(iE + 1);
            }
        }
        if (i7 >= 0) {
            float[] fArr = this.f19655b;
            float f8 = fArr[i7];
            fArr[i7] = f7;
            return f8;
        }
        int i8 = (-i7) - 1;
        if (i8 == this.f19658e) {
            this.f19657d = true;
        }
        this.f19654a[i8] = obj;
        this.f19655b[i8] = f7;
        int i9 = this.f19661h;
        this.f19661h = i9 + 1;
        if (i9 < this.f19659f) {
            return 0.0f;
        }
        u(com.google.android.libraries.navigation.internal.aew.e.a(i9 + 2, 0.75f));
        return 0.0f;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.a, com.google.android.libraries.navigation.internal.afc.am
    public final float b(Object obj) {
        Object obj2;
        if (obj == null) {
            if (this.f19657d) {
                return r();
            }
            return 0.0f;
        }
        Object[] objArr = this.f19654a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19656c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return 0.0f;
        }
        if (obj.equals(obj3)) {
            return q(iE);
        }
        do {
            iE = (iE + 1) & this.f19656c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return 0.0f;
            }
        } while (!obj.equals(obj2));
        return q(iE);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.b, java.util.Map
    public final void clear() {
        if (this.f19661h == 0) {
            return;
        }
        this.f19661h = 0;
        this.f19657d = false;
        Arrays.fill(this.f19654a, (Object) null);
    }

    @Override // com.google.android.libraries.navigation.internal.afc.b, com.google.android.libraries.navigation.internal.afc.a, com.google.android.libraries.navigation.internal.aew.d
    public final boolean containsKey(Object obj) {
        Object obj2;
        if (obj == null) {
            return this.f19657d;
        }
        Object[] objArr = this.f19654a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19656c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return false;
        }
        if (!obj.equals(obj3)) {
            do {
                iE = (iE + 1) & this.f19656c;
                obj2 = objArr[iE];
                if (obj2 == null) {
                    return false;
                }
            } while (!obj.equals(obj2));
        }
        return true;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.b
    /* JADX INFO: renamed from: d */
    public final com.google.android.libraries.navigation.internal.aez.l values() {
        if (this.f19663j == null) {
            this.f19663j = new av(this);
        }
        return this.f19663j;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.b
    /* JADX INFO: renamed from: f */
    public final hd keySet() {
        if (this.f19662i == null) {
            this.f19662i = new ba(this);
        }
        return this.f19662i;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.b, java.util.Map
    public final int hashCode() {
        Object obj;
        int i7;
        int iS = s();
        int i8 = 0;
        int i9 = 0;
        int iFloatToRawIntBits = 0;
        while (iS != 0) {
            while (true) {
                obj = this.f19654a[i8];
                i7 = i8 + 1;
                if (obj != null) {
                    break;
                }
                i8 = i7;
            }
            if (this != obj) {
                iFloatToRawIntBits = obj.hashCode();
            }
            iS--;
            iFloatToRawIntBits ^= Float.floatToRawIntBits(this.f19655b[i8]);
            i9 += iFloatToRawIntBits;
            i8 = i7;
        }
        return this.f19657d ? i9 + Float.floatToRawIntBits(this.f19655b[this.f19658e]) : i9;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.b, java.util.Map
    public final boolean isEmpty() {
        return this.f19661h == 0;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.b, java.util.Map
    public final /* bridge */ /* synthetic */ Set keySet() {
        return keySet();
    }

    @Override // com.google.android.libraries.navigation.internal.afc.b, com.google.android.libraries.navigation.internal.afc.as
    public final boolean l(float f7) {
        float[] fArr = this.f19655b;
        Object[] objArr = this.f19654a;
        if (this.f19657d && Float.floatToIntBits(fArr[this.f19658e]) == Float.floatToIntBits(f7)) {
            return true;
        }
        int i7 = this.f19658e;
        while (i7 != 0) {
            i7--;
            if (objArr[i7] != null && Float.floatToIntBits(fArr[i7]) == Float.floatToIntBits(f7)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.am
    public final float o(Object obj) {
        Object obj2;
        if (obj == null) {
            if (this.f19657d) {
                return this.f19655b[this.f19658e];
            }
            return 0.0f;
        }
        Object[] objArr = this.f19654a;
        int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & this.f19656c;
        Object obj3 = objArr[iE];
        if (obj3 == null) {
            return 0.0f;
        }
        if (obj.equals(obj3)) {
            return this.f19655b[iE];
        }
        do {
            iE = (iE + 1) & this.f19656c;
            obj2 = objArr[iE];
            if (obj2 == null) {
                return 0.0f;
            }
        } while (!obj.equals(obj2));
        return this.f19655b[iE];
    }

    @Override // com.google.android.libraries.navigation.internal.afc.as
    public final /* bridge */ /* synthetic */ hd p() {
        if (this.f19664k == null) {
            this.f19664k = new bd(this);
        }
        return this.f19664k;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.b, java.util.Map
    public final void putAll(Map map) {
        int iMin = (int) Math.min(TwinSpaceCacheUtils.STORAGE_UNIT_G, Math.max(2L, com.google.android.libraries.navigation.internal.aew.e.h((long) Math.ceil((this.f19661h + map.size()) / 0.75f))));
        if (iMin > this.f19658e) {
            u(iMin);
        }
        if (map instanceof as) {
            gi giVarA = au.a((as) map);
            while (giVarA.hasNext()) {
                bc bcVar = (bc) giVarA.next();
                a(bcVar.getKey(), bcVar.a());
            }
            return;
        }
        int size = map.size();
        Iterator it = map.entrySet().iterator();
        while (size != 0) {
            size--;
            Map.Entry entry = (Map.Entry) it.next();
            al.b(this, entry.getKey(), (Float) entry.getValue());
        }
    }

    public final float q(int i7) {
        Object obj;
        float f7 = this.f19655b[i7];
        this.f19661h--;
        Object[] objArr = this.f19654a;
        loop0: while (true) {
            int i8 = (i7 + 1) & this.f19656c;
            while (true) {
                obj = objArr[i8];
                if (obj != null) {
                    int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode());
                    int i9 = this.f19656c;
                    int i10 = iE & i9;
                    if (i7 > i8) {
                        if (i7 >= i10 && i10 > i8) {
                            break;
                        }
                        i8 = (i8 + 1) & i9;
                    } else {
                        if (i7 >= i10 || i10 > i8) {
                            break;
                        }
                        i8 = (i8 + 1) & i9;
                    }
                } else {
                    break loop0;
                }
            }
            objArr[i7] = obj;
            float[] fArr = this.f19655b;
            fArr[i7] = fArr[i8];
            i7 = i8;
        }
        objArr[i7] = null;
        int i11 = this.f19658e;
        if (i11 > this.f19660g && this.f19661h < this.f19659f / 4 && i11 > 16) {
            u(i11 >> 1);
        }
        return f7;
    }

    public final float r() {
        this.f19657d = false;
        Object[] objArr = this.f19654a;
        int i7 = this.f19658e;
        objArr[i7] = null;
        float f7 = this.f19655b[i7];
        int i8 = this.f19661h - 1;
        this.f19661h = i8;
        if (i7 > this.f19660g && i8 < this.f19659f / 4 && i7 > 16) {
            u(i7 >> 1);
        }
        return f7;
    }

    public final int s() {
        return this.f19657d ? this.f19661h - 1 : this.f19661h;
    }

    @Override // com.google.android.libraries.navigation.internal.afc.a, com.google.android.libraries.navigation.internal.aew.d
    public final int size() {
        return this.f19661h;
    }

    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final bi clone() {
        try {
            bi biVar = (bi) super.clone();
            biVar.f19662i = null;
            biVar.f19663j = null;
            biVar.f19664k = null;
            biVar.f19657d = this.f19657d;
            biVar.f19654a = (Object[]) this.f19654a.clone();
            biVar.f19655b = (float[]) this.f19655b.clone();
            return biVar;
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    protected final void u(int i7) {
        Object obj;
        int i8 = i7 + 1;
        Object[] objArr = this.f19654a;
        float[] fArr = this.f19655b;
        Object[] objArr2 = new Object[i8];
        float[] fArr2 = new float[i8];
        int i9 = this.f19658e;
        int iS = s();
        while (true) {
            int i10 = i7 - 1;
            if (iS == 0) {
                fArr2[i7] = fArr[this.f19658e];
                this.f19658e = i7;
                this.f19656c = i10;
                this.f19659f = com.google.android.libraries.navigation.internal.aew.e.d(i7, 0.75f);
                this.f19654a = objArr2;
                this.f19655b = fArr2;
                return;
            }
            do {
                i9--;
                obj = objArr[i9];
            } while (obj == null);
            int iE = com.google.android.libraries.navigation.internal.aew.e.e(obj.hashCode()) & i10;
            if (objArr2[iE] != null) {
                do {
                    iE = (iE + 1) & i10;
                } while (objArr2[iE] != null);
            }
            objArr2[iE] = objArr[i9];
            fArr2[iE] = fArr[i9];
            iS--;
        }
    }

    @Override // com.google.android.libraries.navigation.internal.afc.b, java.util.Map
    public final /* bridge */ /* synthetic */ Collection values() {
        return values();
    }
}
