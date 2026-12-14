package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;

/* JADX INFO: loaded from: classes7.dex */
public final class JvmFlags {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final JvmFlags f51361a = new JvmFlags();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Flags.BooleanFlagField f51362b = Flags.FlagField.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Flags.BooleanFlagField f51363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Flags.BooleanFlagField f51364d;

    static {
        Flags.BooleanFlagField booleanFlagFieldC = Flags.FlagField.c();
        f51363c = booleanFlagFieldC;
        f51364d = Flags.FlagField.b(booleanFlagFieldC);
    }

    private JvmFlags() {
    }

    public final Flags.BooleanFlagField a() {
        return f51362b;
    }
}
