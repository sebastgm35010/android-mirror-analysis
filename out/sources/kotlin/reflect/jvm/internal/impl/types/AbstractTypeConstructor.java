package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefinerKt;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nAbstractTypeConstructor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeConstructor.kt\norg/jetbrains/kotlin/types/AbstractTypeConstructor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n"})
public abstract class AbstractTypeConstructor extends ClassifierBasedTypeConstructor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NotNullLazyValue f52187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f52188c;

    /* JADX INFO: Access modifiers changed from: private */
    final class a implements TypeConstructor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final KotlinTypeRefiner f52189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Lazy f52190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AbstractTypeConstructor f52191c;

        public a(AbstractTypeConstructor abstractTypeConstructor, KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f52191c = abstractTypeConstructor;
            this.f52189a = kotlinTypeRefiner;
            this.f52190b = LazyKt__LazyJVMKt.a(LazyThreadSafetyMode.PUBLICATION, new j(this, abstractTypeConstructor));
        }

        private final List g() {
            return (List) this.f52190b.getNet.easyconn.carman.common.stats.EasyDriveProp.VALUE java.lang.String();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List i(a this$0, AbstractTypeConstructor this$1) {
            Intrinsics.j(this$0, "this$0");
            Intrinsics.j(this$1, "this$1");
            return KotlinTypeRefinerKt.b(this$0.f52189a, this$1.e());
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public TypeConstructor a(KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
            return this.f52191c.a(kotlinTypeRefiner);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public ClassifierDescriptor c() {
            return this.f52191c.c();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public boolean d() {
            return this.f52191c.d();
        }

        public boolean equals(Object obj) {
            return this.f52191c.equals(obj);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public List getParameters() {
            List parameters = this.f52191c.getParameters();
            Intrinsics.i(parameters, "getParameters(...)");
            return parameters;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public List e() {
            return g();
        }

        public int hashCode() {
            return this.f52191c.hashCode();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public KotlinBuiltIns m() {
            KotlinBuiltIns kotlinBuiltInsM = this.f52191c.m();
            Intrinsics.i(kotlinBuiltInsM, "getBuiltIns(...)");
            return kotlinBuiltInsM;
        }

        public String toString() {
            return this.f52191c.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Collection f52192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f52193b;

        public b(Collection allSupertypes) {
            Intrinsics.j(allSupertypes, "allSupertypes");
            this.f52192a = allSupertypes;
            this.f52193b = kotlin.collections.e.e(ErrorUtils.f52366a.l());
        }

        public final Collection a() {
            return this.f52192a;
        }

        public final List b() {
            return this.f52193b;
        }

        public final void c(List list) {
            Intrinsics.j(list, "<set-?>");
            this.f52193b = list;
        }
    }

    public AbstractTypeConstructor(StorageManager storageManager) {
        Intrinsics.j(storageManager, "storageManager");
        this.f52187b = storageManager.b(new c(this), d.f52344b, new e(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b A(AbstractTypeConstructor this$0) {
        Intrinsics.j(this$0, "this$0");
        return new b(this$0.r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b B(boolean z6) {
        return new b(kotlin.collections.e.e(ErrorUtils.f52366a.l()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(AbstractTypeConstructor this$0, b supertypes) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(supertypes, "supertypes");
        List listA = this$0.v().a(this$0, supertypes.a(), new f(this$0), new g(this$0));
        if (listA.isEmpty()) {
            KotlinType kotlinTypeS = this$0.s();
            List listE = kotlinTypeS != null ? kotlin.collections.e.e(kotlinTypeS) : null;
            if (listE == null) {
                listE = kotlin.collections.f.k();
            }
            listA = listE;
        }
        if (this$0.u()) {
            this$0.v().a(this$0, listA, new h(this$0), new i(this$0));
        }
        List listS0 = listA instanceof List ? (List) listA : null;
        if (listS0 == null) {
            listS0 = CollectionsKt___CollectionsKt.S0(listA);
        }
        supertypes.c(this$0.x(listS0));
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable D(AbstractTypeConstructor this$0, TypeConstructor it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        return this$0.q(it, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(AbstractTypeConstructor this$0, KotlinType it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        this$0.z(it);
        return Unit.f48771a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterable F(AbstractTypeConstructor this$0, TypeConstructor it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        return this$0.q(it, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(AbstractTypeConstructor this$0, KotlinType it) {
        Intrinsics.j(this$0, "this$0");
        Intrinsics.j(it, "it");
        this$0.y(it);
        return Unit.f48771a;
    }

    private final Collection q(TypeConstructor typeConstructor, boolean z6) {
        List listA0;
        AbstractTypeConstructor abstractTypeConstructor = typeConstructor instanceof AbstractTypeConstructor ? (AbstractTypeConstructor) typeConstructor : null;
        if (abstractTypeConstructor != null && (listA0 = CollectionsKt___CollectionsKt.A0(((b) abstractTypeConstructor.f52187b.invoke()).a(), abstractTypeConstructor.t(z6))) != null) {
            return listA0;
        }
        Collection collectionE = typeConstructor.e();
        Intrinsics.i(collectionE, "getSupertypes(...)");
        return collectionE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    public TypeConstructor a(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new a(this, kotlinTypeRefiner);
    }

    protected abstract Collection r();

    protected KotlinType s() {
        return null;
    }

    protected Collection t(boolean z6) {
        return kotlin.collections.f.k();
    }

    protected boolean u() {
        return this.f52188c;
    }

    protected abstract SupertypeLoopChecker v();

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public List e() {
        return ((b) this.f52187b.invoke()).b();
    }

    protected List x(List supertypes) {
        Intrinsics.j(supertypes, "supertypes");
        return supertypes;
    }

    protected void y(KotlinType type) {
        Intrinsics.j(type, "type");
    }

    protected void z(KotlinType type) {
        Intrinsics.j(type, "type");
    }
}
