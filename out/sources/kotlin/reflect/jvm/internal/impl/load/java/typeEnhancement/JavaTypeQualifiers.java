package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
public final class JavaTypeQualifiers {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Companion f50551e = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final JavaTypeQualifiers f50552f = new JavaTypeQualifiers(null, null, false, false, 8, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NullabilityQualifier f50553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutabilityQualifier f50554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f50555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f50556d;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final JavaTypeQualifiers a() {
            return JavaTypeQualifiers.f50552f;
        }

        private Companion() {
        }
    }

    public JavaTypeQualifiers(NullabilityQualifier nullabilityQualifier, MutabilityQualifier mutabilityQualifier, boolean z6, boolean z7) {
        this.f50553a = nullabilityQualifier;
        this.f50554b = mutabilityQualifier;
        this.f50555c = z6;
        this.f50556d = z7;
    }

    public final boolean b() {
        return this.f50555c;
    }

    public final MutabilityQualifier c() {
        return this.f50554b;
    }

    public final NullabilityQualifier d() {
        return this.f50553a;
    }

    public final boolean e() {
        return this.f50556d;
    }

    public /* synthetic */ JavaTypeQualifiers(NullabilityQualifier nullabilityQualifier, MutabilityQualifier mutabilityQualifier, boolean z6, boolean z7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(nullabilityQualifier, mutabilityQualifier, z6, (i7 & 8) != 0 ? false : z7);
    }
}
