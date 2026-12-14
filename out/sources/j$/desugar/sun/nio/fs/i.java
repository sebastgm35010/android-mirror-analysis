package j$.desugar.sun.nio.fs;

import j$.nio.file.AbstractC0875i;
import j$.nio.file.F;
import j$.nio.file.O;
import j$.nio.file.Path;
import j$.nio.file.attribute.E;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends AbstractC0875i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f48020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f48021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m f48022c;

    public i(m mVar, String str, String str2) {
        this.f48022c = mVar;
        this.f48020a = str;
        this.f48021b = str2;
    }

    @Override // j$.nio.file.AbstractC0875i
    public final Iterable a() {
        throw new UnsupportedOperationException("");
    }

    @Override // j$.nio.file.AbstractC0875i
    public final Path b(String str, String[] strArr) {
        if (strArr.length != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            for (String str2 : strArr) {
                if (!str2.isEmpty()) {
                    if (sb.length() > 0) {
                        sb.append('/');
                    }
                    sb.append(str2);
                }
            }
            str = sb.toString();
        }
        return new o(this, str, this.f48020a, this.f48021b);
    }

    @Override // j$.nio.file.AbstractC0875i
    public final F c(String str) {
        int iIndexOf = str.indexOf(58);
        if (iIndexOf <= 0 || iIndexOf == str.length()) {
            throw new IllegalArgumentException(String.format("Requested <syntax>:<pattern> spliterator(':') position(%d) is out of bound in %s", Integer.valueOf(iIndexOf), str));
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring.equalsIgnoreCase("glob")) {
            strSubstring2 = g.e(strSubstring2);
        } else if (!strSubstring.equalsIgnoreCase("regex")) {
            throw new UnsupportedOperationException("Syntax '" + strSubstring + "' not recognized");
        }
        final Pattern patternCompile = Pattern.compile(strSubstring2);
        return new F() { // from class: j$.desugar.sun.nio.fs.h
            @Override // j$.nio.file.F
            public final boolean a(Path path) {
                return patternCompile.matcher(path.toString()).matches();
            }
        };
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // j$.nio.file.AbstractC0875i
    public final Iterable d() {
        return g.b(new Object[]{new o(this, "/", this.f48020a, this.f48021b)});
    }

    @Override // j$.nio.file.AbstractC0875i
    public final String e() {
        return "/";
    }

    @Override // j$.nio.file.AbstractC0875i
    public final E f() {
        throw new UnsupportedOperationException();
    }

    @Override // j$.nio.file.AbstractC0875i
    public final boolean g() {
        return false;
    }

    @Override // j$.nio.file.AbstractC0875i
    public final O h() {
        throw new UnsupportedOperationException();
    }

    @Override // j$.nio.file.AbstractC0875i
    public final j$.nio.file.spi.c i() {
        return this.f48022c;
    }

    @Override // j$.nio.file.AbstractC0875i
    public final boolean isOpen() {
        return true;
    }

    @Override // j$.nio.file.AbstractC0875i
    public final Set j() {
        return g.c(new Object[]{"basic"});
    }
}
