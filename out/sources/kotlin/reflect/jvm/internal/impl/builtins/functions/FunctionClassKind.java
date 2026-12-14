package kotlin.reflect.jvm.internal.impl.builtins.functions;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public enum FunctionClassKind {
    Function,
    SuspendFunction,
    KFunction,
    KSuspendFunction,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.a(f());

    @NotNull
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FunctionClassKind a(FunctionTypeKind functionTypeKind) {
            Intrinsics.j(functionTypeKind, "functionTypeKind");
            if (Intrinsics.e(functionTypeKind, FunctionTypeKind.Function.f49629e)) {
                return FunctionClassKind.Function;
            }
            if (Intrinsics.e(functionTypeKind, FunctionTypeKind.SuspendFunction.f49632e)) {
                return FunctionClassKind.SuspendFunction;
            }
            if (Intrinsics.e(functionTypeKind, FunctionTypeKind.KFunction.f49630e)) {
                return FunctionClassKind.KFunction;
            }
            return Intrinsics.e(functionTypeKind, FunctionTypeKind.KSuspendFunction.f49631e) ? FunctionClassKind.KSuspendFunction : FunctionClassKind.UNKNOWN;
        }

        private Companion() {
        }
    }
}
