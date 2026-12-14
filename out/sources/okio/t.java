package okio;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class t extends AbstractList implements RandomAccess {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final a f59242h0 = new a(null);

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final i[] f59243f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private final int[] f59244g0;

    public static final class a {
        private a() {
        }

        private final void a(long j7, f fVar, int i7, List list, int i8, int i9, List list2) {
            int i10;
            int i11;
            int i12;
            int i13 = i7;
            if (!(i8 < i9)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            for (int i14 = i8; i14 < i9; i14++) {
                if (!(((i) list.get(i14)).Q() >= i13)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            i iVar = (i) list.get(i8);
            i iVar2 = (i) list.get(i9 - 1);
            int i15 = -1;
            if (i13 == iVar.Q()) {
                int iIntValue = ((Number) list2.get(i8)).intValue();
                int i16 = i8 + 1;
                i iVar3 = (i) list.get(i16);
                i10 = i16;
                i11 = iIntValue;
                iVar = iVar3;
            } else {
                i10 = i8;
                i11 = -1;
            }
            if (iVar.r(i13) == iVar2.r(i13)) {
                int iMin = Math.min(iVar.Q(), iVar2.Q());
                int i17 = 0;
                for (int i18 = i13; i18 < iMin && iVar.r(i18) == iVar2.r(i18); i18++) {
                    i17++;
                }
                long jC = j7 + c(fVar) + ((long) 2) + ((long) i17) + 1;
                fVar.writeInt(-i17);
                fVar.writeInt(i11);
                int i19 = i13 + i17;
                while (i13 < i19) {
                    fVar.writeInt(iVar.r(i13) & 255);
                    i13++;
                }
                if (i10 + 1 == i9) {
                    if (!(i19 == ((i) list.get(i10)).Q())) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    fVar.writeInt(((Number) list2.get(i10)).intValue());
                    return;
                } else {
                    f fVar2 = new f();
                    fVar.writeInt(((int) (c(fVar2) + jC)) * (-1));
                    a(jC, fVar2, i19, list, i10, i9, list2);
                    fVar.W(fVar2);
                    return;
                }
            }
            int i20 = 1;
            for (int i21 = i10 + 1; i21 < i9; i21++) {
                if (((i) list.get(i21 - 1)).r(i13) != ((i) list.get(i21)).r(i13)) {
                    i20++;
                }
            }
            long jC2 = j7 + c(fVar) + ((long) 2) + ((long) (i20 * 2));
            fVar.writeInt(i20);
            fVar.writeInt(i11);
            for (int i22 = i10; i22 < i9; i22++) {
                byte bR = ((i) list.get(i22)).r(i13);
                if (i22 == i10 || bR != ((i) list.get(i22 - 1)).r(i13)) {
                    fVar.writeInt(bR & 255);
                }
            }
            f fVar3 = new f();
            while (i10 < i9) {
                byte bR2 = ((i) list.get(i10)).r(i13);
                int i23 = i10 + 1;
                int i24 = i23;
                while (true) {
                    if (i24 >= i9) {
                        i12 = i9;
                        break;
                    } else {
                        if (bR2 != ((i) list.get(i24)).r(i13)) {
                            i12 = i24;
                            break;
                        }
                        i24++;
                    }
                }
                if (i23 == i12 && i13 + 1 == ((i) list.get(i10)).Q()) {
                    fVar.writeInt(((Number) list2.get(i10)).intValue());
                } else {
                    fVar.writeInt(((int) (jC2 + c(fVar3))) * i15);
                    a(jC2, fVar3, i13 + 1, list, i10, i12, list2);
                }
                fVar3 = fVar3;
                i10 = i12;
                i15 = -1;
            }
            fVar.W(fVar3);
        }

        static /* synthetic */ void b(a aVar, long j7, f fVar, int i7, List list, int i8, int i9, List list2, int i10, Object obj) {
            aVar.a((i10 & 1) != 0 ? 0L : j7, fVar, (i10 & 4) != 0 ? 0 : i7, list, (i10 & 16) != 0 ? 0 : i8, (i10 & 32) != 0 ? list.size() : i9, list2);
        }

        private final long c(f fVar) {
            return fVar.g0() / ((long) 4);
        }

        public final t d(i... byteStrings) {
            Intrinsics.j(byteStrings, "byteStrings");
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i7 = 0;
            if (byteStrings.length == 0) {
                return new t(new i[0], new int[]{0, -1}, defaultConstructorMarker);
            }
            List listI0 = ArraysKt___ArraysKt.I0(byteStrings);
            kotlin.collections.j.y(listI0);
            ArrayList arrayList = new ArrayList(byteStrings.length);
            for (i iVar : byteStrings) {
                arrayList.add(-1);
            }
            Object[] array = arrayList.toArray(new Integer[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            Integer[] numArr = (Integer[]) array;
            List listQ = kotlin.collections.f.q((Integer[]) Arrays.copyOf(numArr, numArr.length));
            int length = byteStrings.length;
            int i8 = 0;
            int i9 = 0;
            while (i8 < length) {
                listQ.set(kotlin.collections.f.j(listI0, byteStrings[i8], 0, 0, 6, null), Integer.valueOf(i9));
                i8++;
                i9++;
            }
            if (!(((i) listI0.get(0)).Q() > 0)) {
                throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
            }
            int i10 = 0;
            while (i10 < listI0.size()) {
                i iVar2 = (i) listI0.get(i10);
                int i11 = i10 + 1;
                int i12 = i11;
                while (i12 < listI0.size()) {
                    i iVar3 = (i) listI0.get(i12);
                    if (!iVar3.R(iVar2)) {
                        break;
                    }
                    if (!(iVar3.Q() != iVar2.Q())) {
                        throw new IllegalArgumentException(("duplicate option: " + iVar3).toString());
                    }
                    if (((Number) listQ.get(i12)).intValue() > ((Number) listQ.get(i10)).intValue()) {
                        listI0.remove(i12);
                        listQ.remove(i12);
                    } else {
                        i12++;
                    }
                }
                i10 = i11;
            }
            f fVar = new f();
            b(this, 0L, fVar, 0, listI0, 0, 0, listQ, 53, null);
            int[] iArr = new int[(int) c(fVar)];
            while (!fVar.a0()) {
                iArr[i7] = fVar.readInt();
                i7++;
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStrings, byteStrings.length);
            Intrinsics.i(objArrCopyOf, "java.util.Arrays.copyOf(this, size)");
            return new t((i[]) objArrCopyOf, iArr, defaultConstructorMarker);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ t(i[] iVarArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(iVarArr, iArr);
    }

    public static final t F(i... iVarArr) {
        return f59242h0.d(iVarArr);
    }

    public final i[] B() {
        return this.f59243f0;
    }

    public final int[] C() {
        return this.f59244g0;
    }

    public /* bridge */ int D(i iVar) {
        return super.indexOf(iVar);
    }

    public /* bridge */ int E(i iVar) {
        return super.lastIndexOf(iVar);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof i) {
            return h((i) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: g */
    public int get_size() {
        return this.f59243f0.length;
    }

    public /* bridge */ boolean h(i iVar) {
        return super.contains(iVar);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof i) {
            return D((i) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof i) {
            return E((i) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public i get(int i7) {
        return this.f59243f0[i7];
    }

    private t(i[] iVarArr, int[] iArr) {
        this.f59243f0 = iVarArr;
        this.f59244g0 = iArr;
    }
}
