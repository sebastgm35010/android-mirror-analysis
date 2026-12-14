package kotlin.reflect.jvm.internal.impl.name;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes7.dex */
public final class NameUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NameUtils f51410a = new NameUtils();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Regex f51411b = new Regex("[^\\p{L}\\p{Digit}]");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f51412c = "$context_receiver";

    private NameUtils() {
    }

    public static final Name a(int i7) {
        Name nameM = Name.m(f51412c + '_' + i7);
        Intrinsics.i(nameM, "identifier(...)");
        return nameM;
    }

    public static final String b(String name) {
        Intrinsics.j(name, "name");
        return f51411b.e(name, "_");
    }
}
