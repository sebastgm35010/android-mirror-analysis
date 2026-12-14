package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.e;
import kotlin.collections.f;
import kotlin.collections.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.utils.addToStdlib.AddToStdlibKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nFunctionClassDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FunctionClassDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionClassDescriptor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,146:1\n1557#2:147\n1628#2,3:148\n*S KotlinDebug\n*F\n+ 1 FunctionClassDescriptor.kt\norg/jetbrains/kotlin/builtins/functions/FunctionClassDescriptor\n*L\n54#1:147\n54#1:148,3\n*E\n"})
public final class FunctionClassDescriptor extends AbstractClassDescriptor {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final Companion f49613r0 = new Companion(null);

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private static final ClassId f49614s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final ClassId f49615t0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final StorageManager f49616j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final PackageFragmentDescriptor f49617k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final FunctionTypeKind f49618l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private final int f49619m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private final a f49620n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private final FunctionClassScope f49621o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private final List f49622p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final FunctionClassKind f49623q0;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private final class a extends AbstractClassTypeConstructor {
        public a() {
            super(FunctionClassDescriptor.this.f49616j0);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor, kotlin.reflect.jvm.internal.impl.types.ClassifierBasedTypeConstructor, kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public FunctionClassDescriptor c() {
            return FunctionClassDescriptor.this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public boolean d() {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        public List getParameters() {
            return FunctionClassDescriptor.this.f49622p0;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        protected Collection r() {
            List listN;
            FunctionTypeKind functionTypeKindP0 = FunctionClassDescriptor.this.P0();
            FunctionTypeKind.Function function = FunctionTypeKind.Function.f49629e;
            if (Intrinsics.e(functionTypeKindP0, function)) {
                listN = e.e(FunctionClassDescriptor.f49614s0);
            } else if (Intrinsics.e(functionTypeKindP0, FunctionTypeKind.KFunction.f49630e)) {
                listN = f.n(FunctionClassDescriptor.f49615t0, new ClassId(StandardNames.A, function.c(FunctionClassDescriptor.this.L0())));
            } else {
                FunctionTypeKind.SuspendFunction suspendFunction = FunctionTypeKind.SuspendFunction.f49632e;
                if (Intrinsics.e(functionTypeKindP0, suspendFunction)) {
                    listN = e.e(FunctionClassDescriptor.f49614s0);
                } else {
                    if (!Intrinsics.e(functionTypeKindP0, FunctionTypeKind.KSuspendFunction.f49631e)) {
                        AddToStdlibKt.b(null, 1, null);
                        throw null;
                    }
                    listN = f.n(FunctionClassDescriptor.f49615t0, new ClassId(StandardNames.f49538s, suspendFunction.c(FunctionClassDescriptor.this.L0())));
                }
            }
            ModuleDescriptor moduleDescriptorB = FunctionClassDescriptor.this.f49617k0.b();
            List<ClassId> list = listN;
            ArrayList arrayList = new ArrayList(g.v(list, 10));
            for (ClassId classId : list) {
                ClassDescriptor classDescriptorB = FindClassInModuleKt.b(moduleDescriptorB, classId);
                if (classDescriptorB == null) {
                    throw new IllegalStateException(("Built-in class " + classId + " not found").toString());
                }
                List listN0 = CollectionsKt___CollectionsKt.N0(getParameters(), classDescriptorB.k().getParameters().size());
                ArrayList arrayList2 = new ArrayList(g.v(listN0, 10));
                Iterator it = listN0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new TypeProjectionImpl(((TypeParameterDescriptor) it.next()).p()));
                }
                arrayList.add(KotlinTypeFactory.h(TypeAttributes.f52255f0.j(), classDescriptorB, arrayList2));
            }
            return CollectionsKt___CollectionsKt.S0(arrayList);
        }

        public String toString() {
            return c().toString();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        protected SupertypeLoopChecker v() {
            return SupertypeLoopChecker.EMPTY.f49769a;
        }
    }

    static {
        FqName fqName = StandardNames.A;
        Name nameM = Name.m("Function");
        Intrinsics.i(nameM, "identifier(...)");
        f49614s0 = new ClassId(fqName, nameM);
        FqName fqName2 = StandardNames.f49543x;
        Name nameM2 = Name.m("KFunction");
        Intrinsics.i(nameM2, "identifier(...)");
        f49615t0 = new ClassId(fqName2, nameM2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionClassDescriptor(StorageManager storageManager, PackageFragmentDescriptor containingDeclaration, FunctionTypeKind functionTypeKind, int i7) {
        super(storageManager, functionTypeKind.c(i7));
        Intrinsics.j(storageManager, "storageManager");
        Intrinsics.j(containingDeclaration, "containingDeclaration");
        Intrinsics.j(functionTypeKind, "functionTypeKind");
        this.f49616j0 = storageManager;
        this.f49617k0 = containingDeclaration;
        this.f49618l0 = functionTypeKind;
        this.f49619m0 = i7;
        this.f49620n0 = new a();
        this.f49621o0 = new FunctionClassScope(storageManager, this);
        ArrayList arrayList = new ArrayList();
        IntRange intRange = new IntRange(1, i7);
        ArrayList arrayList2 = new ArrayList(g.v(intRange, 10));
        Iterator<Integer> it = intRange.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            Variance variance = Variance.IN_VARIANCE;
            StringBuilder sb = new StringBuilder();
            sb.append('P');
            sb.append(iNextInt);
            F0(arrayList, this, variance, sb.toString());
            arrayList2.add(Unit.f48771a);
        }
        F0(arrayList, this, Variance.OUT_VARIANCE, "R");
        this.f49622p0 = CollectionsKt___CollectionsKt.S0(arrayList);
        this.f49623q0 = FunctionClassKind.Companion.a(this.f49618l0);
    }

    private static final void F0(ArrayList arrayList, FunctionClassDescriptor functionClassDescriptor, Variance variance, String str) {
        arrayList.add(TypeParameterDescriptorImpl.M0(functionClassDescriptor, Annotations.f49796c0.b(), false, variance, Name.m(str), arrayList.size(), functionClassDescriptor.f49616j0));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean D0() {
        return false;
    }

    public final int L0() {
        return this.f49619m0;
    }

    public Void M0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public List l() {
        return f.k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public PackageFragmentDescriptor b() {
        return this.f49617k0;
    }

    public final FunctionTypeKind P0() {
        return this.f49618l0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public List S() {
        return f.k();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public MemberScope.Empty p0() {
        return MemberScope.Empty.f51825b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
    public FunctionClassScope n0(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f49621o0;
    }

    public Void T0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ValueClassRepresentation d0() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public Modality f() {
        return Modality.ABSTRACT;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean f0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    public Annotations getAnnotations() {
        return Annotations.f49796c0.b();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public ClassKind getKind() {
        return ClassKind.INTERFACE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    public SourceElement getSource() {
        SourceElement NO_SOURCE = SourceElement.f49767a;
        Intrinsics.i(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    public DescriptorVisibility getVisibility() {
        DescriptorVisibility PUBLIC = DescriptorVisibilities.f49727e;
        Intrinsics.i(PUBLIC, "PUBLIC");
        return PUBLIC;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean i0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean isInline() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    public TypeConstructor k() {
        return this.f49620n0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean k0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean o0() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    public List q() {
        return this.f49622p0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public /* bridge */ /* synthetic */ ClassDescriptor q0() {
        return (ClassDescriptor) M0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean r() {
        return false;
    }

    public String toString() {
        String strF = getName().f();
        Intrinsics.i(strF, "asString(...)");
        return strF;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    public boolean u() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public /* bridge */ /* synthetic */ ClassConstructorDescriptor w() {
        return (ClassConstructorDescriptor) T0();
    }
}
