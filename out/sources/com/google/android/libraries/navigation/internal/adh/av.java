package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final av f15075a = new av(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final dy f15076b = new du();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15078d;

    private av() {
    }

    static int a(es esVar, int i7, Object obj) {
        int iU = ai.U(i7);
        if (esVar == es.f15292j) {
            ca.d((cy) obj);
            iU += iU;
        }
        et etVar = et.INT;
        int iY = 4;
        switch (esVar.ordinal()) {
            case 0:
                iY = 8;
                return iU + iY;
            case 1:
                return iU + iY;
            case 2:
                iY = ai.Y(((Long) obj).longValue());
                return iU + iY;
            case 3:
                iY = ai.Y(((Long) obj).longValue());
                return iU + iY;
            case 4:
                iY = ai.G(((Integer) obj).intValue());
                return iU + iY;
            case 5:
                iY = 8;
                return iU + iY;
            case 6:
                return iU + iY;
            case 7:
                ((Boolean) obj).booleanValue();
                iY = 1;
                return iU + iY;
            case 8:
                iY = obj instanceof x ? ai.C((x) obj) : ai.T((String) obj);
                return iU + iY;
            case 9:
                iY = ((cy) obj).p();
                return iU + iY;
            case 10:
                iY = obj instanceof ch ? ai.J((ch) obj) : ai.L((cy) obj);
                return iU + iY;
            case 11:
                iY = obj instanceof x ? ai.C((x) obj) : ai.K(((byte[]) obj).length);
                return iU + iY;
            case 12:
                iY = ai.W(((Integer) obj).intValue());
                return iU + iY;
            case 13:
                iY = obj instanceof bm ? ai.G(((bm) obj).a()) : ai.G(((Integer) obj).intValue());
                return iU + iY;
            case 14:
                return iU + iY;
            case 15:
                iY = 8;
                return iU + iY;
            case 16:
                iY = ai.P(((Integer) obj).intValue());
                return iU + iY;
            case 17:
                iY = ai.R(((Long) obj).longValue());
                return iU + iY;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    static void g(ai aiVar, es esVar, int i7, Object obj) throws IOException {
        if (esVar == es.f15292j) {
            cy cyVar = (cy) obj;
            ca.d(cyVar);
            aiVar.u(i7, 3);
            aiVar.ai(cyVar);
            aiVar.u(i7, 4);
            return;
        }
        aiVar.u(i7, esVar.f15303t);
        et etVar = et.INT;
        switch (esVar.ordinal()) {
            case 0:
                aiVar.af(((Double) obj).doubleValue());
                break;
            case 1:
                aiVar.ah(((Float) obj).floatValue());
                break;
            case 2:
                aiVar.y(((Long) obj).longValue());
                break;
            case 3:
                aiVar.y(((Long) obj).longValue());
                break;
            case 4:
                aiVar.n(((Integer) obj).intValue());
                break;
            case 5:
                aiVar.l(((Long) obj).longValue());
                break;
            case 6:
                aiVar.j(((Integer) obj).intValue());
                break;
            case 7:
                aiVar.ax(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof x)) {
                    aiVar.t((String) obj);
                } else {
                    aiVar.aA((x) obj);
                }
                break;
            case 9:
                aiVar.ai((cy) obj);
                break;
            case 10:
                aiVar.p((cy) obj);
                break;
            case 11:
                if (!(obj instanceof x)) {
                    byte[] bArr = (byte[]) obj;
                    aiVar.z(bArr, bArr.length);
                } else {
                    aiVar.aA((x) obj);
                }
                break;
            case 12:
                aiVar.w(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof bm)) {
                    aiVar.n(((Integer) obj).intValue());
                } else {
                    aiVar.n(((bm) obj).a());
                }
                break;
            case 14:
                aiVar.j(((Integer) obj).intValue());
                break;
            case 15:
                aiVar.l(((Long) obj).longValue());
                break;
            case 16:
                aiVar.ak(((Integer) obj).intValue());
                break;
            case 17:
                aiVar.am(((Long) obj).longValue());
                break;
        }
    }

    public static int j(bg bgVar, Object obj) {
        es esVarB = bgVar.b();
        int iA = bgVar.a();
        if (!bgVar.d()) {
            return a(esVarB, iA, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int iA2 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            iA2 += a(esVarB, iA, list.get(i7));
        }
        return iA2;
    }

    private static Object o(Object obj) {
        if (obj instanceof dd) {
            return ((dd) obj).e();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private static boolean p(Map.Entry entry) {
        bg bgVar = (bg) entry.getKey();
        if (bgVar.c() != et.MESSAGE) {
            return true;
        }
        if (!bgVar.d()) {
            return q(entry.getValue());
        }
        List list = (List) entry.getValue();
        int size = list.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (!q(list.get(i7))) {
                return false;
            }
        }
        return true;
    }

    private static boolean q(Object obj) {
        if (obj instanceof cz) {
            return ((cz) obj).al();
        }
        if (obj instanceof ch) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    private static final void r(bg bgVar, Object obj) {
        boolean z6;
        bgVar.b();
        ca.e(obj);
        es esVar = es.f15283a;
        et etVar = et.INT;
        switch (r0.f15302s) {
            case INT:
                z6 = obj instanceof Integer;
                if (z6) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bgVar.a()), bgVar.b().f15302s, obj.getClass().getName()));
            case LONG:
                z6 = obj instanceof Long;
                if (z6) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bgVar.a()), bgVar.b().f15302s, obj.getClass().getName()));
            case FLOAT:
                z6 = obj instanceof Float;
                if (z6) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bgVar.a()), bgVar.b().f15302s, obj.getClass().getName()));
            case DOUBLE:
                z6 = obj instanceof Double;
                if (z6) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bgVar.a()), bgVar.b().f15302s, obj.getClass().getName()));
            case BOOLEAN:
                z6 = obj instanceof Boolean;
                if (z6) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bgVar.a()), bgVar.b().f15302s, obj.getClass().getName()));
            case STRING:
                z6 = obj instanceof String;
                if (z6) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bgVar.a()), bgVar.b().f15302s, obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof x) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bgVar.a()), bgVar.b().f15302s, obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof bm)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bgVar.a()), bgVar.b().f15302s, obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof cy) || (obj instanceof ch)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bgVar.a()), bgVar.b().f15302s, obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bgVar.a()), bgVar.b().f15302s, obj.getClass().getName()));
        }
    }

    public final int b(Map.Entry entry) {
        int iV;
        int iU;
        bg bgVar = (bg) entry.getKey();
        Object value = entry.getValue();
        if (bgVar.c() != et.MESSAGE || bgVar.d()) {
            return j(bgVar, value);
        }
        if (value instanceof ch) {
            int iA = ((bg) entry.getKey()).a();
            int iU2 = ai.U(1);
            iV = iU2 + iU2 + ai.V(2, iA);
            iU = ai.I(3, (ch) value);
        } else {
            int iA2 = ((bg) entry.getKey()).a();
            int iU3 = ai.U(1);
            iV = iU3 + iU3 + ai.V(2, iA2);
            iU = ai.U(3) + ai.L((cy) value);
        }
        return iV + iU;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final av clone() {
        av avVar = new av();
        int iA = this.f15076b.a();
        for (int i7 = 0; i7 < iA; i7++) {
            Map.Entry entryE = this.f15076b.e(i7);
            avVar.m((bg) entryE.getKey(), entryE.getValue());
        }
        for (Map.Entry entry : this.f15076b.b()) {
            avVar.m((bg) entry.getKey(), entry.getValue());
        }
        avVar.f15078d = this.f15078d;
        return avVar;
    }

    public final Iterator d() {
        if (h()) {
            return Collections.emptyIterator();
        }
        return this.f15078d ? new cg(this.f15076b.entrySet().iterator()) : this.f15076b.entrySet().iterator();
    }

    public final void e() {
        if (this.f15077c) {
            return;
        }
        int iA = this.f15076b.a();
        for (int i7 = 0; i7 < iA; i7++) {
            Map.Entry entryE = this.f15076b.e(i7);
            if (entryE.getValue() instanceof bi) {
                ((bi) entryE.getValue()).C();
            }
        }
        dy dyVar = this.f15076b;
        if (!dyVar.f15255c) {
            for (int i8 = 0; i8 < dyVar.a(); i8++) {
                Map.Entry entryE2 = dyVar.e(i8);
                if (((bg) entryE2.getKey()).d()) {
                    entryE2.setValue(Collections.unmodifiableList((List) entryE2.getValue()));
                }
            }
            for (Map.Entry entry : dyVar.b()) {
                if (((bg) entry.getKey()).d()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        if (!dyVar.f15255c) {
            dyVar.f15254b = dyVar.f15254b.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(dyVar.f15254b);
            dyVar.f15256d = dyVar.f15256d.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(dyVar.f15256d);
            dyVar.f15255c = true;
        }
        this.f15077c = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof av) {
            return this.f15076b.equals(((av) obj).f15076b);
        }
        return false;
    }

    public final void f(Map.Entry entry) {
        cy cyVarV;
        bg bgVar = (bg) entry.getKey();
        Object value = entry.getValue();
        boolean z6 = value instanceof ch;
        if (bgVar.d()) {
            if (z6) {
                throw new IllegalStateException("Lazy fields can not be repeated");
            }
            Object objK = k(bgVar);
            List list = (List) value;
            int size = list.size();
            if (objK == null) {
                objK = new ArrayList(size);
            }
            List list2 = (List) objK;
            for (int i7 = 0; i7 < size; i7++) {
                list2.add(o(list.get(i7)));
            }
            this.f15076b.put(bgVar, objK);
            return;
        }
        if (bgVar.c() != et.MESSAGE) {
            if (z6) {
                throw new IllegalStateException("Lazy fields must be message-valued");
            }
            this.f15076b.put(bgVar, o(value));
            return;
        }
        Object objK2 = k(bgVar);
        if (objK2 == null) {
            this.f15076b.put(bgVar, o(value));
            if (z6) {
                this.f15078d = true;
                return;
            }
            return;
        }
        if (z6) {
            throw null;
        }
        if (objK2 instanceof dd) {
            cyVarV = bg.f();
        } else {
            cyVarV = bg.e(((cy) objK2).aH(), (cy) value).v();
        }
        this.f15076b.put(bgVar, cyVarV);
    }

    final boolean h() {
        return this.f15076b.isEmpty();
    }

    public final int hashCode() {
        return this.f15076b.hashCode();
    }

    public final boolean i() {
        int iA = this.f15076b.a();
        for (int i7 = 0; i7 < iA; i7++) {
            if (!p(this.f15076b.e(i7))) {
                return false;
            }
        }
        Iterator it = this.f15076b.b().iterator();
        while (it.hasNext()) {
            if (!p((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Object k(bg bgVar) {
        Object obj = this.f15076b.get(bgVar);
        if (!(obj instanceof ch)) {
            return obj;
        }
        throw null;
    }

    public final void l(bg bgVar, Object obj) {
        List arrayList;
        if (!bgVar.f15122d) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        r(bgVar, obj);
        Object objK = k(bgVar);
        if (objK == null) {
            arrayList = new ArrayList();
            this.f15076b.put(bgVar, arrayList);
        } else {
            arrayList = (List) objK;
        }
        arrayList.add(obj);
    }

    public final void m(bg bgVar, Object obj) {
        if (!bgVar.d()) {
            r(bgVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i7 = 0; i7 < size; i7++) {
                Object obj2 = list.get(i7);
                r(bgVar, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof ch) {
            this.f15078d = true;
        }
        this.f15076b.put(bgVar, obj);
    }

    public final boolean n(bg bgVar) {
        if (bgVar.f15122d) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f15076b.get(bgVar) != null;
    }

    private av(byte[] bArr) {
        e();
        e();
    }
}
