package com.google.android.libraries.navigation.internal.hy;

import com.google.android.libraries.navigation.internal.ya.aq;
import com.google.android.libraries.navigation.internal.ya.ar;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f26139a = Pattern.compile("^(\\d+)\\.(\\d+)\\.(\\d+)([^\\+]*)?(?:\\+.*)?$");

    public static f g(String str) {
        Matcher matcher = f26139a.matcher(str);
        ar.o(matcher.matches(), "Wrong format of version string: %s. Expected the string contains at least three number parts '<major>.<minor>.<point>' with optional '<suffix>' part. Presence of '+<metadata>' is allowed but ignored.", str);
        int i7 = Integer.parseInt(aq.b(matcher.group(1)));
        int i8 = Integer.parseInt(aq.b(matcher.group(2)));
        int i9 = Integer.parseInt(aq.b(matcher.group(3)));
        String strB = aq.b(matcher.group(4));
        com.google.android.libraries.navigation.internal.hz.a aVar = new com.google.android.libraries.navigation.internal.hz.a(i7, i8, i9);
        return new a(i7, i8, i9, strB, aVar, aq.c(strB) ? aVar.toString() : aVar.toString().concat(strB));
    }

    public abstract int a();

    public abstract int b();

    public abstract int c();

    public abstract com.google.android.libraries.navigation.internal.hz.b d();

    public abstract String e();

    public abstract String f();
}
