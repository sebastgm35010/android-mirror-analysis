package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,860:1\n1#2:861\n*E\n"})
public class TypeCheckerState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f52257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f52258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f52259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TypeSystemContext f52260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AbstractTypePreparator f52261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractTypeRefiner f52262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f52263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f52264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayDeque f52265i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Set f52266j;

    public interface ForkPointContext {

        public static final class Default implements ForkPointContext {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private boolean f52267a;

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.ForkPointContext
            public void a(Function0 block) {
                Intrinsics.j(block, "block");
                if (this.f52267a) {
                    return;
                }
                this.f52267a = ((Boolean) block.invoke()).booleanValue();
            }

            public final boolean b() {
                return this.f52267a;
            }
        }

        void a(Function0 function0);
    }

    public enum LowerCapturedTypePolicy {
        CHECK_ONLY_LOWER,
        CHECK_SUBTYPE_AND_LOWER,
        SKIP_LOWER;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(f());
    }

    public static abstract class SupertypesPolicy {

        public static abstract class DoCustomTransform extends SupertypesPolicy {
            public DoCustomTransform() {
                super(null);
            }
        }

        @SourceDebugExtension({"SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState$SupertypesPolicy$LowerIfFlexible\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,860:1\n1#2:861\n*E\n"})
        public static final class LowerIfFlexible extends SupertypesPolicy {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final LowerIfFlexible f52268a = new LowerIfFlexible();

            private LowerIfFlexible() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.SupertypesPolicy
            public SimpleTypeMarker a(TypeCheckerState state, KotlinTypeMarker type) {
                Intrinsics.j(state, "state");
                Intrinsics.j(type, "type");
                return state.j().Q(type);
            }
        }

        public static final class None extends SupertypesPolicy {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final None f52269a = new None();

            private None() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.SupertypesPolicy
            public /* bridge */ /* synthetic */ SimpleTypeMarker a(TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker) {
                return (SimpleTypeMarker) b(typeCheckerState, kotlinTypeMarker);
            }

            public Void b(TypeCheckerState state, KotlinTypeMarker type) {
                Intrinsics.j(state, "state");
                Intrinsics.j(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            }
        }

        @SourceDebugExtension({"SMAP\nAbstractTypeChecker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractTypeChecker.kt\norg/jetbrains/kotlin/types/TypeCheckerState$SupertypesPolicy$UpperIfFlexible\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,860:1\n1#2:861\n*E\n"})
        public static final class UpperIfFlexible extends SupertypesPolicy {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final UpperIfFlexible f52270a = new UpperIfFlexible();

            private UpperIfFlexible() {
                super(null);
            }

            @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.SupertypesPolicy
            public SimpleTypeMarker a(TypeCheckerState state, KotlinTypeMarker type) {
                Intrinsics.j(state, "state");
                Intrinsics.j(type, "type");
                return state.j().q(type);
            }
        }

        public /* synthetic */ SupertypesPolicy(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract SimpleTypeMarker a(TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker);

        private SupertypesPolicy() {
        }
    }

    public TypeCheckerState(boolean z6, boolean z7, boolean z8, TypeSystemContext typeSystemContext, AbstractTypePreparator kotlinTypePreparator, AbstractTypeRefiner kotlinTypeRefiner) {
        Intrinsics.j(typeSystemContext, "typeSystemContext");
        Intrinsics.j(kotlinTypePreparator, "kotlinTypePreparator");
        Intrinsics.j(kotlinTypeRefiner, "kotlinTypeRefiner");
        this.f52257a = z6;
        this.f52258b = z7;
        this.f52259c = z8;
        this.f52260d = typeSystemContext;
        this.f52261e = kotlinTypePreparator;
        this.f52262f = kotlinTypeRefiner;
    }

    public static /* synthetic */ Boolean d(TypeCheckerState typeCheckerState, KotlinTypeMarker kotlinTypeMarker, KotlinTypeMarker kotlinTypeMarker2, boolean z6, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addSubtypeConstraint");
        }
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        return typeCheckerState.c(kotlinTypeMarker, kotlinTypeMarker2, z6);
    }

    public Boolean c(KotlinTypeMarker subType, KotlinTypeMarker superType, boolean z6) {
        Intrinsics.j(subType, "subType");
        Intrinsics.j(superType, "superType");
        return null;
    }

    public final void e() {
        ArrayDeque arrayDeque = this.f52265i;
        Intrinsics.g(arrayDeque);
        arrayDeque.clear();
        Set set = this.f52266j;
        Intrinsics.g(set);
        set.clear();
        this.f52264h = false;
    }

    public boolean f(KotlinTypeMarker subType, KotlinTypeMarker superType) {
        Intrinsics.j(subType, "subType");
        Intrinsics.j(superType, "superType");
        return true;
    }

    public LowerCapturedTypePolicy g(SimpleTypeMarker subType, CapturedTypeMarker superType) {
        Intrinsics.j(subType, "subType");
        Intrinsics.j(superType, "superType");
        return LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER;
    }

    public final ArrayDeque h() {
        return this.f52265i;
    }

    public final Set i() {
        return this.f52266j;
    }

    public final TypeSystemContext j() {
        return this.f52260d;
    }

    public final void k() {
        this.f52264h = true;
        if (this.f52265i == null) {
            this.f52265i = new ArrayDeque(4);
        }
        if (this.f52266j == null) {
            this.f52266j = SmartSet.f52514g0.a();
        }
    }

    public final boolean l(KotlinTypeMarker type) {
        Intrinsics.j(type, "type");
        return this.f52259c && this.f52260d.l0(type);
    }

    public final boolean m() {
        return this.f52257a;
    }

    public final boolean n() {
        return this.f52258b;
    }

    public final KotlinTypeMarker o(KotlinTypeMarker type) {
        Intrinsics.j(type, "type");
        return this.f52261e.a(type);
    }

    public final KotlinTypeMarker p(KotlinTypeMarker type) {
        Intrinsics.j(type, "type");
        return this.f52262f.a(type);
    }

    public boolean q(Function1 block) {
        Intrinsics.j(block, "block");
        ForkPointContext.Default r6 = new ForkPointContext.Default();
        block.invoke(r6);
        return r6.b();
    }
}
