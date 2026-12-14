package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public abstract class CheckResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f52422a;

    public static final class IllegalFunctionName extends CheckResult {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final IllegalFunctionName f52423b = new IllegalFunctionName();

        private IllegalFunctionName() {
            super(false, null);
        }
    }

    public static final class IllegalSignature extends CheckResult {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f52424b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public IllegalSignature(String error) {
            super(false, null);
            Intrinsics.j(error, "error");
            this.f52424b = error;
        }
    }

    public static final class SuccessCheck extends CheckResult {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final SuccessCheck f52425b = new SuccessCheck();

        private SuccessCheck() {
            super(true, null);
        }
    }

    public /* synthetic */ CheckResult(boolean z6, DefaultConstructorMarker defaultConstructorMarker) {
        this(z6);
    }

    public final boolean a() {
        return this.f52422a;
    }

    private CheckResult(boolean z6) {
        this.f52422a = z6;
    }
}
