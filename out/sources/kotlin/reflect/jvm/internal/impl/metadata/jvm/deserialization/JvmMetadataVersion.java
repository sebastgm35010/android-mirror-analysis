package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

/* JADX INFO: loaded from: classes7.dex */
public final class JvmMetadataVersion extends BinaryVersion {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Companion f51369h = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final JvmMetadataVersion f51370i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final JvmMetadataVersion f51371j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final JvmMetadataVersion f51372k;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f51373g;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        JvmMetadataVersion jvmMetadataVersion = new JvmMetadataVersion(2, 0, 0);
        f51370i = jvmMetadataVersion;
        f51371j = jvmMetadataVersion.m();
        f51372k = new JvmMetadataVersion(new int[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmMetadataVersion(int[] versionArray, boolean z6) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        Intrinsics.j(versionArray, "versionArray");
        this.f51373g = z6;
    }

    private final boolean i(JvmMetadataVersion jvmMetadataVersion) {
        if ((a() == 1 && b() == 0) || a() == 0) {
            return false;
        }
        return !l(jvmMetadataVersion);
    }

    private final boolean l(JvmMetadataVersion jvmMetadataVersion) {
        if (a() > jvmMetadataVersion.a()) {
            return true;
        }
        return a() >= jvmMetadataVersion.a() && b() > jvmMetadataVersion.b();
    }

    public final boolean h(JvmMetadataVersion metadataVersionFromLanguageVersion) {
        Intrinsics.j(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        if (a() == 2 && b() == 0) {
            JvmMetadataVersion jvmMetadataVersion = f51370i;
            if (jvmMetadataVersion.a() == 1 && jvmMetadataVersion.b() == 8) {
                return true;
            }
        }
        return i(metadataVersionFromLanguageVersion.k(this.f51373g));
    }

    public final boolean j() {
        return this.f51373g;
    }

    public final JvmMetadataVersion k(boolean z6) {
        JvmMetadataVersion jvmMetadataVersion = z6 ? f51370i : f51371j;
        return jvmMetadataVersion.l(this) ? jvmMetadataVersion : this;
    }

    public final JvmMetadataVersion m() {
        return (a() == 1 && b() == 9) ? new JvmMetadataVersion(2, 0, 0) : new JvmMetadataVersion(a(), b() + 1, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JvmMetadataVersion(int... numbers) {
        this(numbers, false);
        Intrinsics.j(numbers, "numbers");
    }
}
