package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import com.mapbox.search.result.SearchAddress;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/DescriptorKindFilter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/DescriptorKindFilter$Companion\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,261:1\n1863#2,2:262\n1734#2,3:264\n295#2,2:267\n1611#2,9:269\n1863#2:278\n1864#2:280\n1620#2:281\n1611#2,9:286\n1863#2:295\n1864#2:297\n1620#2:298\n774#2:303\n865#2,2:304\n1611#2,9:306\n1863#2:315\n1864#2:317\n1620#2:318\n1#3:279\n1#3:296\n1#3:316\n210#4:282\n210#4:299\n3829#5:283\n4344#5,2:284\n3829#5:300\n4344#5,2:301\n*S KotlinDebug\n*F\n+ 1 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/DescriptorKindFilter\n*L\n98#1:262,2\n103#1:264,3\n129#1:267,2\n131#1:269,9\n131#1:278\n131#1:280\n131#1:281\n197#1:286,9\n197#1:295\n197#1:297\n197#1:298\n203#1:303\n203#1:304,2\n204#1:306,9\n204#1:315\n204#1:317\n204#1:318\n131#1:279\n197#1:296\n204#1:316\n196#1:282\n202#1:299\n196#1:283\n196#1:284,2\n202#1:300\n202#1:301,2\n*E\n"})
public final class DescriptorKindFilter {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f51787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f51788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f51789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f51790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f51791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f51792h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f51793i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f51794j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f51795k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f51796l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f51797m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f51798n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final DescriptorKindFilter f51799o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final DescriptorKindFilter f51800p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final DescriptorKindFilter f51801q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final DescriptorKindFilter f51802r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final DescriptorKindFilter f51803s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final DescriptorKindFilter f51804t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final DescriptorKindFilter f51805u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final DescriptorKindFilter f51806v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final DescriptorKindFilter f51807w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final DescriptorKindFilter f51808x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final List f51809y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final List f51810z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f51811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f51812b;

    @SourceDebugExtension({"SMAP\nMemberScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/DescriptorKindFilter$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,261:1\n1#2:262\n3829#3:263\n4344#3,2:264\n*S KotlinDebug\n*F\n+ 1 MemberScope.kt\norg/jetbrains/kotlin/resolve/scopes/DescriptorKindFilter$Companion\n*L\n210#1:263\n210#1:264,2\n*E\n"})
    public static final class Companion {

        private static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f51813a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f51814b;

            public a(int i7, String name) {
                Intrinsics.j(name, "name");
                this.f51813a = i7;
                this.f51814b = name;
            }

            public final int a() {
                return this.f51813a;
            }

