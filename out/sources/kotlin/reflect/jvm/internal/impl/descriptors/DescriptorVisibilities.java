package kotlin.reflect.jvm.internal.impl.descriptors;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.mapbox.api.directions.v5.DirectionsCriteria;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.collections.x;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.SuperCallReceiverValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ThisClassReceiver;
import kotlin.reflect.jvm.internal.impl.types.DynamicTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.util.ModuleVisibilityHelper;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

/* JADX INFO: loaded from: classes7.dex */
public class DescriptorVisibilities {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DescriptorVisibility f49723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DescriptorVisibility f49724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DescriptorVisibility f49725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final DescriptorVisibility f49726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DescriptorVisibility f49727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final DescriptorVisibility f49728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DescriptorVisibility f49729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final DescriptorVisibility f49730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final DescriptorVisibility f49731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Set f49732j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map f49733k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final DescriptorVisibility f49734l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final ReceiverValue f49735m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final ReceiverValue f49736n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final ReceiverValue f49737o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final ModuleVisibilityHelper f49738p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Map f49739q;

    static class a implements ReceiverValue {
        a() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue
        public KotlinType getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    static class b implements ReceiverValue {
        b() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue
        public KotlinType getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    static class c implements ReceiverValue {
        c() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue
        public KotlinType getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    static class d extends DelegatedDescriptorVisibility {
        d(Visibility visibility) {
            super(visibility);
        }

        private static /* synthetic */ void g(int i7) {
            Object[] objArr = new Object[3];
            if (i7 == 1) {
                objArr[0] = "what";
            } else if (i7 != 2) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = TypedValues.TransitionType.S_FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
            if (i7 == 1 || i7 == 2) {
                objArr[2] = "isVisible";
            } else {
                objArr[2] = "hasContainingSourceFile";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private boolean h(DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor == null) {
                g(0);
            }
            return DescriptorUtils.j(declarationDescriptor) != SourceFile.f49768a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        public boolean e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z6) {
            if (declarationDescriptorWithVisibility == 0) {
                g(1);
            }
            if (declarationDescriptor == null) {
                g(2);
            }
            if (DescriptorUtils.J(declarationDescriptorWithVisibility) && h(declarationDescriptor)) {
                return DescriptorVisibilities.f(declarationDescriptorWithVisibility, declarationDescriptor);
            }
            if (declarationDescriptorWithVisibility instanceof ConstructorDescriptor) {
                ClassifierDescriptorWithTypeParameters classifierDescriptorWithTypeParametersB = ((ConstructorDescriptor) declarationDescriptorWithVisibility).b();
                if (z6 && DescriptorUtils.G(classifierDescriptorWithTypeParametersB) && DescriptorUtils.J(classifierDescriptorWithTypeParametersB) && (declarationDescriptor instanceof ConstructorDescriptor) && DescriptorUtils.J(declarationDescriptor.b()) && DescriptorVisibilities.f(declarationDescriptorWithVisibility, declarationDescriptor)) {
                    return true;
                }
            }
            while (declarationDescriptorWithVisibility != 0) {
                declarationDescriptorWithVisibility = declarationDescriptorWithVisibility.b();
                if (((declarationDescriptorWithVisibility instanceof ClassDescriptor) && !DescriptorUtils.x(declarationDescriptorWithVisibility)) || (declarationDescriptorWithVisibility instanceof PackageFragmentDescriptor)) {
                    break;
                }
            }
            if (declarationDescriptorWithVisibility == 0) {
                return false;
            }
            while (declarationDescriptor != null) {
                if (declarationDescriptorWithVisibility == declarationDescriptor) {
                    return true;
                }
                if (declarationDescriptor instanceof PackageFragmentDescriptor) {
                    return (declarationDescriptorWithVisibility instanceof PackageFragmentDescriptor) && ((PackageFragmentDescriptor) declarationDescriptorWithVisibility).d().equals(((PackageFragmentDescriptor) declarationDescriptor).d()) && DescriptorUtils.b(declarationDescriptor, declarationDescriptorWithVisibility);
                }
                declarationDescriptor = declarationDescriptor.b();
            }
            return false;
        }
    }

    static class e extends DelegatedDescriptorVisibility {
        e(Visibility visibility) {
            super(visibility);
        }

        private static /* synthetic */ void g(int i7) {
            Object[] objArr = new Object[3];
            if (i7 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = TypedValues.TransitionType.S_FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        public boolean e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z6) {
            DeclarationDescriptor declarationDescriptorQ;
            if (declarationDescriptorWithVisibility == null) {
                g(0);
            }
            if (declarationDescriptor == null) {
                g(1);
            }
            if (DescriptorVisibilities.f49723a.e(receiverValue, declarationDescriptorWithVisibility, declarationDescriptor, z6)) {
                if (receiverValue == DescriptorVisibilities.f49736n) {
                    return true;
                }
                if (receiverValue != DescriptorVisibilities.f49735m && (declarationDescriptorQ = DescriptorUtils.q(declarationDescriptorWithVisibility, ClassDescriptor.class)) != null && (receiverValue instanceof ThisClassReceiver)) {
                    return ((ThisClassReceiver) receiverValue).i().a().equals(declarationDescriptorQ.a());
                }
            }
            return false;
        }
    }

    static class f extends DelegatedDescriptorVisibility {
        f(Visibility visibility) {
            super(visibility);
        }

        private static /* synthetic */ void g(int i7) {
            Object[] objArr = new Object[3];
            if (i7 == 1) {
                objArr[0] = TypedValues.TransitionType.S_FROM;
            } else if (i7 == 2) {
                objArr[0] = "whatDeclaration";
            } else if (i7 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "fromClass";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
            if (i7 == 2 || i7 == 3) {
                objArr[2] = "doesReceiverFitForProtectedVisibility";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private boolean h(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, ClassDescriptor classDescriptor) {
            if (declarationDescriptorWithVisibility == null) {
                g(2);
            }
            if (classDescriptor == null) {
                g(3);
            }
            if (receiverValue == DescriptorVisibilities.f49737o) {
                return false;
            }
            if (!(declarationDescriptorWithVisibility instanceof CallableMemberDescriptor) || (declarationDescriptorWithVisibility instanceof ConstructorDescriptor) || receiverValue == DescriptorVisibilities.f49736n) {
                return true;
            }
            if (receiverValue == DescriptorVisibilities.f49735m || receiverValue == null) {
                return false;
            }
            KotlinType kotlinTypeB = receiverValue instanceof SuperCallReceiverValue ? ((SuperCallReceiverValue) receiverValue).b() : receiverValue.getType();
            return DescriptorUtils.I(kotlinTypeB, classDescriptor) || DynamicTypesKt.a(kotlinTypeB);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        public boolean e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z6) {
            ClassDescriptor classDescriptor;
            if (declarationDescriptorWithVisibility == null) {
                g(0);
            }
            if (declarationDescriptor == null) {
                g(1);
            }
            ClassDescriptor classDescriptor2 = (ClassDescriptor) DescriptorUtils.q(declarationDescriptorWithVisibility, ClassDescriptor.class);
            ClassDescriptor classDescriptor3 = (ClassDescriptor) DescriptorUtils.r(declarationDescriptor, ClassDescriptor.class, false);
            if (classDescriptor3 == null) {
                return false;
            }
            if (classDescriptor2 != null && DescriptorUtils.x(classDescriptor2) && (classDescriptor = (ClassDescriptor) DescriptorUtils.q(classDescriptor2, ClassDescriptor.class)) != null && DescriptorUtils.H(classDescriptor3, classDescriptor)) {
                return true;
            }
            DeclarationDescriptorWithVisibility declarationDescriptorWithVisibilityM = DescriptorUtils.M(declarationDescriptorWithVisibility);
            ClassDescriptor classDescriptor4 = (ClassDescriptor) DescriptorUtils.q(declarationDescriptorWithVisibilityM, ClassDescriptor.class);
            if (classDescriptor4 == null) {
                return false;
            }
            if (DescriptorUtils.H(classDescriptor3, classDescriptor4) && h(receiverValue, declarationDescriptorWithVisibilityM, classDescriptor3)) {
                return true;
            }
            return e(receiverValue, declarationDescriptorWithVisibility, classDescriptor3.b(), z6);
        }
    }

    static class g extends DelegatedDescriptorVisibility {
        g(Visibility visibility) {
            super(visibility);
        }

        private static /* synthetic */ void g(int i7) {
            Object[] objArr = new Object[3];
            if (i7 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = TypedValues.TransitionType.S_FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        public boolean e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z6) {
            if (declarationDescriptorWithVisibility == null) {
                g(0);
            }
            if (declarationDescriptor == null) {
                g(1);
            }
            if (DescriptorUtils.g(declarationDescriptor).y(DescriptorUtils.g(declarationDescriptorWithVisibility))) {
                return DescriptorVisibilities.f49738p.a(declarationDescriptorWithVisibility, declarationDescriptor);
            }
            return false;
        }
    }

    static class h extends DelegatedDescriptorVisibility {
        h(Visibility visibility) {
            super(visibility);
        }

        private static /* synthetic */ void g(int i7) {
            Object[] objArr = new Object[3];
            if (i7 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = TypedValues.TransitionType.S_FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        public boolean e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z6) {
            if (declarationDescriptorWithVisibility == null) {
                g(0);
            }
            if (declarationDescriptor == null) {
                g(1);
            }
            return true;
        }
    }

    static class i extends DelegatedDescriptorVisibility {
        i(Visibility visibility) {
            super(visibility);
        }

        private static /* synthetic */ void g(int i7) {
            Object[] objArr = new Object[3];
            if (i7 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = TypedValues.TransitionType.S_FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        public boolean e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z6) {
            if (declarationDescriptorWithVisibility == null) {
                g(0);
            }
            if (declarationDescriptor == null) {
                g(1);
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }
    }

    static class j extends DelegatedDescriptorVisibility {
        j(Visibility visibility) {
            super(visibility);
        }

        private static /* synthetic */ void g(int i7) {
            Object[] objArr = new Object[3];
            if (i7 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = TypedValues.TransitionType.S_FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        public boolean e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z6) {
            if (declarationDescriptorWithVisibility == null) {
                g(0);
            }
            if (declarationDescriptor == null) {
                g(1);
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }
    }

    static class k extends DelegatedDescriptorVisibility {
        k(Visibility visibility) {
            super(visibility);
        }

        private static /* synthetic */ void g(int i7) {
            Object[] objArr = new Object[3];
            if (i7 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = TypedValues.TransitionType.S_FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        public boolean e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z6) {
            if (declarationDescriptorWithVisibility == null) {
                g(0);
            }
            if (declarationDescriptor == null) {
                g(1);
            }
            return false;
        }
    }

    static class l extends DelegatedDescriptorVisibility {
        l(Visibility visibility) {
            super(visibility);
        }

        private static /* synthetic */ void g(int i7) {
            Object[] objArr = new Object[3];
            if (i7 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = TypedValues.TransitionType.S_FROM;
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
        public boolean e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z6) {
            if (declarationDescriptorWithVisibility == null) {
                g(0);
            }
            if (declarationDescriptor == null) {
                g(1);
            }
            return false;
        }
    }

    static {
        d dVar = new d(Visibilities.Private.f49777c);
        f49723a = dVar;
        e eVar = new e(Visibilities.PrivateToThis.f49778c);
        f49724b = eVar;
        f fVar = new f(Visibilities.Protected.f49779c);
        f49725c = fVar;
        g gVar = new g(Visibilities.Internal.f49774c);
        f49726d = gVar;
        h hVar = new h(Visibilities.Public.f49780c);
        f49727e = hVar;
        i iVar = new i(Visibilities.Local.f49776c);
        f49728f = iVar;
        j jVar = new j(Visibilities.Inherited.f49773c);
        f49729g = jVar;
        k kVar = new k(Visibilities.InvisibleFake.f49775c);
        f49730h = kVar;
        l lVar = new l(Visibilities.Unknown.f49781c);
        f49731i = lVar;
        f49732j = Collections.unmodifiableSet(x.h(dVar, eVar, gVar, iVar));
        HashMap mapE = CollectionsKt.e(4);
        mapE.put(eVar, 0);
        mapE.put(dVar, 0);
        mapE.put(gVar, 1);
        mapE.put(fVar, 1);
        mapE.put(hVar, 2);
        f49733k = Collections.unmodifiableMap(mapE);
        f49734l = hVar;
        f49735m = new a();
        f49736n = new b();
        f49737o = new c();
        Iterator it = ServiceLoader.load(ModuleVisibilityHelper.class, ModuleVisibilityHelper.class.getClassLoader()).iterator();
        f49738p = it.hasNext() ? (ModuleVisibilityHelper) it.next() : ModuleVisibilityHelper.EMPTY.f52438a;
        f49739q = new HashMap();
        i(dVar);
        i(eVar);
        i(fVar);
        i(gVar);
        i(hVar);
        i(iVar);
        i(jVar);
        i(kVar);
        i(lVar);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    private static /* synthetic */ void a(int i7) {
        String str = i7 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i7 != 16 ? 3 : 2];
        if (i7 != 1 && i7 != 3 && i7 != 5 && i7 != 7) {
            switch (i7) {
                case 9:
                    objArr[0] = TypedValues.TransitionType.S_FROM;
                    break;
                case 10:
                case 12:
                    objArr[0] = DirectionsCriteria.SOURCE_FIRST;
                    break;
                case 11:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = TypedValues.TransitionType.S_FROM;
        }
        if (i7 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i7) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case 4:
            case 5:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case 6:
            case 7:
                objArr[2] = "inSameFile";
                break;
            case 8:
            case 9:
                objArr[2] = "findInvisibleMember";
                break;
            case 10:
            case 11:
                objArr[2] = "compareLocal";
                break;
            case 12:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i7 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    public static Integer d(DescriptorVisibility descriptorVisibility, DescriptorVisibility descriptorVisibility2) {
        if (descriptorVisibility == null) {
            a(12);
        }
        if (descriptorVisibility2 == null) {
            a(13);
        }
        Integer numA = descriptorVisibility.a(descriptorVisibility2);
        if (numA != null) {
            return numA;
        }
        Integer numA2 = descriptorVisibility2.a(descriptorVisibility);
        if (numA2 != null) {
            return Integer.valueOf(-numA2.intValue());
        }
        return null;
    }

    public static DeclarationDescriptorWithVisibility e(ReceiverValue receiverValue, DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z6) {
        DeclarationDescriptorWithVisibility declarationDescriptorWithVisibilityE;
        if (declarationDescriptorWithVisibility == null) {
            a(8);
        }
        if (declarationDescriptor == null) {
            a(9);
        }
        for (DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility2 = (DeclarationDescriptorWithVisibility) declarationDescriptorWithVisibility.a(); declarationDescriptorWithVisibility2 != null && declarationDescriptorWithVisibility2.getVisibility() != f49728f; declarationDescriptorWithVisibility2 = (DeclarationDescriptorWithVisibility) DescriptorUtils.q(declarationDescriptorWithVisibility2, DeclarationDescriptorWithVisibility.class)) {
            if (!declarationDescriptorWithVisibility2.getVisibility().e(receiverValue, declarationDescriptorWithVisibility2, declarationDescriptor, z6)) {
                return declarationDescriptorWithVisibility2;
            }
        }
        if (!(declarationDescriptorWithVisibility instanceof TypeAliasConstructorDescriptor) || (declarationDescriptorWithVisibilityE = e(receiverValue, ((TypeAliasConstructorDescriptor) declarationDescriptorWithVisibility).C(), declarationDescriptor, z6)) == null) {
            return null;
        }
        return declarationDescriptorWithVisibilityE;
    }

    public static boolean f(DeclarationDescriptor declarationDescriptor, DeclarationDescriptor declarationDescriptor2) {
        if (declarationDescriptor == null) {
            a(6);
        }
        if (declarationDescriptor2 == null) {
            a(7);
        }
        SourceFile sourceFileJ = DescriptorUtils.j(declarationDescriptor2);
        if (sourceFileJ != SourceFile.f49768a) {
            return sourceFileJ.equals(DescriptorUtils.j(declarationDescriptor));
        }
        return false;
    }

    public static boolean g(DescriptorVisibility descriptorVisibility) {
        if (descriptorVisibility == null) {
            a(14);
        }
        return descriptorVisibility == f49723a || descriptorVisibility == f49724b;
    }

    public static boolean h(DeclarationDescriptorWithVisibility declarationDescriptorWithVisibility, DeclarationDescriptor declarationDescriptor, boolean z6) {
        if (declarationDescriptorWithVisibility == null) {
            a(2);
        }
        if (declarationDescriptor == null) {
            a(3);
        }
        return e(f49736n, declarationDescriptorWithVisibility, declarationDescriptor, z6) == null;
    }

    private static void i(DescriptorVisibility descriptorVisibility) {
        f49739q.put(descriptorVisibility.b(), descriptorVisibility);
    }

    public static DescriptorVisibility j(Visibility visibility) {
        if (visibility == null) {
            a(15);
        }
        DescriptorVisibility descriptorVisibility = (DescriptorVisibility) f49739q.get(visibility);
        if (descriptorVisibility != null) {
            return descriptorVisibility;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + visibility);
    }
}
