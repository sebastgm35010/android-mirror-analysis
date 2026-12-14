package com.google.android.libraries.navigation.internal.adh;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class db<T> implements dr<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f15189a = new int[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Unsafe f15190b = em.l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f15191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object[] f15192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f15193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f15194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final cy f15195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f15196h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f15197i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f15198j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int[] f15199k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f15200l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f15201m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ef f15202n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final as f15203o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final de f15204p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ck f15205q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ct f15206r;

    private db(int[] iArr, Object[] objArr, int i7, int i8, cy cyVar, boolean z6, int[] iArr2, int i9, int i10, de deVar, ck ckVar, ef efVar, as asVar, ct ctVar) {
        this.f15191c = iArr;
        this.f15192d = objArr;
        this.f15193e = i7;
        this.f15194f = i8;
        this.f15197i = cyVar instanceof bi;
        this.f15196h = asVar != null && asVar.j(cyVar);
        this.f15198j = false;
        this.f15199k = iArr2;
        this.f15200l = i9;
        this.f15201m = i10;
        this.f15204p = deVar;
        this.f15205q = ckVar;
        this.f15202n = efVar;
        this.f15203o = asVar;
        this.f15195g = cyVar;
        this.f15206r = ctVar;
    }

    private final Object A(Object obj, int i7, Object obj2, ef efVar, Object obj3) {
        bo boVarY;
        int iP = p(i7);
        Object objJ = em.j(obj, w(v(i7)));
        if (objJ == null || (boVarY = y(i7)) == null) {
            return obj2;
        }
        Map mapC = ct.c(objJ);
        cq cqVarB = ct.b(B(i7));
        Iterator it = mapC.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!boVarY.a(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = efVar.c(obj3);
                }
                t tVar = new t(cr.a(cqVarB, entry.getKey(), entry.getValue()));
                try {
                    cr.b(tVar.f15335a, cqVarB, entry.getKey(), entry.getValue());
                    efVar.k(obj2, iP, tVar.a());
                    it.remove();
                } catch (IOException e7) {
                    throw new RuntimeException(e7);
                }
            }
        }
        return obj2;
    }

    private final Object B(int i7) {
        int i8 = i7 / 3;
        return this.f15192d[i8 + i8];
    }

    private final Object C(Object obj, int i7) {
        dr drVarZ = z(i7);
        long jW = w(v(i7));
        if (!Q(obj, i7)) {
            return drVarZ.e();
        }
        Object object = f15190b.getObject(obj, jW);
        if (T(object)) {
            return object;
        }
        Object objE = drVarZ.e();
        if (object != null) {
            drVarZ.g(objE, object);
        }
        return objE;
    }

    private final Object D(Object obj, int i7, int i8) {
        dr drVarZ = z(i8);
        if (!U(obj, i7, i8)) {
            return drVarZ.e();
        }
        Object object = f15190b.getObject(obj, w(v(i8)));
        if (T(object)) {
            return object;
        }
        Object objE = drVarZ.e();
        if (object != null) {
            drVarZ.g(objE, object);
        }
        return objE;
    }

    private static Field E(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private static void F(Object obj) {
        if (!T(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void G(Object obj, Object obj2, int i7) {
        if (Q(obj2, i7)) {
            long jW = w(v(i7));
            Unsafe unsafe = f15190b;
            Object object = unsafe.getObject(obj2, jW);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + p(i7) + " is present but null: " + obj2.toString());
            }
            dr drVarZ = z(i7);
            if (!Q(obj, i7)) {
                if (T(object)) {
                    Object objE = drVarZ.e();
                    drVarZ.g(objE, object);
                    unsafe.putObject(obj, jW, objE);
                } else {
                    unsafe.putObject(obj, jW, object);
                }
                J(obj, i7);
                return;
            }
            Object object2 = unsafe.getObject(obj, jW);
            if (!T(object2)) {
                Object objE2 = drVarZ.e();
                drVarZ.g(objE2, object2);
                unsafe.putObject(obj, jW, objE2);
                object2 = objE2;
            }
            drVarZ.g(object2, object);
        }
    }

    private final void H(Object obj, Object obj2, int i7) {
        int iP = p(i7);
        if (U(obj2, iP, i7)) {
            long jW = w(v(i7));
            Unsafe unsafe = f15190b;
            Object object = unsafe.getObject(obj2, jW);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + p(i7) + " is present but null: " + obj2.toString());
            }
            dr drVarZ = z(i7);
            if (!U(obj, iP, i7)) {
                if (T(object)) {
                    Object objE = drVarZ.e();
                    drVarZ.g(objE, object);
                    unsafe.putObject(obj, jW, objE);
                } else {
                    unsafe.putObject(obj, jW, object);
                }
                K(obj, iP, i7);
                return;
            }
            Object object2 = unsafe.getObject(obj, jW);
            if (!T(object2)) {
                Object objE2 = drVarZ.e();
                drVarZ.g(objE2, object2);
                unsafe.putObject(obj, jW, objE2);
                object2 = objE2;
            }
            drVarZ.g(object2, object);
        }
    }

    private final void I(Object obj, int i7, dl dlVar) throws IOException {
        if (P(i7)) {
            em.w(obj, w(i7), dlVar.v());
        } else if (this.f15197i) {
            em.w(obj, w(i7), dlVar.u());
        } else {
            em.w(obj, w(i7), dlVar.o());
        }
    }

    private final void J(Object obj, int i7) {
        int iS = s(i7);
        long j7 = 1048575 & iS;
        if (j7 == 1048575) {
            return;
        }
        em.u(obj, j7, (1 << (iS >>> 20)) | em.f(obj, j7));
    }

    private final void K(Object obj, int i7, int i8) {
        em.u(obj, s(i8) & 1048575, i7);
    }

    private final void L(Object obj, int i7, Object obj2) {
        f15190b.putObject(obj, w(v(i7)), obj2);
        J(obj, i7);
    }

    private final void M(Object obj, int i7, int i8, Object obj2) {
        f15190b.putObject(obj, w(v(i8)), obj2);
        K(obj, i7, i8);
    }

    private final void N(ev evVar, int i7, Object obj, int i8) throws IOException {
        if (obj != null) {
            cq cqVarB = ct.b(B(i8));
            Map mapA = ct.a(obj);
            aj ajVar = (aj) evVar;
            ai aiVar = ajVar.f15057a;
            for (Map.Entry entry : mapA.entrySet()) {
                ajVar.f15057a.u(i7, 2);
                ajVar.f15057a.w(cr.a(cqVarB, entry.getKey(), entry.getValue()));
                cr.b(ajVar.f15057a, cqVarB, entry.getKey(), entry.getValue());
            }
        }
    }

    private final boolean O(Object obj, Object obj2, int i7) {
        return Q(obj, i7) == Q(obj2, i7);
    }

    private static boolean P(int i7) {
        return (i7 & 536870912) != 0;
    }

    private final boolean Q(Object obj, int i7) {
        int iS = s(i7);
        long j7 = 1048575 & iS;
        if (j7 != 1048575) {
            return (em.f(obj, j7) & (1 << (iS >>> 20))) != 0;
        }
        int iV = v(i7);
        long jW = w(iV);
        switch (u(iV)) {
            case 0:
                return Double.doubleToRawLongBits(em.d(obj, jW)) != 0;
            case 1:
                return Float.floatToRawIntBits(em.e(obj, jW)) != 0;
            case 2:
                return em.h(obj, jW) != 0;
            case 3:
                return em.h(obj, jW) != 0;
            case 4:
                return em.f(obj, jW) != 0;
            case 5:
                return em.h(obj, jW) != 0;
            case 6:
                return em.f(obj, jW) != 0;
            case 7:
                return em.y(obj, jW);
            case 8:
                Object objJ = em.j(obj, jW);
                if (objJ instanceof String) {
                    return !((String) objJ).isEmpty();
                }
                if (objJ instanceof x) {
                    return !x.f15339b.equals(objJ);
                }
                throw new IllegalArgumentException();
            case 9:
                return em.j(obj, jW) != null;
            case 10:
                return !x.f15339b.equals(em.j(obj, jW));
            case 11:
                return em.f(obj, jW) != 0;
            case 12:
                return em.f(obj, jW) != 0;
            case 13:
                return em.f(obj, jW) != 0;
            case 14:
                return em.h(obj, jW) != 0;
            case 15:
                return em.f(obj, jW) != 0;
            case 16:
                return em.h(obj, jW) != 0;
            case 17:
                return em.j(obj, jW) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean R(Object obj, int i7, int i8, int i9, int i10) {
        if (i8 == 1048575) {
            return Q(obj, i7);
        }
        return (i9 & i10) != 0;
    }

    private static boolean S(Object obj, int i7, dr drVar) {
        return drVar.l(em.j(obj, w(i7)));
    }

    private static boolean T(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof bi) {
            return ((bi) obj).G();
        }
        return true;
    }

    private final boolean U(Object obj, int i7, int i8) {
        return em.f(obj, (long) (s(i8) & 1048575)) == i7;
    }

    private static boolean V(Object obj, long j7) {
        return ((Boolean) em.j(obj, j7)).booleanValue();
    }

    private static final int W(byte[] bArr, int i7, int i8, es esVar, Class cls, h hVar) throws IOException {
        int i9;
        es esVar2 = es.f15283a;
        switch (esVar.ordinal()) {
            case 0:
                i9 = i7 + 8;
                hVar.f15322c = Double.valueOf(i.a(bArr, i7));
                break;
            case 1:
                i9 = i7 + 4;
                hVar.f15322c = Float.valueOf(i.b(bArr, i7));
                break;
            case 2:
            case 3:
                int iP = i.p(bArr, i7, hVar);
                hVar.f15322c = Long.valueOf(hVar.f15321b);
                return iP;
            case 4:
            case 12:
            case 13:
                int iM = i.m(bArr, i7, hVar);
                hVar.f15322c = Integer.valueOf(hVar.f15320a);
                return iM;
            case 5:
            case 15:
                i9 = i7 + 8;
                hVar.f15322c = Long.valueOf(i.t(bArr, i7));
                break;
            case 6:
            case 14:
                i9 = i7 + 4;
                hVar.f15322c = Integer.valueOf(i.e(bArr, i7));
                break;
            case 7:
                int iP2 = i.p(bArr, i7, hVar);
                hVar.f15322c = Boolean.valueOf(hVar.f15321b != 0);
                return iP2;
            case 8:
                return i.k(bArr, i7, hVar);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return i.g(di.f15213a.a(cls), bArr, i7, i8, hVar);
            case 11:
                return i.d(bArr, i7, hVar);
            case 16:
                int iM2 = i.m(bArr, i7, hVar);
                hVar.f15322c = Integer.valueOf(ac.H(hVar.f15320a));
                return iM2;
            case 17:
                int iP3 = i.p(bArr, i7, hVar);
                hVar.f15322c = Long.valueOf(ac.I(hVar.f15321b));
                return iP3;
        }
        return i9;
    }

    private static final void X(int i7, Object obj, ev evVar) throws IOException {
        if (obj instanceof String) {
            evVar.s(i7, (String) obj);
        } else {
            evVar.b(i7, (x) obj);
        }
    }

    private static final void Y(ef efVar, Object obj, ev evVar) throws IOException {
        efVar.q(efVar.d(obj), evVar);
    }

    static eg d(Object obj) {
        bi biVar = (bi) obj;
        eg egVar = biVar.an;
        if (egVar != eg.f15265a) {
            return egVar;
        }
        eg egVar2 = new eg();
        biVar.an = egVar2;
        return egVar2;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0262  */
    /* JADX WARN: Code duplicated, block: B:125:0x0265  */
    /* JADX WARN: Code duplicated, block: B:128:0x027c  */
    /* JADX WARN: Code duplicated, block: B:130:0x0280  */
    /* JADX WARN: Code duplicated, block: B:167:0x0342  */
    /* JADX WARN: Code duplicated, block: B:182:0x0392  */
    /* JADX WARN: Code duplicated, block: B:185:0x0399  */
    static db m(cv cvVar, de deVar, ck ckVar, ef efVar, as asVar, ct ctVar) {
        int i7;
        int iCharAt;
        int iCharAt2;
        int i8;
        int i9;
        int i10;
        int[] iArr;
        int i11;
        int i12;
        int i13;
        char cCharAt;
        int i14;
        char cCharAt2;
        int i15;
        char cCharAt3;
        int i16;
        char cCharAt4;
        int i17;
        char cCharAt5;
        int i18;
        char cCharAt6;
        int i19;
        char cCharAt7;
        int i20;
        char cCharAt8;
        int i21;
        int i22;
        int i23;
        int i24;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i25;
        int i26;
        int i27;
        Field fieldE;
        int i28;
        char cCharAt9;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        Object obj;
        Field fieldE2;
        int i34;
        Object obj2;
        Field fieldE3;
        int i35;
        char cCharAt10;
        int i36;
        char cCharAt11;
        int i37;
        char cCharAt12;
        int i38;
        char cCharAt13;
        if (!(cvVar instanceof dk)) {
            throw null;
        }
        dk dkVar = (dk) cvVar;
        String str = dkVar.f15220b;
        int length = str.length();
        char c7 = 55296;
        if (str.charAt(0) >= 55296) {
            int i39 = 1;
            while (true) {
                i7 = i39 + 1;
                if (str.charAt(i39) < 55296) {
                    break;
                }
                i39 = i7;
            }
        } else {
            i7 = 1;
        }
        int i40 = i7 + 1;
        int iCharAt3 = str.charAt(i7);
        if (iCharAt3 >= 55296) {
            int i41 = iCharAt3 & 8191;
            int i42 = 13;
            while (true) {
                i38 = i40 + 1;
                cCharAt13 = str.charAt(i40);
                if (cCharAt13 < 55296) {
                    break;
                }
                i41 |= (cCharAt13 & 8191) << i42;
                i42 += 13;
                i40 = i38;
            }
            iCharAt3 = i41 | (cCharAt13 << i42);
            i40 = i38;
        }
        if (iCharAt3 == 0) {
            i10 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i8 = 0;
            i11 = 0;
            i9 = 0;
            iArr = f15189a;
            i12 = 0;
        } else {
            int i43 = i40 + 1;
            int iCharAt4 = str.charAt(i40);
            if (iCharAt4 >= 55296) {
                int i44 = iCharAt4 & 8191;
                int i45 = 13;
                while (true) {
                    i20 = i43 + 1;
                    cCharAt8 = str.charAt(i43);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt8 & 8191) << i45;
                    i45 += 13;
                    i43 = i20;
                }
                iCharAt4 = i44 | (cCharAt8 << i45);
                i43 = i20;
            }
            int i46 = i43 + 1;
            int iCharAt5 = str.charAt(i43);
            if (iCharAt5 >= 55296) {
                int i47 = iCharAt5 & 8191;
                int i48 = 13;
                while (true) {
                    i19 = i46 + 1;
                    cCharAt7 = str.charAt(i46);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt7 & 8191) << i48;
                    i48 += 13;
                    i46 = i19;
                }
                iCharAt5 = i47 | (cCharAt7 << i48);
                i46 = i19;
            }
            int i49 = i46 + 1;
            int iCharAt6 = str.charAt(i46);
            if (iCharAt6 >= 55296) {
                int i50 = iCharAt6 & 8191;
                int i51 = 13;
                while (true) {
                    i18 = i49 + 1;
                    cCharAt6 = str.charAt(i49);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt6 & 8191) << i51;
                    i51 += 13;
                    i49 = i18;
                }
                iCharAt6 = i50 | (cCharAt6 << i51);
                i49 = i18;
            }
            int i52 = i49 + 1;
            int iCharAt7 = str.charAt(i49);
            if (iCharAt7 >= 55296) {
                int i53 = iCharAt7 & 8191;
                int i54 = 13;
                while (true) {
                    i17 = i52 + 1;
                    cCharAt5 = str.charAt(i52);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt5 & 8191) << i54;
                    i54 += 13;
                    i52 = i17;
                }
                iCharAt7 = i53 | (cCharAt5 << i54);
                i52 = i17;
            }
            int i55 = i52 + 1;
            iCharAt = str.charAt(i52);
            if (iCharAt >= 55296) {
                int i56 = iCharAt & 8191;
                int i57 = 13;
                while (true) {
                    i16 = i55 + 1;
                    cCharAt4 = str.charAt(i55);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt4 & 8191) << i57;
                    i57 += 13;
                    i55 = i16;
                }
                iCharAt = i56 | (cCharAt4 << i57);
                i55 = i16;
            }
            int i58 = i55 + 1;
            iCharAt2 = str.charAt(i55);
            if (iCharAt2 >= 55296) {
                int i59 = iCharAt2 & 8191;
                int i60 = 13;
                while (true) {
                    i15 = i58 + 1;
                    cCharAt3 = str.charAt(i58);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt3 & 8191) << i60;
                    i60 += 13;
                    i58 = i15;
                }
                iCharAt2 = i59 | (cCharAt3 << i60);
                i58 = i15;
            }
            int i61 = i58 + 1;
            int iCharAt8 = str.charAt(i58);
            if (iCharAt8 >= 55296) {
                int i62 = iCharAt8 & 8191;
                int i63 = 13;
                while (true) {
                    i14 = i61 + 1;
                    cCharAt2 = str.charAt(i61);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i62 |= (cCharAt2 & 8191) << i63;
                    i63 += 13;
                    i61 = i14;
                }
                iCharAt8 = i62 | (cCharAt2 << i63);
                i61 = i14;
            }
            int i64 = i61 + 1;
            int iCharAt9 = str.charAt(i61);
            if (iCharAt9 >= 55296) {
                int i65 = iCharAt9 & 8191;
                int i66 = 13;
                while (true) {
                    i13 = i64 + 1;
                    cCharAt = str.charAt(i64);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i65 |= (cCharAt & 8191) << i66;
                    i66 += 13;
                    i64 = i13;
                }
                iCharAt9 = i65 | (cCharAt << i66);
                i64 = i13;
            }
            int i67 = iCharAt4 + iCharAt4 + iCharAt5;
            int[] iArr2 = new int[iCharAt9 + iCharAt2 + iCharAt8];
            i8 = iCharAt6;
            i9 = iCharAt9;
            i10 = i67;
            iArr = iArr2;
            i11 = iCharAt7;
            i12 = iCharAt4;
            i40 = i64;
        }
        Object[] objArr = dkVar.f15221c;
        cy cyVar = dkVar.f15219a;
        Unsafe unsafe = f15190b;
        Class<?> cls = cyVar.getClass();
        int i68 = i9 + iCharAt2;
        int i69 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr2 = new Object[i69];
        int i70 = i9;
        int i71 = i68;
        int i72 = 0;
        int i73 = 0;
        while (i40 < length) {
            int i74 = i40 + 1;
            int iCharAt10 = str.charAt(i40);
            if (iCharAt10 >= c7) {
                int i75 = iCharAt10 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i37 = i76 + 1;
                    cCharAt12 = str.charAt(i76);
                    if (cCharAt12 < c7) {
                        break;
                    }
                    i75 |= (cCharAt12 & 8191) << i77;
                    i77 += 13;
                    i76 = i37;
                }
                iCharAt10 = i75 | (cCharAt12 << i77);
                i21 = i37;
            } else {
                i21 = i74;
            }
            int i78 = i21 + 1;
            int iCharAt11 = str.charAt(i21);
            if (iCharAt11 >= c7) {
                int i79 = iCharAt11 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i36 = i80 + 1;
                    cCharAt11 = str.charAt(i80);
                    if (cCharAt11 < c7) {
                        break;
                    }
                    i79 |= (cCharAt11 & 8191) << i81;
                    i81 += 13;
                    i80 = i36;
                }
                iCharAt11 = i79 | (cCharAt11 << i81);
                i22 = i36;
            } else {
                i22 = i78;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i72] = i73;
                i72++;
            }
            int i82 = iCharAt11 & 255;
            int i83 = length;
            if (i82 >= 51) {
                int i84 = i22 + 1;
                int iCharAt12 = str.charAt(i22);
                char c8 = 55296;
                if (iCharAt12 >= 55296) {
                    int i85 = 13;
                    int i86 = iCharAt12 & 8191;
                    int i87 = i84;
                    while (true) {
                        i35 = i87 + 1;
                        cCharAt10 = str.charAt(i87);
                        if (cCharAt10 < c8) {
                            break;
                        }
                        i86 |= (cCharAt10 & 8191) << i85;
                        i85 += 13;
                        i87 = i35;
                        c8 = 55296;
                    }
                    iCharAt12 = i86 | (cCharAt10 << i85);
                    i31 = i35;
                } else {
                    i31 = i84;
                }
                int i88 = i31;
                int i89 = i82 - 51;
                if (i89 == 9 || i89 == 17) {
                    i23 = i8;
                    i32 = i10 + 1;
                    int i90 = i73 / 3;
                    objArr2[i90 + i90 + 1] = objArr[i10];
                } else {
                    if (i89 == 12) {
                        int i91 = iCharAt11 & 2048;
                        i23 = i8;
                        if (dkVar.c() == 1 || i91 != 0) {
                            i32 = i10 + 1;
                            int i92 = i73 / 3;
                            objArr2[i92 + i92 + 1] = objArr[i10];
                        }
                    } else {
                        i23 = i8;
                    }
                    int i93 = iCharAt11 & 2048;
                    i33 = iCharAt12 + iCharAt12;
                    obj = objArr[i33];
                    if (obj instanceof Field) {
                        fieldE2 = (Field) obj;
                    } else {
                        fieldE2 = E(cls, (String) obj);
                        objArr[i33] = fieldE2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldE2);
                    i34 = i33 + 1;
                    obj2 = objArr[i34];
                    if (obj2 instanceof Field) {
                        fieldE3 = (Field) obj2;
                    } else {
                        fieldE3 = E(cls, (String) obj2);
                        objArr[i34] = fieldE3;
                    }
                    i27 = iObjectFieldOffset3;
                    i24 = i10;
                    i26 = i93;
                    dkVar = dkVar;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE3);
                    i22 = i88;
                    str = str;
                    i25 = 0;
                }
                i10 = i32;
                int i94 = iCharAt11 & 2048;
                i33 = iCharAt12 + iCharAt12;
                obj = objArr[i33];
                if (obj instanceof Field) {
                    fieldE2 = (Field) obj;
                } else {
                    fieldE2 = E(cls, (String) obj);
                    objArr[i33] = fieldE2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldE2);
                i34 = i33 + 1;
                obj2 = objArr[i34];
                if (obj2 instanceof Field) {
                    fieldE3 = (Field) obj2;
                } else {
                    fieldE3 = E(cls, (String) obj2);
                    objArr[i34] = fieldE3;
                }
                i27 = iObjectFieldOffset4;
                i24 = i10;
                i26 = i94;
                dkVar = dkVar;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE3);
                i22 = i88;
                str = str;
                i25 = 0;
            } else {
                i23 = i8;
                i24 = i10 + 1;
                int i95 = iCharAt11 & 2048;
                Field fieldE4 = E(cls, (String) objArr[i10]);
                if (i82 == 9 || i82 == 17) {
                    dkVar = dkVar;
                    int i96 = i73 / 3;
                    objArr2[i96 + i96 + 1] = fieldE4.getType();
                } else {
                    if (i82 != 27) {
                        if (i82 == 49) {
                            i30 = i10 + 2;
                            i29 = 1;
                        } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                            dkVar = dkVar;
                            if (dkVar.c() == 1 || i95 != 0) {
                                i30 = i10 + 2;
                                int i97 = i73 / 3;
                                objArr2[i97 + i97 + 1] = objArr[i24];
                                i24 = i30;
                            }
                        } else if (i82 == 50) {
                            int i98 = i10 + 2;
                            int i99 = i70 + 1;
                            iArr[i70] = i73;
                            int i100 = i73 / 3;
                            int i101 = i100 + i100;
                            objArr2[i101] = objArr[i24];
                            if (i95 != 0) {
                                i24 = i10 + 3;
                                objArr2[i101 + 1] = objArr[i98];
                                i70 = i99;
                                dkVar = dkVar;
                            } else {
                                i24 = i98;
                                i70 = i99;
                                dkVar = dkVar;
                            }
                        } else {
                            dkVar = dkVar;
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE4);
                        iObjectFieldOffset2 = 1048575;
                        if ((iCharAt11 & 4096) != 0 || i82 > 17) {
                            i25 = 0;
                        } else {
                            int i102 = i22 + 1;
                            int iCharAt13 = str.charAt(i22);
                            if (iCharAt13 >= 55296) {
                                int i103 = iCharAt13 & 8191;
                                int i104 = 13;
                                while (true) {
                                    i28 = i102 + 1;
                                    cCharAt9 = str.charAt(i102);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i103 |= (cCharAt9 & 8191) << i104;
                                    i104 += 13;
                                    i102 = i28;
                                }
                                iCharAt13 = i103 | (cCharAt9 << i104);
                                i102 = i28;
                            }
                            int i105 = i12 + i12 + (iCharAt13 / 32);
                            Object obj3 = objArr[i105];
                            int i106 = i102;
                            if (obj3 instanceof Field) {
                                fieldE = (Field) obj3;
                            } else {
                                fieldE = E(cls, (String) obj3);
                                objArr[i105] = fieldE;
                            }
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldE);
                            i25 = iCharAt13 % 32;
                            i22 = i106;
                        }
                        if (i82 >= 18 && i82 <= 49) {
                            iArr[i71] = iObjectFieldOffset;
                            i71++;
                        }
                        i26 = i95;
                        i27 = iObjectFieldOffset;
                    } else {
                        i29 = 1;
                        i30 = i10 + 2;
                    }
                    int i107 = i73 / 3;
                    objArr2[i107 + i107 + i29] = objArr[i24];
                    i24 = i30;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE4);
                    iObjectFieldOffset2 = 1048575;
                    if ((iCharAt11 & 4096) != 0) {
                        i25 = 0;
                    } else {
                        i25 = 0;
                    }
                    if (i82 >= 18) {
                        iArr[i71] = iObjectFieldOffset;
                        i71++;
                    }
                    i26 = i95;
                    i27 = iObjectFieldOffset;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldE4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt11 & 4096) != 0) {
                    i25 = 0;
                } else {
                    i25 = 0;
                }
                if (i82 >= 18) {
                    iArr[i71] = iObjectFieldOffset;
                    i71++;
                }
                i26 = i95;
                i27 = iObjectFieldOffset;
            }
            int i108 = i73 + 1;
            iArr3[i73] = iCharAt10;
            int i109 = i73 + 2;
            Unsafe unsafe2 = unsafe;
            iArr3[i108] = (i26 != 0 ? Integer.MIN_VALUE : 0) | ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i82 << 20) | i27;
            i73 += 3;
            iArr3[i109] = (i25 << 20) | iObjectFieldOffset2;
            str = str;
            i40 = i22;
            length = i83;
            unsafe = unsafe2;
            dkVar = dkVar;
            i10 = i24;
            i11 = i11;
            i8 = i23;
            c7 = 55296;
        }
        int i110 = i11;
        cy cyVar2 = dkVar.f15219a;
        dkVar.c();
        return new db(iArr3, objArr2, i8, i110, cyVar2, false, iArr, i9, i68, deVar, ckVar, efVar, asVar, ctVar);
    }

    private static double n(Object obj, long j7) {
        return ((Double) em.j(obj, j7)).doubleValue();
    }

    private static float o(Object obj, long j7) {
        return ((Float) em.j(obj, j7)).floatValue();
    }

    private final int p(int i7) {
        return this.f15191c[i7];
    }

    private static int q(Object obj, long j7) {
        return ((Integer) em.j(obj, j7)).intValue();
    }

    private final int r(int i7) {
        if (i7 < this.f15193e || i7 > this.f15194f) {
            return -1;
        }
        return t(i7, 0);
    }

    private final int s(int i7) {
        return this.f15191c[i7 + 2];
    }

    private final int t(int i7, int i8) {
        int length = (this.f15191c.length / 3) - 1;
        while (i8 <= length) {
            int i9 = (length + i8) >>> 1;
            int i10 = i9 * 3;
            int iP = p(i10);
            if (i7 == iP) {
                return i10;
            }
            if (i7 < iP) {
                length = i9 - 1;
            } else {
                i8 = i9 + 1;
            }
        }
        return -1;
    }

    private static int u(int i7) {
        return (i7 >>> 20) & 255;
    }

    private final int v(int i7) {
        return this.f15191c[i7 + 1];
    }

    private static long w(int i7) {
        return i7 & 1048575;
    }

    private static long x(Object obj, long j7) {
        return ((Long) em.j(obj, j7)).longValue();
    }

    private final bo y(int i7) {
        int i8 = i7 / 3;
        return (bo) this.f15192d[i8 + i8 + 1];
    }

    private final dr z(int i7) {
        Object[] objArr = this.f15192d;
        int i8 = i7 / 3;
        int i9 = i8 + i8;
        dr drVar = (dr) objArr[i9];
        if (drVar != null) {
            return drVar;
        }
        dr drVarA = di.f15213a.a((Class) objArr[i9 + 1]);
        this.f15192d[i9] = drVarA;
        return drVarA;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:151:0x0363  */
    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final int a(Object obj) {
        int i7;
        int i8;
        int i9;
        int iAo;
        int iE;
        int size;
        int size2;
        int iJ;
        int iU;
        int iU2;
        int iU3;
        int iU4;
        int iU5;
        int iW;
        int iE2;
        Unsafe unsafe = f15190b;
        int i10 = 1048575;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (i13 < this.f15191c.length) {
            int iV = v(i13);
            int iU6 = u(iV);
            int iP = p(i13);
            int i15 = this.f15191c[i13 + 2];
            int i16 = i15 & i10;
            if (iU6 <= 17) {
                if (i16 != i11) {
                    i12 = i16 == i10 ? 0 : unsafe.getInt(obj, i16);
                    i11 = i16;
                }
                i7 = i11;
                i8 = i12;
                i9 = 1 << (i15 >>> 20);
            } else {
                i7 = i11;
                i8 = i12;
                i9 = 0;
            }
            long jW = w(iV);
            if (iU6 >= ax.J.Z) {
                int i17 = ax.W.Z;
            }
            switch (iU6) {
                case 0:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = ai.ao(iP);
                        i14 += iAo;
                    }
                    break;
                case 1:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = ai.ar(iP);
                        i14 += iAo;
                    }
                    break;
                case 2:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = ai.H(iP, unsafe.getLong(obj, jW));
                        i14 += iAo;
                    }
                    break;
                case 3:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = ai.X(iP, unsafe.getLong(obj, jW));
                        i14 += iAo;
                    }
                    break;
                case 4:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = ai.F(iP, unsafe.getInt(obj, jW));
                        i14 += iAo;
                    }
                    break;
                case 5:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = ai.aq(iP);
                        i14 += iAo;
                    }
                    break;
                case 6:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = ai.ap(iP);
                        i14 += iAo;
                    }
                    break;
                case 7:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = ai.an(iP);
                        i14 += iAo;
                    }
                    break;
                case 8:
                    if (R(obj, i13, i7, i8, i9)) {
                        Object object = unsafe.getObject(obj, jW);
                        iAo = object instanceof x ? ai.B(iP, (x) object) : ai.S(iP, (String) object);
                        i14 += iAo;
                    }
                    break;
                case 9:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = dt.f(iP, unsafe.getObject(obj, jW), z(i13));
                        i14 += iAo;
                    }
                    break;
                case 10:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = ai.B(iP, (x) unsafe.getObject(obj, jW));
                        i14 += iAo;
                    }
                    break;
                case 11:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = ai.V(iP, unsafe.getInt(obj, jW));
                        i14 += iAo;
                    }
                    break;
                case 12:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = ai.D(iP, unsafe.getInt(obj, jW));
                        i14 += iAo;
                    }
                    break;
                case 13:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = ai.as(iP);
                        i14 += iAo;
                    }
                    break;
                case 14:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = ai.at(iP);
                        i14 += iAo;
                    }
                    break;
                case 15:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = ai.O(iP, unsafe.getInt(obj, jW));
                        i14 += iAo;
                    }
                    break;
                case 16:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = ai.Q(iP, unsafe.getLong(obj, jW));
                        i14 += iAo;
                    }
                    break;
                case 17:
                    if (R(obj, i13, i7, i8, i9)) {
                        iAo = ai.E(iP, (cy) unsafe.getObject(obj, jW), z(i13));
                        i14 += iAo;
                    }
                    break;
                case 18:
                    iAo = dt.I(iP, (List) unsafe.getObject(obj, jW));
                    i14 += iAo;
                    break;
                case 19:
                    iAo = dt.H(iP, (List) unsafe.getObject(obj, jW));
                    i14 += iAo;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, jW);
                    ef efVar = dt.f15243a;
                    if (list.size() == 0) {
                        iU4 = 0;
                    } else {
                        iE = dt.e(list);
                        size = list.size() * ai.U(iP);
                        iU4 = iE + size;
                    }
                    i14 += iU4;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, jW);
                    ef efVar2 = dt.f15243a;
                    size2 = list2.size();
                    if (size2 == 0) {
                        iAo = 0;
                    } else {
                        iJ = dt.j(list2);
                        iU = ai.U(iP);
                        iAo = iJ + (size2 * iU);
                    }
                    i14 += iAo;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, jW);
                    ef efVar3 = dt.f15243a;
                    size2 = list3.size();
                    if (size2 == 0) {
                        iAo = 0;
                    } else {
                        iJ = dt.d(list3);
                        iU = ai.U(iP);
                        iAo = iJ + (size2 * iU);
                    }
                    i14 += iAo;
                    break;
                case 23:
                    iAo = dt.I(iP, (List) unsafe.getObject(obj, jW));
                    i14 += iAo;
                    break;
                case 24:
                    iAo = dt.H(iP, (List) unsafe.getObject(obj, jW));
                    i14 += iAo;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, jW);
                    ef efVar4 = dt.f15243a;
                    int size3 = list4.size();
                    if (size3 == 0) {
                        iAo = 0;
                    } else {
                        iAo = size3 * ai.an(iP);
                    }
                    i14 += iAo;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, jW);
                    ef efVar5 = dt.f15243a;
                    int size4 = list5.size();
                    if (size4 == 0) {
                        iU2 = 0;
                    } else {
                        iU2 = ai.U(iP) * size4;
                        if (list5 instanceof cj) {
                            cj cjVar = (cj) list5;
                            for (int i18 = 0; i18 < size4; i18++) {
                                Object objC = cjVar.c();
                                iU2 += objC instanceof x ? ai.C((x) objC) : ai.T((String) objC);
                            }
                        } else {
                            for (int i19 = 0; i19 < size4; i19++) {
                                Object obj2 = list5.get(i19);
                                iU2 += obj2 instanceof x ? ai.C((x) obj2) : ai.T((String) obj2);
                            }
                        }
                    }
                    i14 += iU2;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, jW);
                    dr drVarZ = z(i13);
                    ef efVar6 = dt.f15243a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        iU3 = 0;
                    } else {
                        iU3 = ai.U(iP) * size5;
                        for (int i20 = 0; i20 < size5; i20++) {
                            Object obj3 = list6.get(i20);
                            iU3 += obj3 instanceof ci ? ai.J((ci) obj3) : ai.M((cy) obj3, drVarZ);
                        }
                    }
                    i14 += iU3;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, jW);
                    ef efVar7 = dt.f15243a;
                    int size6 = list7.size();
                    if (size6 == 0) {
                        iU4 = 0;
                    } else {
                        iU4 = size6 * ai.U(iP);
                        for (int i21 = 0; i21 < list7.size(); i21++) {
                            iU4 += ai.C((x) list7.get(i21));
                        }
                    }
                    i14 += iU4;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, jW);
                    ef efVar8 = dt.f15243a;
                    size2 = list8.size();
                    if (size2 == 0) {
                        iAo = 0;
                    } else {
                        iJ = dt.i(list8);
                        iU = ai.U(iP);
                        iAo = iJ + (size2 * iU);
                    }
                    i14 += iAo;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, jW);
                    ef efVar9 = dt.f15243a;
                    size2 = list9.size();
                    if (size2 == 0) {
                        iAo = 0;
                    } else {
                        iJ = dt.a(list9);
                        iU = ai.U(iP);
                        iAo = iJ + (size2 * iU);
                    }
                    i14 += iAo;
                    break;
                case 31:
                    iAo = dt.H(iP, (List) unsafe.getObject(obj, jW));
                    i14 += iAo;
                    break;
                case 32:
                    iAo = dt.I(iP, (List) unsafe.getObject(obj, jW));
                    i14 += iAo;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, jW);
                    ef efVar10 = dt.f15243a;
                    size2 = list10.size();
                    if (size2 == 0) {
                        iAo = 0;
                    } else {
                        iJ = dt.g(list10);
                        iU = ai.U(iP);
                        iAo = iJ + (size2 * iU);
                    }
                    i14 += iAo;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, jW);
                    ef efVar11 = dt.f15243a;
                    size2 = list11.size();
                    if (size2 == 0) {
                        iAo = 0;
                    } else {
                        iJ = dt.h(list11);
                        iU = ai.U(iP);
                        iAo = iJ + (size2 * iU);
                    }
                    i14 += iAo;
                    break;
                case 35:
                    size = dt.c((List) unsafe.getObject(obj, jW));
                    if (size > 0) {
                        iU5 = ai.U(iP);
                        iW = ai.W(size);
                        iE = iU5 + iW;
                        iU4 = iE + size;
                        i14 += iU4;
                    }
                    break;
                case 36:
                    size = dt.b((List) unsafe.getObject(obj, jW));
                    if (size > 0) {
                        iU5 = ai.U(iP);
                        iW = ai.W(size);
                        iE = iU5 + iW;
                        iU4 = iE + size;
                        i14 += iU4;
                    }
                    break;
                case 37:
                    size = dt.e((List) unsafe.getObject(obj, jW));
                    if (size > 0) {
                        iU5 = ai.U(iP);
                        iW = ai.W(size);
                        iE = iU5 + iW;
                        iU4 = iE + size;
                        i14 += iU4;
                    }
                    break;
                case 38:
                    size = dt.j((List) unsafe.getObject(obj, jW));
                    if (size > 0) {
                        iU5 = ai.U(iP);
                        iW = ai.W(size);
                        iE = iU5 + iW;
                        iU4 = iE + size;
                        i14 += iU4;
                    }
                    break;
                case 39:
                    size = dt.d((List) unsafe.getObject(obj, jW));
                    if (size > 0) {
                        iU5 = ai.U(iP);
                        iW = ai.W(size);
                        iE = iU5 + iW;
                        iU4 = iE + size;
                        i14 += iU4;
                    }
                    break;
                case 40:
                    size = dt.c((List) unsafe.getObject(obj, jW));
                    if (size > 0) {
                        iU5 = ai.U(iP);
                        iW = ai.W(size);
                        iE = iU5 + iW;
                        iU4 = iE + size;
                        i14 += iU4;
                    }
                    break;
                case 41:
                    size = dt.b((List) unsafe.getObject(obj, jW));
                    if (size > 0) {
                        iU5 = ai.U(iP);
                        iW = ai.W(size);
                        iE = iU5 + iW;
                        iU4 = iE + size;
                        i14 += iU4;
                    }
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, jW);
                    ef efVar12 = dt.f15243a;
                    size = list12.size();
                    if (size > 0) {
                        iU5 = ai.U(iP);
                        iW = ai.W(size);
                        iE = iU5 + iW;
                        iU4 = iE + size;
                        i14 += iU4;
                    }
                    break;
                case 43:
                    size = dt.i((List) unsafe.getObject(obj, jW));
                    if (size > 0) {
                        iU5 = ai.U(iP);
                        iW = ai.W(size);
                        iE = iU5 + iW;
                        iU4 = iE + size;
                        i14 += iU4;
                    }
                    break;
                case 44:
                    size = dt.a((List) unsafe.getObject(obj, jW));
                    if (size > 0) {
                        iU5 = ai.U(iP);
                        iW = ai.W(size);
                        iE = iU5 + iW;
                        iU4 = iE + size;
                        i14 += iU4;
                    }
                    break;
                case 45:
                    size = dt.b((List) unsafe.getObject(obj, jW));
                    if (size > 0) {
                        iU5 = ai.U(iP);
                        iW = ai.W(size);
                        iE = iU5 + iW;
                        iU4 = iE + size;
                        i14 += iU4;
                    }
                    break;
                case 46:
                    size = dt.c((List) unsafe.getObject(obj, jW));
                    if (size > 0) {
                        iU5 = ai.U(iP);
                        iW = ai.W(size);
                        iE = iU5 + iW;
                        iU4 = iE + size;
                        i14 += iU4;
                    }
                    break;
                case 47:
                    size = dt.g((List) unsafe.getObject(obj, jW));
                    if (size > 0) {
                        iU5 = ai.U(iP);
                        iW = ai.W(size);
                        iE = iU5 + iW;
                        iU4 = iE + size;
                        i14 += iU4;
                    }
                    break;
                case 48:
                    size = dt.h((List) unsafe.getObject(obj, jW));
                    if (size > 0) {
                        iU5 = ai.U(iP);
                        iW = ai.W(size);
                        iE = iU5 + iW;
                        iU4 = iE + size;
                        i14 += iU4;
                    }
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj, jW);
                    dr drVarZ2 = z(i13);
                    ef efVar13 = dt.f15243a;
                    int size7 = list13.size();
                    if (size7 == 0) {
                        iE2 = 0;
                    } else {
                        iE2 = 0;
                        for (int i22 = 0; i22 < size7; i22++) {
                            iE2 += ai.E(iP, (cy) list13.get(i22), drVarZ2);
                        }
                    }
                    i14 += iE2;
                    break;
                case 50:
                    iAo = ct.d(iP, unsafe.getObject(obj, jW), B(i13));
                    i14 += iAo;
                    break;
                case 51:
                    if (U(obj, iP, i13)) {
                        iAo = ai.ao(iP);
                        i14 += iAo;
                    }
                    break;
                case 52:
                    if (U(obj, iP, i13)) {
                        iAo = ai.ar(iP);
                        i14 += iAo;
                    }
                    break;
                case 53:
                    if (U(obj, iP, i13)) {
                        iAo = ai.H(iP, x(obj, jW));
                        i14 += iAo;
                    }
                    break;
                case 54:
                    if (U(obj, iP, i13)) {
                        iAo = ai.X(iP, x(obj, jW));
                        i14 += iAo;
                    }
                    break;
                case 55:
                    if (U(obj, iP, i13)) {
                        iAo = ai.F(iP, q(obj, jW));
                        i14 += iAo;
                    }
                    break;
                case 56:
                    if (U(obj, iP, i13)) {
                        iAo = ai.aq(iP);
                        i14 += iAo;
                    }
                    break;
                case 57:
                    if (U(obj, iP, i13)) {
                        iAo = ai.ap(iP);
                        i14 += iAo;
                    }
                    break;
                case 58:
                    if (U(obj, iP, i13)) {
                        iAo = ai.an(iP);
                        i14 += iAo;
                    }
                    break;
                case 59:
                    if (U(obj, iP, i13)) {
                        Object object2 = unsafe.getObject(obj, jW);
                        iAo = object2 instanceof x ? ai.B(iP, (x) object2) : ai.S(iP, (String) object2);
                        i14 += iAo;
                    }
                    break;
                case 60:
                    if (U(obj, iP, i13)) {
                        iAo = dt.f(iP, unsafe.getObject(obj, jW), z(i13));
                        i14 += iAo;
                    }
                    break;
                case 61:
                    if (U(obj, iP, i13)) {
                        iAo = ai.B(iP, (x) unsafe.getObject(obj, jW));
                        i14 += iAo;
                    }
                    break;
                case 62:
                    if (U(obj, iP, i13)) {
                        iAo = ai.V(iP, q(obj, jW));
                        i14 += iAo;
                    }
                    break;
                case 63:
                    if (U(obj, iP, i13)) {
                        iAo = ai.D(iP, q(obj, jW));
                        i14 += iAo;
                    }
                    break;
                case 64:
                    if (U(obj, iP, i13)) {
                        iAo = ai.as(iP);
                        i14 += iAo;
                    }
                    break;
                case 65:
                    if (U(obj, iP, i13)) {
                        iAo = ai.at(iP);
                        i14 += iAo;
                    }
                    break;
                case 66:
                    if (U(obj, iP, i13)) {
                        iAo = ai.O(iP, q(obj, jW));
                        i14 += iAo;
                    }
                    break;
                case 67:
                    if (U(obj, iP, i13)) {
                        iAo = ai.Q(iP, x(obj, jW));
                        i14 += iAo;
                    }
                    break;
                case 68:
                    if (U(obj, iP, i13)) {
                        iAo = ai.E(iP, (cy) unsafe.getObject(obj, jW), z(i13));
                        i14 += iAo;
                    }
                    break;
            }
            i13 += 3;
            i11 = i7;
            i12 = i8;
            i10 = 1048575;
        }
        ef efVar14 = this.f15202n;
        int iA = i14 + efVar14.a(efVar14.d(obj));
        if (!this.f15196h) {
            return iA;
        }
        av avVarB = this.f15203o.b(obj);
        int iA2 = avVarB.f15076b.a();
        int iJ2 = 0;
        for (int i23 = 0; i23 < iA2; i23++) {
            Map.Entry entryE = avVarB.f15076b.e(i23);
            iJ2 += av.j((bg) entryE.getKey(), entryE.getValue());
        }
        for (Map.Entry entry : avVarB.f15076b.b()) {
            iJ2 += av.j((bg) entry.getKey(), entry.getValue());
        }
        return iA + iJ2;
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final int b(Object obj) {
        int i7;
        int iB;
        int i8;
        int i9 = 0;
        for (int i10 = 0; i10 < this.f15191c.length; i10 += 3) {
            int iV = v(i10);
            int iP = p(i10);
            long jW = w(iV);
            int iHashCode = 37;
            switch (u(iV)) {
                case 0:
                    i7 = i9 * 53;
                    iB = ca.b(Double.doubleToLongBits(em.d(obj, jW)));
                    i9 = i7 + iB;
                    break;
                case 1:
                    i7 = i9 * 53;
                    iB = Float.floatToIntBits(em.e(obj, jW));
                    i9 = i7 + iB;
                    break;
                case 2:
                    i7 = i9 * 53;
                    iB = ca.b(em.h(obj, jW));
                    i9 = i7 + iB;
                    break;
                case 3:
                    i7 = i9 * 53;
                    iB = ca.b(em.h(obj, jW));
                    i9 = i7 + iB;
                    break;
                case 4:
                    i7 = i9 * 53;
                    iB = em.f(obj, jW);
                    i9 = i7 + iB;
                    break;
                case 5:
                    i7 = i9 * 53;
                    iB = ca.b(em.h(obj, jW));
                    i9 = i7 + iB;
                    break;
                case 6:
                    i7 = i9 * 53;
                    iB = em.f(obj, jW);
                    i9 = i7 + iB;
                    break;
                case 7:
                    i7 = i9 * 53;
                    iB = ca.a(em.y(obj, jW));
                    i9 = i7 + iB;
                    break;
                case 8:
                    i7 = i9 * 53;
                    iB = ((String) em.j(obj, jW)).hashCode();
                    i9 = i7 + iB;
                    break;
                case 9:
                    i8 = i9 * 53;
                    Object objJ = em.j(obj, jW);
                    if (objJ != null) {
                        iHashCode = objJ.hashCode();
                    }
                    i9 = i8 + iHashCode;
                    break;
                case 10:
                    i7 = i9 * 53;
                    iB = em.j(obj, jW).hashCode();
                    i9 = i7 + iB;
                    break;
                case 11:
                    i7 = i9 * 53;
                    iB = em.f(obj, jW);
                    i9 = i7 + iB;
                    break;
                case 12:
                    i7 = i9 * 53;
                    iB = em.f(obj, jW);
                    i9 = i7 + iB;
                    break;
                case 13:
                    i7 = i9 * 53;
                    iB = em.f(obj, jW);
                    i9 = i7 + iB;
                    break;
                case 14:
                    i7 = i9 * 53;
                    iB = ca.b(em.h(obj, jW));
                    i9 = i7 + iB;
                    break;
                case 15:
                    i7 = i9 * 53;
                    iB = em.f(obj, jW);
                    i9 = i7 + iB;
                    break;
                case 16:
                    i7 = i9 * 53;
                    iB = ca.b(em.h(obj, jW));
                    i9 = i7 + iB;
                    break;
                case 17:
                    i8 = i9 * 53;
                    Object objJ2 = em.j(obj, jW);
                    if (objJ2 != null) {
                        iHashCode = objJ2.hashCode();
                    }
                    i9 = i8 + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i7 = i9 * 53;
                    iB = em.j(obj, jW).hashCode();
                    i9 = i7 + iB;
                    break;
                case 50:
                    i7 = i9 * 53;
                    iB = em.j(obj, jW).hashCode();
                    i9 = i7 + iB;
                    break;
                case 51:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = ca.b(Double.doubleToLongBits(n(obj, jW)));
                        i9 = i7 + iB;
                    }
                    break;
                case 52:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = Float.floatToIntBits(o(obj, jW));
                        i9 = i7 + iB;
                    }
                    break;
                case 53:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = ca.b(x(obj, jW));
                        i9 = i7 + iB;
                    }
                    break;
                case 54:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = ca.b(x(obj, jW));
                        i9 = i7 + iB;
                    }
                    break;
                case 55:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = q(obj, jW);
                        i9 = i7 + iB;
                    }
                    break;
                case 56:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = ca.b(x(obj, jW));
                        i9 = i7 + iB;
                    }
                    break;
                case 57:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = q(obj, jW);
                        i9 = i7 + iB;
                    }
                    break;
                case 58:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = ca.a(V(obj, jW));
                        i9 = i7 + iB;
                    }
                    break;
                case 59:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = ((String) em.j(obj, jW)).hashCode();
                        i9 = i7 + iB;
                    }
                    break;
                case 60:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = em.j(obj, jW).hashCode();
                        i9 = i7 + iB;
                    }
                    break;
                case 61:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = em.j(obj, jW).hashCode();
                        i9 = i7 + iB;
                    }
                    break;
                case 62:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = q(obj, jW);
                        i9 = i7 + iB;
                    }
                    break;
                case 63:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = q(obj, jW);
                        i9 = i7 + iB;
                    }
                    break;
                case 64:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = q(obj, jW);
                        i9 = i7 + iB;
                    }
                    break;
                case 65:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = ca.b(x(obj, jW));
                        i9 = i7 + iB;
                    }
                    break;
                case 66:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = q(obj, jW);
                        i9 = i7 + iB;
                    }
                    break;
                case 67:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = ca.b(x(obj, jW));
                        i9 = i7 + iB;
                    }
                    break;
                case 68:
                    if (U(obj, iP, i10)) {
                        i7 = i9 * 53;
                        iB = em.j(obj, jW).hashCode();
                        i9 = i7 + iB;
                    }
                    break;
            }
        }
        int iHashCode2 = (i9 * 53) + this.f15202n.d(obj).hashCode();
        return this.f15196h ? (iHashCode2 * 53) + this.f15203o.b(obj).hashCode() : iHashCode2;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 41841. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int c(java.lang.Object r34, byte[] r35, int r36, int r37, int r38, com.google.android.libraries.navigation.internal.adh.h r39) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 4184
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.navigation.internal.adh.db.c(java.lang.Object, byte[], int, int, int, com.google.android.libraries.navigation.internal.adh.h):int");
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final Object e() {
        return de.a(this.f15195g);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f A[SYNTHETIC] */
    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final void f(Object obj) {
        if (T(obj)) {
            if (obj instanceof bi) {
                bi biVar = (bi) obj;
                biVar.am = (biVar.am & Integer.MIN_VALUE) | Integer.MAX_VALUE;
                biVar.ak = 0;
                biVar.D();
            }
            int[] iArr = this.f15191c;
            for (int i7 = 0; i7 < iArr.length; i7 += 3) {
                int iV = v(i7);
                long jW = w(iV);
                int iU = u(iV);
                if (iU != 9) {
                    if (iU != 60 && iU != 68) {
                        switch (iU) {
                            case 17:
                                if (Q(obj, i7)) {
                                    z(i7).f(f15190b.getObject(obj, jW));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ck.b(obj, jW);
                                break;
                            case 50:
                                Unsafe unsafe = f15190b;
                                Object object = unsafe.getObject(obj, jW);
                                if (object != null) {
                                    ct.h(object);
                                    unsafe.putObject(obj, jW, object);
                                }
                                break;
                        }
                    } else if (U(obj, p(i7), i7)) {
                        z(i7).f(f15190b.getObject(obj, jW));
                    }
                } else if (Q(obj, i7)) {
                    z(i7).f(f15190b.getObject(obj, jW));
                }
            }
            this.f15202n.m(obj);
            if (this.f15196h) {
                this.f15203o.f(obj);
            }
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final void g(Object obj, Object obj2) {
        F(obj);
        obj2.getClass();
        for (int i7 = 0; i7 < this.f15191c.length; i7 += 3) {
            int iV = v(i7);
            long jW = w(iV);
            int iP = p(i7);
            switch (u(iV)) {
                case 0:
                    if (Q(obj2, i7)) {
                        em.s(obj, jW, em.d(obj2, jW));
                        J(obj, i7);
                    }
                    break;
                case 1:
                    if (Q(obj2, i7)) {
                        em.t(obj, jW, em.e(obj2, jW));
                        J(obj, i7);
                    }
                    break;
                case 2:
                    if (Q(obj2, i7)) {
                        em.v(obj, jW, em.h(obj2, jW));
                        J(obj, i7);
                    }
                    break;
                case 3:
                    if (Q(obj2, i7)) {
                        em.v(obj, jW, em.h(obj2, jW));
                        J(obj, i7);
                    }
                    break;
                case 4:
                    if (Q(obj2, i7)) {
                        em.u(obj, jW, em.f(obj2, jW));
                        J(obj, i7);
                    }
                    break;
                case 5:
                    if (Q(obj2, i7)) {
                        em.v(obj, jW, em.h(obj2, jW));
                        J(obj, i7);
                    }
                    break;
                case 6:
                    if (Q(obj2, i7)) {
                        em.u(obj, jW, em.f(obj2, jW));
                        J(obj, i7);
                    }
                    break;
                case 7:
                    if (Q(obj2, i7)) {
                        em.o(obj, jW, em.y(obj2, jW));
                        J(obj, i7);
                    }
                    break;
                case 8:
                    if (Q(obj2, i7)) {
                        em.w(obj, jW, em.j(obj2, jW));
                        J(obj, i7);
                    }
                    break;
                case 9:
                    G(obj, obj2, i7);
                    break;
                case 10:
                    if (Q(obj2, i7)) {
                        em.w(obj, jW, em.j(obj2, jW));
                        J(obj, i7);
                    }
                    break;
                case 11:
                    if (Q(obj2, i7)) {
                        em.u(obj, jW, em.f(obj2, jW));
                        J(obj, i7);
                    }
                    break;
                case 12:
                    if (Q(obj2, i7)) {
                        em.u(obj, jW, em.f(obj2, jW));
                        J(obj, i7);
                    }
                    break;
                case 13:
                    if (Q(obj2, i7)) {
                        em.u(obj, jW, em.f(obj2, jW));
                        J(obj, i7);
                    }
                    break;
                case 14:
                    if (Q(obj2, i7)) {
                        em.v(obj, jW, em.h(obj2, jW));
                        J(obj, i7);
                    }
                    break;
                case 15:
                    if (Q(obj2, i7)) {
                        em.u(obj, jW, em.f(obj2, jW));
                        J(obj, i7);
                    }
                    break;
                case 16:
                    if (Q(obj2, i7)) {
                        em.v(obj, jW, em.h(obj2, jW));
                        J(obj, i7);
                    }
                    break;
                case 17:
                    G(obj, obj2, i7);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    ck.c(obj, obj2, jW);
                    break;
                case 50:
                    ef efVar = dt.f15243a;
                    em.w(obj, jW, ct.f(em.j(obj, jW), em.j(obj2, jW)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (U(obj2, iP, i7)) {
                        em.w(obj, jW, em.j(obj2, jW));
                        K(obj, iP, i7);
                    }
                    break;
                case 60:
                    H(obj, obj2, i7);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (U(obj2, iP, i7)) {
                        em.w(obj, jW, em.j(obj2, jW));
                        K(obj, iP, i7);
                    }
                    break;
                case 68:
                    H(obj, obj2, i7);
                    break;
            }
        }
        dt.n(this.f15202n, obj, obj2);
        if (this.f15196h) {
            dt.m(this.f15203o, obj, obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:254:0x08da A[Catch: all -> 0x0905, TryCatch #0 {all -> 0x0905, blocks: (B:252:0x08d5, B:254:0x08da, B:255:0x08df), top: B:278:0x08d5 }] */
    /* JADX WARN: Code duplicated, block: B:260:0x08ed A[LOOP:2: B:258:0x08e9->B:260:0x08ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:262:0x0901  */
    /* JADX WARN: Code duplicated, block: B:270:0x0910 A[LOOP:3: B:268:0x090c->B:270:0x0910, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:272:0x0924  */
    /* JADX WARN: Code duplicated, block: B:322:0x0361 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x08e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:424:? A[RETURN, SYNTHETIC] */
    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final void h(Object obj, dl dlVar, ar arVar) throws Throwable {
        Object obj2;
        Object obj3;
        ef efVar;
        int i7;
        Object objA;
        Object objA2;
        ef efVar2;
        ef efVar3;
        Object obj4;
        ar arVar2;
        dl dlVar2;
        as asVar;
        int i8;
        ef efVar4;
        Object obj5;
        Object obj6 = obj;
        dl dlVar3 = dlVar;
        ar arVar3 = arVar;
        arVar.getClass();
        F(obj);
        ef efVar5 = this.f15202n;
        as asVar2 = this.f15203o;
        Object objC = null;
        av avVar = null;
        while (true) {
            try {
                int iC = dlVar.c();
                int iR = r(iC);
                int i9 = Integer.MAX_VALUE;
                if (iR >= 0) {
                    efVar2 = efVar5;
                    obj3 = obj6;
                    try {
                        int iV = v(iR);
                        try {
                            int i10 = 2;
                            int i11 = 1;
                            switch (u(iV)) {
                                case 0:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    em.s(obj3, w(iV), dlVar.a());
                                    J(obj3, iR);
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 1:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    em.t(obj3, w(iV), dlVar.b());
                                    J(obj3, iR);
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 2:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    em.v(obj3, w(iV), dlVar.k());
                                    J(obj3, iR);
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 3:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    em.v(obj3, w(iV), dlVar.n());
                                    J(obj3, iR);
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 4:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    em.u(obj3, w(iV), dlVar.f());
                                    J(obj3, iR);
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 5:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    em.v(obj3, w(iV), dlVar.j());
                                    J(obj3, iR);
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 6:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    em.u(obj3, w(iV), dlVar.e());
                                    J(obj3, iR);
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 7:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    em.o(obj3, w(iV), dlVar.O());
                                    J(obj3, iR);
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 8:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    I(obj3, iV, dlVar2);
                                    J(obj3, iR);
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 9:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    cy cyVar = (cy) C(obj3, iR);
                                    dlVar2.x(cyVar, z(iR), arVar2);
                                    L(obj3, iR, cyVar);
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 10:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    em.w(obj3, w(iV), dlVar.o());
                                    J(obj3, iR);
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 11:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    em.u(obj3, w(iV), dlVar.i());
                                    J(obj3, iR);
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 12:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    asVar = asVar2;
                                    int iD = dlVar.d();
                                    bo boVarY = y(iR);
                                    if (boVarY == null || boVarY.a(iD)) {
                                        efVar = efVar2;
                                        em.u(obj3, w(iV), iD);
                                        J(obj3, iR);
                                        objC = obj2;
                                    } else {
                                        efVar = efVar2;
                                        try {
                                            objC = dt.l(obj3, iC, iD, obj2, efVar);
                                            break;
                                        } catch (cb unused) {
                                            objC = obj2;
                                            try {
                                                efVar.s();
                                                if (objC == null) {
                                                    objC = efVar.c(obj3);
                                                }
                                                if (!efVar.r(objC, dlVar2, 0)) {
                                                    objA2 = objC;
                                                    for (i8 = this.f15200l; i8 < this.f15201m; i8++) {
                                                        objA2 = A(obj, this.f15199k[i8], objA2, efVar, obj);
                                                    }
                                                    if (objA2 != null) {
                                                        efVar.n(obj3, objA2);
                                                    }
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            objC = obj2;
                                            objA = objC;
                                            for (i7 = this.f15200l; i7 < this.f15201m; i7++) {
                                                objA = A(obj, this.f15199k[i7], objA, efVar, obj);
                                            }
                                            if (objA != null) {
                                                efVar.n(obj3, objA);
                                            }
                                            throw th;
                                        }
                                    }
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 13:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    em.u(obj3, w(iV), dlVar.g());
                                    J(obj3, iR);
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 14:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    em.v(obj3, w(iV), dlVar.l());
                                    J(obj3, iR);
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 15:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    em.u(obj3, w(iV), dlVar.h());
                                    J(obj3, iR);
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 16:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    em.v(obj3, w(iV), dlVar.m());
                                    J(obj3, iR);
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 17:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    cy cyVar2 = (cy) C(obj3, iR);
                                    dlVar2.w(cyVar2, z(iR), arVar2);
                                    L(obj3, iR, cyVar2);
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 18:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.z(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 19:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.D(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 20:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.F(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 21:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.M(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 22:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.E(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 23:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.C(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 24:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.B(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 25:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.y(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 26:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    if (P(iV)) {
                                        ((ad) dlVar2).K(ck.d(obj3, w(iV)), true);
                                    } else {
                                        ((ad) dlVar2).K(ck.d(obj3, w(iV)), false);
                                    }
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 27:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dr drVarZ = z(iR);
                                    List listD = ck.d(obj3, w(iV));
                                    int i12 = ((ad) dlVar2).f15043b;
                                    if (eu.b(i12) != 2) {
                                        throw new cb();
                                    }
                                    while (true) {
                                        listD.add(((ad) dlVar2).s(drVarZ, arVar2));
                                        if (!((ad) dlVar2).f15042a.C() && ((ad) dlVar2).f15044c == 0) {
                                            int iM = ((ad) dlVar2).f15042a.m();
                                            if (iM != i12) {
                                                ((ad) dlVar2).f15044c = iM;
                                            }
                                        }
                                    }
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                    break;
                                case 28:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    List listD2 = ck.d(obj3, w(iV));
                                    if (eu.b(((ad) dlVar2).f15043b) != 2) {
                                        throw new cb();
                                    }
                                    while (true) {
                                        listD2.add(((ad) dlVar2).o());
                                        if (!((ad) dlVar2).f15042a.C()) {
                                            int iM2 = ((ad) dlVar2).f15042a.m();
                                            if (iM2 != ((ad) dlVar2).f15043b) {
                                                ((ad) dlVar2).f15044c = iM2;
                                            }
                                        }
                                    }
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                    break;
                                case 29:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.L(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 30:
                                    arVar2 = arVar;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    List listD3 = ck.d(obj3, w(iV));
                                    dlVar2.A(listD3);
                                    objC = dt.k(obj, iC, listD3, y(iR), objC, efVar4);
                                    asVar2 = asVar;
                                    obj6 = obj3;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar4;
                                    break;
                                case 31:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.G(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 32:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.H(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 33:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.I(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 34:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.J(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 35:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.z(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 36:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.D(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 37:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.F(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 38:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.M(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 39:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.E(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 40:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.C(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 41:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.B(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 42:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.y(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 43:
                                    arVar2 = arVar;
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar4 = efVar2;
                                    asVar = asVar2;
                                    dlVar2.L(ck.d(obj3, w(iV)));
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 44:
                                    arVar2 = arVar;
                                    efVar4 = efVar2;
                                    List listD4 = ck.d(obj3, w(iV));
                                    dlVar3.A(listD4);
                                    obj2 = objC;
                                    asVar = asVar2;
                                    dlVar2 = dlVar3;
                                    try {
                                        objC = dt.k(obj, iC, listD4, y(iR), obj2, efVar4);
                                        asVar2 = asVar;
                                        obj6 = obj3;
                                        arVar3 = arVar2;
                                        dlVar3 = dlVar2;
                                        efVar5 = efVar4;
                                    } catch (cb unused2) {
                                        efVar = efVar4;
                                        objC = obj2;
                                        efVar.s();
                                        if (objC == null) {
                                            objC = efVar.c(obj3);
                                        }
                                        if (!efVar.r(objC, dlVar2, 0)) {
                                            objA2 = objC;
                                            while (i8 < this.f15201m) {
                                                objA2 = A(obj, this.f15199k[i8], objA2, efVar, obj);
                                            }
                                            if (objA2 != null) {
                                                efVar.n(obj3, objA2);
                                            }
                                        }
                                        asVar2 = asVar;
                                        arVar3 = arVar2;
                                        dlVar3 = dlVar2;
                                        efVar5 = efVar;
                                        obj6 = obj3;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        efVar = efVar4;
                                        objC = obj2;
                                        objA = objC;
                                        while (i7 < this.f15201m) {
                                            objA = A(obj, this.f15199k[i7], objA, efVar, obj);
                                        }
                                        if (objA != null) {
                                            efVar.n(obj3, objA);
                                        }
                                        throw th;
                                    }
                                    break;
                                case 45:
                                    arVar2 = arVar;
                                    efVar4 = efVar2;
                                    obj5 = null;
                                    dlVar3.G(ck.d(obj3, w(iV)));
                                    obj2 = objC;
                                    asVar = asVar2;
                                    dlVar2 = dlVar3;
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 46:
                                    arVar2 = arVar;
                                    efVar4 = efVar2;
                                    obj5 = null;
                                    dlVar3.H(ck.d(obj3, w(iV)));
                                    obj2 = objC;
                                    asVar = asVar2;
                                    dlVar2 = dlVar3;
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 47:
                                    arVar2 = arVar;
                                    efVar4 = efVar2;
                                    obj5 = null;
                                    dlVar3.I(ck.d(obj3, w(iV)));
                                    obj2 = objC;
                                    asVar = asVar2;
                                    dlVar2 = dlVar3;
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 48:
                                    arVar2 = arVar;
                                    efVar4 = efVar2;
                                    obj5 = null;
                                    dlVar3.J(ck.d(obj3, w(iV)));
                                    obj2 = objC;
                                    asVar = asVar2;
                                    dlVar2 = dlVar3;
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 49:
                                    arVar2 = arVar;
                                    efVar4 = efVar2;
                                    obj5 = null;
                                    long jW = w(iV);
                                    dr drVarZ2 = z(iR);
                                    List listD5 = ck.d(obj3, jW);
                                    int i13 = ((ad) dlVar3).f15043b;
                                    if (eu.b(i13) != 3) {
                                        throw new cb();
                                    }
                                    while (true) {
                                        listD5.add(((ad) dlVar3).r(drVarZ2, arVar2));
                                        if (!((ad) dlVar3).f15042a.C() && ((ad) dlVar3).f15044c == 0) {
                                            int iM3 = ((ad) dlVar3).f15042a.m();
                                            if (iM3 != i13) {
                                                ((ad) dlVar3).f15044c = iM3;
                                            }
                                        }
                                    }
                                    obj2 = objC;
                                    asVar = asVar2;
                                    dlVar2 = dlVar3;
                                    efVar = efVar4;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                    break;
                                case 50:
                                    arVar2 = arVar;
                                    try {
                                        Object objB = B(iR);
                                        efVar4 = efVar2;
                                        try {
                                            try {
                                                long jW2 = w(v(iR));
                                                Object objJ = em.j(obj3, jW2);
                                                if (objJ == null) {
                                                    objJ = ct.g();
                                                    em.w(obj3, jW2, objJ);
                                                } else if (ct.e(objJ)) {
                                                    Object objG = ct.g();
                                                    ct.f(objG, objJ);
                                                    em.w(obj3, jW2, objG);
                                                    objJ = objG;
                                                }
                                                Map mapC = ct.c(objJ);
                                                cq cqVarB = ct.b(objB);
                                                ((ad) dlVar3).N(2);
                                                int iE = ((ad) dlVar3).f15042a.e(((ad) dlVar3).f15042a.n());
                                                Object objQ = cqVarB.f15180b;
                                                Object objQ2 = cqVarB.f15182d;
                                                while (true) {
                                                    try {
                                                        int iC2 = ((ad) dlVar3).c();
                                                        if (iC2 != i9 && !((ad) dlVar3).f15042a.C()) {
                                                            if (iC2 == i11) {
                                                                try {
                                                                    objQ = ((ad) dlVar3).q(cqVarB.f15179a, null, null);
                                                                } catch (cb unused3) {
                                                                    if (!((ad) dlVar3).P()) {
                                                                        throw new cc("Unable to parse map entry.");
                                                                    }
                                                                }
                                                            } else if (iC2 != i10) {
                                                                try {
                                                                    if (!((ad) dlVar3).P()) {
                                                                        throw new cc("Unable to parse map entry.");
                                                                    }
                                                                } catch (cb unused4) {
                                                                    try {
                                                                        if (!((ad) dlVar3).P()) {
                                                                            throw new cc("Unable to parse map entry.");
                                                                        }
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        ((ad) dlVar3).f15042a.A(iE);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } else {
                                                                objQ2 = ((ad) dlVar3).q(cqVarB.f15181c, cqVarB.f15182d.getClass(), arVar2);
                                                            }
                                                            i9 = Integer.MAX_VALUE;
                                                            i10 = 2;
                                                            i11 = 1;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                    }
                                                }
                                                obj5 = null;
                                                mapC.put(objQ, objQ2);
                                                try {
                                                    ((ad) dlVar3).f15042a.A(iE);
                                                    obj2 = objC;
                                                    asVar = asVar2;
                                                    dlVar2 = dlVar3;
                                                    efVar = efVar4;
                                                    objC = obj2;
                                                } catch (cb unused5) {
                                                    obj2 = objC;
                                                    asVar = asVar2;
                                                    dlVar2 = dlVar3;
                                                    efVar = efVar4;
                                                    objC = obj2;
                                                    efVar.s();
                                                    if (objC == null) {
                                                        objC = efVar.c(obj3);
                                                    }
                                                    if (!efVar.r(objC, dlVar2, 0)) {
                                                        objA2 = objC;
                                                        while (i8 < this.f15201m) {
                                                            objA2 = A(obj, this.f15199k[i8], objA2, efVar, obj);
                                                        }
                                                        if (objA2 != null) {
                                                            efVar.n(obj3, objA2);
                                                        }
                                                    }
                                                }
                                            } catch (cb unused6) {
                                                obj2 = objC;
                                                asVar = asVar2;
                                                dlVar2 = dlVar3;
                                                efVar = efVar4;
                                                objC = obj2;
                                                efVar.s();
                                                if (objC == null) {
                                                    objC = efVar.c(obj3);
                                                }
                                                if (!efVar.r(objC, dlVar2, 0)) {
                                                    objA2 = objC;
                                                    while (i8 < this.f15201m) {
                                                        objA2 = A(obj, this.f15199k[i8], objA2, efVar, obj);
                                                    }
                                                    if (objA2 != null) {
                                                        efVar.n(obj3, objA2);
                                                    }
                                                }
                                            }
                                            asVar2 = asVar;
                                            arVar3 = arVar2;
                                            dlVar3 = dlVar2;
                                            efVar5 = efVar;
                                            obj6 = obj3;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            obj2 = objC;
                                            efVar = efVar4;
                                            objC = obj2;
                                            objA = objC;
                                            while (i7 < this.f15201m) {
                                                objA = A(obj, this.f15199k[i7], objA, efVar, obj);
                                            }
                                            if (objA != null) {
                                                efVar.n(obj3, objA);
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        efVar4 = efVar2;
                                    }
                                    break;
                                case 51:
                                    arVar2 = arVar;
                                    em.w(obj3, w(iV), Double.valueOf(dlVar.a()));
                                    K(obj3, iC, iR);
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 52:
                                    arVar2 = arVar;
                                    em.w(obj3, w(iV), Float.valueOf(dlVar.b()));
                                    K(obj3, iC, iR);
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 53:
                                    arVar2 = arVar;
                                    em.w(obj3, w(iV), Long.valueOf(dlVar.k()));
                                    K(obj3, iC, iR);
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 54:
                                    arVar2 = arVar;
                                    em.w(obj3, w(iV), Long.valueOf(dlVar.n()));
                                    K(obj3, iC, iR);
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 55:
                                    arVar2 = arVar;
                                    em.w(obj3, w(iV), Integer.valueOf(dlVar.f()));
                                    K(obj3, iC, iR);
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 56:
                                    arVar2 = arVar;
                                    em.w(obj3, w(iV), Long.valueOf(dlVar.j()));
                                    K(obj3, iC, iR);
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 57:
                                    arVar2 = arVar;
                                    em.w(obj3, w(iV), Integer.valueOf(dlVar.e()));
                                    K(obj3, iC, iR);
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 58:
                                    arVar2 = arVar;
                                    em.w(obj3, w(iV), Boolean.valueOf(dlVar.O()));
                                    K(obj3, iC, iR);
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 59:
                                    arVar2 = arVar;
                                    I(obj3, iV, dlVar3);
                                    K(obj3, iC, iR);
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 60:
                                    arVar2 = arVar;
                                    cy cyVar3 = (cy) D(obj3, iC, iR);
                                    dlVar3.x(cyVar3, z(iR), arVar2);
                                    M(obj3, iC, iR, cyVar3);
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 61:
                                    arVar2 = arVar;
                                    em.w(obj3, w(iV), dlVar.o());
                                    K(obj3, iC, iR);
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 62:
                                    arVar2 = arVar;
                                    em.w(obj3, w(iV), Integer.valueOf(dlVar.i()));
                                    K(obj3, iC, iR);
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 63:
                                    arVar2 = arVar;
                                    int iD2 = dlVar.d();
                                    bo boVarY2 = y(iR);
                                    if (boVarY2 == null || boVarY2.a(iD2)) {
                                        em.w(obj3, w(iV), Integer.valueOf(iD2));
                                        K(obj3, iC, iR);
                                        obj2 = objC;
                                        dlVar2 = dlVar3;
                                        efVar = efVar2;
                                        asVar = asVar2;
                                        objC = obj2;
                                        asVar2 = asVar;
                                        arVar3 = arVar2;
                                        dlVar3 = dlVar2;
                                        efVar5 = efVar;
                                        obj6 = obj3;
                                    } else {
                                        objC = dt.l(obj3, iC, iD2, objC, efVar2);
                                        efVar5 = efVar2;
                                        obj6 = obj3;
                                        arVar3 = arVar2;
                                    }
                                    break;
                                case 64:
                                    arVar2 = arVar;
                                    em.w(obj3, w(iV), Integer.valueOf(dlVar.g()));
                                    K(obj3, iC, iR);
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 65:
                                    arVar2 = arVar;
                                    em.w(obj3, w(iV), Long.valueOf(dlVar.l()));
                                    K(obj3, iC, iR);
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 66:
                                    arVar2 = arVar;
                                    em.w(obj3, w(iV), Integer.valueOf(dlVar.h()));
                                    K(obj3, iC, iR);
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 67:
                                    arVar2 = arVar;
                                    em.w(obj3, w(iV), Long.valueOf(dlVar.m()));
                                    K(obj3, iC, iR);
                                    obj2 = objC;
                                    dlVar2 = dlVar3;
                                    efVar = efVar2;
                                    asVar = asVar2;
                                    objC = obj2;
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                case 68:
                                    cy cyVar4 = (cy) D(obj3, iC, iR);
                                    arVar2 = arVar;
                                    try {
                                        dlVar3.w(cyVar4, z(iR), arVar2);
                                        M(obj3, iC, iR, cyVar4);
                                        obj2 = objC;
                                        dlVar2 = dlVar3;
                                        efVar = efVar2;
                                        asVar = asVar2;
                                        objC = obj2;
                                    } catch (cb unused7) {
                                        obj2 = objC;
                                        dlVar2 = dlVar3;
                                        efVar = efVar2;
                                        asVar = asVar2;
                                        objC = obj2;
                                        efVar.s();
                                        if (objC == null) {
                                            objC = efVar.c(obj3);
                                        }
                                        if (!efVar.r(objC, dlVar2, 0)) {
                                            objA2 = objC;
                                            while (i8 < this.f15201m) {
                                                objA2 = A(obj, this.f15199k[i8], objA2, efVar, obj);
                                            }
                                            if (objA2 != null) {
                                                efVar.n(obj3, objA2);
                                            }
                                        }
                                    }
                                    asVar2 = asVar;
                                    arVar3 = arVar2;
                                    dlVar3 = dlVar2;
                                    efVar5 = efVar;
                                    obj6 = obj3;
                                    break;
                                default:
                                    if (objC == null) {
                                        objC = efVar2.c(obj3);
                                    }
                                    try {
                                        if (efVar2.r(objC, dlVar3, 0)) {
                                            arVar3 = arVar;
                                            efVar5 = efVar2;
                                            obj6 = obj3;
                                        } else {
                                            objA2 = objC;
                                            for (int i14 = this.f15200l; i14 < this.f15201m; i14++) {
                                                objA2 = A(obj, this.f15199k[i14], objA2, efVar2, obj);
                                            }
                                            efVar = efVar2;
                                        }
                                    } catch (cb unused8) {
                                        arVar2 = arVar;
                                        dlVar2 = dlVar3;
                                        efVar = efVar2;
                                        asVar = asVar2;
                                        efVar.s();
                                        if (objC == null) {
                                            objC = efVar.c(obj3);
                                        }
                                        if (!efVar.r(objC, dlVar2, 0)) {
                                            objA2 = objC;
                                            while (i8 < this.f15201m) {
                                                objA2 = A(obj, this.f15199k[i8], objA2, efVar, obj);
                                            }
                                        }
                                        asVar2 = asVar;
                                        arVar3 = arVar2;
                                        dlVar3 = dlVar2;
                                        efVar5 = efVar;
                                        obj6 = obj3;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        efVar = efVar2;
                                        objA = objC;
                                        while (i7 < this.f15201m) {
                                            objA = A(obj, this.f15199k[i7], objA, efVar, obj);
                                        }
                                        if (objA != null) {
                                            efVar.n(obj3, objA);
                                        }
                                        throw th;
                                    }
                                    break;
                            }
                        } catch (cb unused9) {
                            arVar2 = arVar;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        obj2 = objC;
                        efVar = efVar2;
                        objC = obj2;
                        objA = objC;
                        while (i7 < this.f15201m) {
                            objA = A(obj, this.f15199k[i7], objA, efVar, obj);
                        }
                        if (objA != null) {
                            efVar.n(obj3, objA);
                        }
                        throw th;
                    }
                } else if (iC == Integer.MAX_VALUE) {
                    objA2 = objC;
                    for (int i15 = this.f15200l; i15 < this.f15201m; i15++) {
                        objA2 = A(obj, this.f15199k[i15], objA2, efVar5, obj);
                    }
                    obj3 = obj6;
                    efVar = efVar5;
                } else {
                    try {
                        Object objD = !this.f15196h ? null : asVar2.d(arVar3, this.f15195g, iC);
                        if (objD != null) {
                            av avVarC = avVar == null ? asVar2.c(obj6) : avVar;
                            efVar3 = efVar5;
                            obj4 = obj6;
                            try {
                                objC = asVar2.e(obj, dlVar, objD, arVar, avVarC, objC, efVar3);
                                avVar = avVarC;
                            } catch (Throwable th10) {
                                th = th10;
                                efVar = efVar3;
                                obj2 = objC;
                                obj3 = obj4;
                                objC = obj2;
                                objA = objC;
                                while (i7 < this.f15201m) {
                                    objA = A(obj, this.f15199k[i7], objA, efVar, obj);
                                }
                                if (objA != null) {
                                    efVar.n(obj3, objA);
                                }
                                throw th;
                            }
                        } else {
                            efVar3 = efVar5;
                            obj4 = obj6;
                            try {
                                efVar3.s();
                                if (objC == null) {
                                    objC = efVar3.c(obj4);
                                }
                                try {
                                    if (!efVar3.r(objC, dlVar3, 0)) {
                                        int i16 = this.f15200l;
                                        objA2 = objC;
                                        while (i16 < this.f15201m) {
                                            ef efVar6 = efVar3;
                                            objA2 = A(obj, this.f15199k[i16], objA2, efVar6, obj);
                                            i16++;
                                            efVar3 = efVar6;
                                            obj4 = obj4;
                                        }
                                        obj3 = obj4;
                                        efVar = efVar3;
                                    }
                                } catch (Throwable th11) {
                                    th = th11;
                                    efVar2 = efVar3;
                                    obj3 = obj4;
                                    efVar = efVar2;
                                    objA = objC;
                                    while (i7 < this.f15201m) {
                                        objA = A(obj, this.f15199k[i7], objA, efVar, obj);
                                    }
                                    if (objA != null) {
                                        efVar.n(obj3, objA);
                                    }
                                    throw th;
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                efVar2 = efVar3;
                                obj3 = obj4;
                                obj2 = objC;
                                efVar = efVar2;
                                objC = obj2;
                                objA = objC;
                                while (i7 < this.f15201m) {
                                    objA = A(obj, this.f15199k[i7], objA, efVar, obj);
                                }
                                if (objA != null) {
                                    efVar.n(obj3, objA);
                                }
                                throw th;
                            }
                        }
                        efVar5 = efVar3;
                        obj6 = obj4;
                        arVar3 = arVar;
                    } catch (Throwable th13) {
                        th = th13;
                        efVar2 = efVar5;
                        obj3 = obj6;
                    }
                }
            } catch (Throwable th14) {
                th = th14;
                obj2 = objC;
                obj3 = obj6;
                efVar = efVar5;
            }
            objA = objC;
            while (i7 < this.f15201m) {
                objA = A(obj, this.f15199k[i7], objA, efVar, obj);
            }
            if (objA != null) {
                efVar.n(obj3, objA);
            }
            throw th;
        }
        if (objA2 != null) {
            efVar.n(obj3, objA2);
        }
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final void i(Object obj, byte[] bArr, int i7, int i8, h hVar) throws IOException {
        c(obj, bArr, i7, i8, 0, hVar);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final void j(Object obj, ev evVar) throws IOException {
        Map.Entry entry;
        Iterator it;
        int i7;
        Map.Entry entry2;
        int i8;
        int[] iArr;
        Map.Entry entry3;
        boolean z6;
        if (this.f15196h) {
            av avVarB = this.f15203o.b(obj);
            if (avVarB.h()) {
                entry = null;
                it = null;
            } else {
                Iterator itD = avVarB.d();
                entry = (Map.Entry) itD.next();
                it = itD;
            }
        } else {
            entry = null;
            it = null;
        }
        int[] iArr2 = this.f15191c;
        Unsafe unsafe = f15190b;
        int i9 = 1048575;
        int i10 = 1048575;
        int i11 = 0;
        int i12 = 0;
        while (i12 < iArr2.length) {
            int iV = v(i12);
            int iP = p(i12);
            int iU = u(iV);
            if (iU <= 17) {
                int i13 = this.f15191c[i12 + 2];
                int i14 = i13 & i9;
                if (i14 != i10) {
                    i11 = i14 == i9 ? 0 : unsafe.getInt(obj, i14);
                    i10 = i14;
                } else {
                    entry = entry;
                }
                int i15 = 1 << (i13 >>> 20);
                i7 = i10;
                i8 = i15;
                entry2 = entry;
            } else {
                i7 = i10;
                entry2 = entry;
                i8 = 0;
            }
            int i16 = i11;
            while (entry2 != null && this.f15203o.a(entry2) <= iP) {
                this.f15203o.i(evVar, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long jW = w(iV);
            switch (iU) {
                case 0:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.c(iP, em.d(obj, jW));
                    }
                    break;
                case 1:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.h(iP, em.e(obj, jW));
                    }
                    break;
                case 2:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.k(iP, unsafe.getLong(obj, jW));
                    }
                    break;
                case 3:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.u(iP, unsafe.getLong(obj, jW));
                    }
                    break;
                case 4:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.j(iP, unsafe.getInt(obj, jW));
                    }
                    break;
                case 5:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.g(iP, unsafe.getLong(obj, jW));
                    }
                    break;
                case 6:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.f(iP, unsafe.getInt(obj, jW));
                    }
                    break;
                case 7:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.a(iP, em.y(obj, jW));
                    }
                    break;
                case 8:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        X(iP, unsafe.getObject(obj, jW), evVar);
                    }
                    break;
                case 9:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.l(iP, unsafe.getObject(obj, jW), z(i12));
                    }
                    break;
                case 10:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.b(iP, (x) unsafe.getObject(obj, jW));
                    }
                    break;
                case 11:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.t(iP, unsafe.getInt(obj, jW));
                    }
                    break;
                case 12:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.e(iP, unsafe.getInt(obj, jW));
                    }
                    break;
                case 13:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.n(iP, unsafe.getInt(obj, jW));
                    }
                    break;
                case 14:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.o(iP, unsafe.getLong(obj, jW));
                    }
                    break;
                case 15:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.p(iP, unsafe.getInt(obj, jW));
                    }
                    break;
                case 16:
                    iArr = iArr2;
                    entry3 = entry2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.q(iP, unsafe.getLong(obj, jW));
                    }
                    break;
                case 17:
                    entry3 = entry2;
                    iArr = iArr2;
                    if (R(obj, i12, i7, i16, i8)) {
                        evVar.i(iP, unsafe.getObject(obj, jW), z(i12));
                    }
                    break;
                case 18:
                    z6 = false;
                    dt.q(p(i12), (List) unsafe.getObject(obj, jW), evVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 19:
                    z6 = false;
                    dt.u(p(i12), (List) unsafe.getObject(obj, jW), evVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 20:
                    z6 = false;
                    dt.x(p(i12), (List) unsafe.getObject(obj, jW), evVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 21:
                    z6 = false;
                    dt.F(p(i12), (List) unsafe.getObject(obj, jW), evVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 22:
                    z6 = false;
                    dt.w(p(i12), (List) unsafe.getObject(obj, jW), evVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 23:
                    z6 = false;
                    dt.t(p(i12), (List) unsafe.getObject(obj, jW), evVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 24:
                    z6 = false;
                    dt.s(p(i12), (List) unsafe.getObject(obj, jW), evVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 25:
                    z6 = false;
                    dt.o(p(i12), (List) unsafe.getObject(obj, jW), evVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 26:
                    dt.D(p(i12), (List) unsafe.getObject(obj, jW), evVar);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 27:
                    dt.y(p(i12), (List) unsafe.getObject(obj, jW), evVar, z(i12));
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 28:
                    dt.p(p(i12), (List) unsafe.getObject(obj, jW), evVar);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 29:
                    z6 = false;
                    dt.E(p(i12), (List) unsafe.getObject(obj, jW), evVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 30:
                    z6 = false;
                    dt.r(p(i12), (List) unsafe.getObject(obj, jW), evVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 31:
                    z6 = false;
                    dt.z(p(i12), (List) unsafe.getObject(obj, jW), evVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 32:
                    z6 = false;
                    dt.A(p(i12), (List) unsafe.getObject(obj, jW), evVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 33:
                    z6 = false;
                    dt.B(p(i12), (List) unsafe.getObject(obj, jW), evVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 34:
                    z6 = false;
                    dt.C(p(i12), (List) unsafe.getObject(obj, jW), evVar, false);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 35:
                    dt.q(p(i12), (List) unsafe.getObject(obj, jW), evVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 36:
                    dt.u(p(i12), (List) unsafe.getObject(obj, jW), evVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 37:
                    dt.x(p(i12), (List) unsafe.getObject(obj, jW), evVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 38:
                    dt.F(p(i12), (List) unsafe.getObject(obj, jW), evVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 39:
                    dt.w(p(i12), (List) unsafe.getObject(obj, jW), evVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 40:
                    dt.t(p(i12), (List) unsafe.getObject(obj, jW), evVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 41:
                    dt.s(p(i12), (List) unsafe.getObject(obj, jW), evVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 42:
                    dt.o(p(i12), (List) unsafe.getObject(obj, jW), evVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 43:
                    dt.E(p(i12), (List) unsafe.getObject(obj, jW), evVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 44:
                    dt.r(p(i12), (List) unsafe.getObject(obj, jW), evVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 45:
                    dt.z(p(i12), (List) unsafe.getObject(obj, jW), evVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 46:
                    dt.A(p(i12), (List) unsafe.getObject(obj, jW), evVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 47:
                    dt.B(p(i12), (List) unsafe.getObject(obj, jW), evVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 48:
                    dt.C(p(i12), (List) unsafe.getObject(obj, jW), evVar, true);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 49:
                    dt.v(p(i12), (List) unsafe.getObject(obj, jW), evVar, z(i12));
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 50:
                    N(evVar, iP, unsafe.getObject(obj, jW), i12);
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 51:
                    if (U(obj, iP, i12)) {
                        evVar.c(iP, n(obj, jW));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 52:
                    if (U(obj, iP, i12)) {
                        evVar.h(iP, o(obj, jW));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 53:
                    if (U(obj, iP, i12)) {
                        evVar.k(iP, x(obj, jW));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 54:
                    if (U(obj, iP, i12)) {
                        evVar.u(iP, x(obj, jW));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 55:
                    if (U(obj, iP, i12)) {
                        evVar.j(iP, q(obj, jW));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 56:
                    if (U(obj, iP, i12)) {
                        evVar.g(iP, x(obj, jW));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 57:
                    if (U(obj, iP, i12)) {
                        evVar.f(iP, q(obj, jW));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 58:
                    if (U(obj, iP, i12)) {
                        evVar.a(iP, V(obj, jW));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 59:
                    if (U(obj, iP, i12)) {
                        X(iP, unsafe.getObject(obj, jW), evVar);
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 60:
                    if (U(obj, iP, i12)) {
                        evVar.l(iP, unsafe.getObject(obj, jW), z(i12));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 61:
                    if (U(obj, iP, i12)) {
                        evVar.b(iP, (x) unsafe.getObject(obj, jW));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 62:
                    if (U(obj, iP, i12)) {
                        evVar.t(iP, q(obj, jW));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 63:
                    if (U(obj, iP, i12)) {
                        evVar.e(iP, q(obj, jW));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 64:
                    if (U(obj, iP, i12)) {
                        evVar.n(iP, q(obj, jW));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 65:
                    if (U(obj, iP, i12)) {
                        evVar.o(iP, x(obj, jW));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 66:
                    if (U(obj, iP, i12)) {
                        evVar.p(iP, q(obj, jW));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 67:
                    if (U(obj, iP, i12)) {
                        evVar.q(iP, x(obj, jW));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                case 68:
                    if (U(obj, iP, i12)) {
                        evVar.i(iP, unsafe.getObject(obj, jW), z(i12));
                    }
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
                default:
                    iArr = iArr2;
                    entry3 = entry2;
                    break;
            }
            i12 += 3;
            i10 = i7;
            entry = entry3;
            i11 = i16;
            iArr2 = iArr;
            i9 = 1048575;
        }
        while (entry != null) {
            this.f15203o.i(evVar, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        Y(this.f15202n, obj, evVar);
    }

    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final boolean k(Object obj, Object obj2) {
        boolean zG;
        for (int i7 = 0; i7 < this.f15191c.length; i7 += 3) {
            int iV = v(i7);
            long jW = w(iV);
            switch (u(iV)) {
                case 0:
                    if (!O(obj, obj2, i7) || Double.doubleToLongBits(em.d(obj, jW)) != Double.doubleToLongBits(em.d(obj2, jW))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!O(obj, obj2, i7) || Float.floatToIntBits(em.e(obj, jW)) != Float.floatToIntBits(em.e(obj2, jW))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!O(obj, obj2, i7) || em.h(obj, jW) != em.h(obj2, jW)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!O(obj, obj2, i7) || em.h(obj, jW) != em.h(obj2, jW)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!O(obj, obj2, i7) || em.f(obj, jW) != em.f(obj2, jW)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!O(obj, obj2, i7) || em.h(obj, jW) != em.h(obj2, jW)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!O(obj, obj2, i7) || em.f(obj, jW) != em.f(obj2, jW)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!O(obj, obj2, i7) || em.y(obj, jW) != em.y(obj2, jW)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!O(obj, obj2, i7) || !dt.G(em.j(obj, jW), em.j(obj2, jW))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!O(obj, obj2, i7) || !dt.G(em.j(obj, jW), em.j(obj2, jW))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!O(obj, obj2, i7) || !dt.G(em.j(obj, jW), em.j(obj2, jW))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!O(obj, obj2, i7) || em.f(obj, jW) != em.f(obj2, jW)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!O(obj, obj2, i7) || em.f(obj, jW) != em.f(obj2, jW)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!O(obj, obj2, i7) || em.f(obj, jW) != em.f(obj2, jW)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!O(obj, obj2, i7) || em.h(obj, jW) != em.h(obj2, jW)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!O(obj, obj2, i7) || em.f(obj, jW) != em.f(obj2, jW)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!O(obj, obj2, i7) || em.h(obj, jW) != em.h(obj2, jW)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!O(obj, obj2, i7) || !dt.G(em.j(obj, jW), em.j(obj2, jW))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zG = dt.G(em.j(obj, jW), em.j(obj2, jW));
                    break;
                case 50:
                    zG = dt.G(em.j(obj, jW), em.j(obj2, jW));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jS = s(i7) & 1048575;
                    if (em.f(obj, jS) != em.f(obj2, jS) || !dt.G(em.j(obj, jW), em.j(obj2, jW))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zG) {
                return false;
            }
        }
        if (!this.f15202n.d(obj).equals(this.f15202n.d(obj2))) {
            return false;
        }
        if (this.f15196h) {
            return this.f15203o.b(obj).equals(this.f15203o.b(obj2));
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00db  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f1 A[LOOP:2: B:53:0x00e0->B:58:0x00f1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x010e A[SYNTHETIC] */
    @Override // com.google.android.libraries.navigation.internal.adh.dr
    public final boolean l(Object obj) {
        int i7;
        int i8;
        List list;
        dr drVarZ;
        int i9;
        int i10 = 0;
        int i11 = 0;
        int i12 = 1048575;
        while (i11 < this.f15200l) {
            int i13 = this.f15199k[i11];
            int iP = p(i13);
            int iV = v(i13);
            int i14 = this.f15191c[i13 + 2];
            int i15 = i14 & 1048575;
            int i16 = 1 << (i14 >>> 20);
            if (i15 != i12) {
                if (i15 != 1048575) {
                    i10 = f15190b.getInt(obj, i15);
                }
                i8 = i10;
                i7 = i15;
            } else {
                i7 = i12;
                i8 = i10;
            }
            if ((268435456 & iV) != 0 && !R(obj, i13, i7, i8, i16)) {
                return false;
            }
            int iU = u(iV);
            if (iU == 9 || iU == 17) {
                if (R(obj, i13, i7, i8, i16) && !S(obj, iV, z(i13))) {
                    return false;
                }
            } else if (iU == 27) {
                list = (List) em.j(obj, w(iV));
                if (list.isEmpty()) {
                    continue;
                } else {
                    drVarZ = z(i13);
                    for (i9 = 0; i9 < list.size(); i9++) {
                        if (!drVarZ.l(list.get(i9))) {
                            return false;
                        }
                    }
                }
            } else if (iU == 60 || iU == 68) {
                if (U(obj, iP, i13) && !S(obj, iV, z(i13))) {
                    return false;
                }
            } else if (iU == 49) {
                list = (List) em.j(obj, w(iV));
                if (list.isEmpty()) {
                    drVarZ = z(i13);
                    while (i9 < list.size()) {
                        if (!drVarZ.l(list.get(i9))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iU != 50) {
                continue;
            } else {
                Map mapA = ct.a(em.j(obj, w(iV)));
                if (!mapA.isEmpty() && ct.b(B(i13)).f15181c.f15302s == et.MESSAGE) {
                    dr drVarA = null;
                    for (Object obj2 : mapA.values()) {
                        if (drVarA == null) {
                            drVarA = di.f15213a.a(obj2.getClass());
                        }
                        if (!drVarA.l(obj2)) {
                            return false;
                        }
                    }
                }
            }
            i11++;
            i12 = i7;
            i10 = i8;
        }
        return !this.f15196h || this.f15203o.b(obj).i();
    }
}