            public final String b() {
                return this.f51814b;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int j() {
            int i7 = DescriptorKindFilter.f51788d;
            DescriptorKindFilter.f51788d <<= 1;
            return i7;
        }

        public final int b() {
            return DescriptorKindFilter.f51795k;
        }

        public final int c() {
            return DescriptorKindFilter.f51796l;
        }

        public final int d() {
            return DescriptorKindFilter.f51793i;
        }

        public final int e() {
            return DescriptorKindFilter.f51789e;
        }

        public final int f() {
            return DescriptorKindFilter.f51792h;
        }

        public final int g() {
            return DescriptorKindFilter.f51790f;
        }

        public final int h() {
            return DescriptorKindFilter.f51791g;
        }

        public final int i() {
            return DescriptorKindFilter.f51794j;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Companion.a aVar;
        Companion.a aVar2;
        Companion companion = new Companion(null);
        f51787c = companion;
        f51788d = 1;
        int iJ = companion.j();
        f51789e = iJ;
        int iJ2 = companion.j();
        f51790f = iJ2;
        int iJ3 = companion.j();
        f51791g = iJ3;
        int iJ4 = companion.j();
        f51792h = iJ4;
        int iJ5 = companion.j();
        f51793i = iJ5;
        int iJ6 = companion.j();
        f51794j = iJ6;
        int iJ7 = companion.j() - 1;
        f51795k = iJ7;
        int i7 = iJ | iJ2 | iJ3;
        f51796l = i7;
        int i8 = iJ2 | iJ5 | iJ6;
        f51797m = i8;
        int i9 = iJ5 | iJ6;
        f51798n = i9;
        int i10 = 2;
        f51799o = new DescriptorKindFilter(iJ7, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f51800p = new DescriptorKindFilter(i9, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f51801q = new DescriptorKindFilter(iJ, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f51802r = new DescriptorKindFilter(iJ2, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f51803s = new DescriptorKindFilter(iJ3, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f51804t = new DescriptorKindFilter(i7, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f51805u = new DescriptorKindFilter(iJ4, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f51806v = new DescriptorKindFilter(iJ5, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f51807w = new DescriptorKindFilter(iJ6, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f51808x = new DescriptorKindFilter(i8, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        Field[] fields = DescriptorKindFilter.class.getFields();
        Intrinsics.i(fields, "getFields(...)");
        ArrayList<Field> arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Field field2 : arrayList) {
            Object obj = field2.get(null);
            DescriptorKindFilter descriptorKindFilter = obj instanceof DescriptorKindFilter ? (DescriptorKindFilter) obj : null;
            if (descriptorKindFilter != null) {
                int i11 = descriptorKindFilter.f51812b;
                String name = field2.getName();
                Intrinsics.i(name, "getName(...)");
                aVar2 = new Companion.a(i11, name);
            } else {
                aVar2 = null;
            }
            if (aVar2 != null) {
                arrayList2.add(aVar2);
            }
        }
        f51809y = arrayList2;
        Field[] fields2 = DescriptorKindFilter.class.getFields();
        Intrinsics.i(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (Intrinsics.e(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            Intrinsics.h(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                Intrinsics.i(name2, "getName(...)");
                aVar = new Companion.a(iIntValue, name2);
            } else {
                aVar = null;
            }
            if (aVar != null) {
                arrayList5.add(aVar);
            }
        }
        f51810z = arrayList5;
    }

    public DescriptorKindFilter(int i7, List excludes) {
        Intrinsics.j(excludes, "excludes");
        this.f51811a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i7 &= ~((DescriptorKindExclude) it.next()).a();
        }
        this.f51812b = i7;
    }

    public final boolean a(int i7) {
        return (i7 & this.f51812b) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.e(DescriptorKindFilter.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.h(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        DescriptorKindFilter descriptorKindFilter = (DescriptorKindFilter) obj;
        return Intrinsics.e(this.f51811a, descriptorKindFilter.f51811a) && this.f51812b == descriptorKindFilter.f51812b;
    }

    public int hashCode() {
        return (this.f51811a.hashCode() * 31) + this.f51812b;
    }

    public final List l() {
        return this.f51811a;
    }

    public final int m() {
        return this.f51812b;
    }

    public final DescriptorKindFilter n(int i7) {
        int i8 = i7 & this.f51812b;
        if (i8 == 0) {
            return null;
        }
        return new DescriptorKindFilter(i8, this.f51811a);
    }

    public String toString() {
        Object next;
        Iterator it = f51809y.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Companion.a) next).a() != this.f51812b);
        Companion.a aVar = (Companion.a) next;
        String strB = aVar != null ? aVar.b() : null;
        if (strB == null) {
            List<Companion.a> list = f51810z;
            ArrayList arrayList = new ArrayList();
            for (Companion.a aVar2 : list) {
                String strB2 = a(aVar2.a()) ? aVar2.b() : null;
                if (strB2 != null) {
                    arrayList.add(strB2);
                }
            }
            strB = CollectionsKt___CollectionsKt.p0(arrayList, " | ", null, null, 0, null, null, 62, null);
        }
        return "DescriptorKindFilter(" + strB + SearchAddress.SEPARATOR + this.f51811a + ')';
    }

    public /* synthetic */ DescriptorKindFilter(int i7, List list, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this(i7, (i8 & 2) != 0 ? kotlin.collections.f.k() : list);
    }
}
