package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nRenderingUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderingUtils.kt\norg/jetbrains/kotlin/renderer/RenderingUtilsKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,78:1\n1088#2,2:79\n*S KotlinDebug\n*F\n+ 1 RenderingUtils.kt\norg/jetbrains/kotlin/renderer/RenderingUtilsKt\n*L\n30#1:79,2\n*E\n"})
public final class RenderingUtilsKt {
    public static final String a(FqNameUnsafe fqNameUnsafe) {
        Intrinsics.j(fqNameUnsafe, "<this>");
        List listH = fqNameUnsafe.h();
        Intrinsics.i(listH, "pathSegments(...)");
        return c(listH);
    }

    public static final String b(Name name) {
        Intrinsics.j(name, "<this>");
        if (!e(name)) {
            String strF = name.f();
            Intrinsics.i(strF, "asString(...)");
            return strF;
        }
        StringBuilder sb = new StringBuilder();
        String strF2 = name.f();
        Intrinsics.i(strF2, "asString(...)");
        sb.append('`' + strF2);
        sb.append('`');
        return sb.toString();
    }

    public static final String c(List pathSegments) {
        Intrinsics.j(pathSegments, "pathSegments");
        StringBuilder sb = new StringBuilder();
        Iterator it = pathSegments.iterator();
        while (it.hasNext()) {
            Name name = (Name) it.next();
            if (sb.length() > 0) {
                sb.append(FileUtils.FILE_EXTENSION_SEPARATOR);
            }
            sb.append(b(name));
        }
        String string = sb.toString();
        Intrinsics.i(string, "toString(...)");
        return string;
    }

    public static final String d(String lowerRendered, String lowerPrefix, String upperRendered, String upperPrefix, String foldedPrefix) {
        Intrinsics.j(lowerRendered, "lowerRendered");
        Intrinsics.j(lowerPrefix, "lowerPrefix");
        Intrinsics.j(upperRendered, "upperRendered");
        Intrinsics.j(upperPrefix, "upperPrefix");
        Intrinsics.j(foldedPrefix, "foldedPrefix");
        if (kotlin.text.m.I(lowerRendered, lowerPrefix, false, 2, null) && kotlin.text.m.I(upperRendered, upperPrefix, false, 2, null)) {
            String strSubstring = lowerRendered.substring(lowerPrefix.length());
            Intrinsics.i(strSubstring, "substring(...)");
            String strSubstring2 = upperRendered.substring(upperPrefix.length());
            Intrinsics.i(strSubstring2, "substring(...)");
            String str = foldedPrefix + strSubstring;
            if (Intrinsics.e(strSubstring, strSubstring2)) {
                return str;
            }
            if (f(strSubstring, strSubstring2)) {
                return str + '!';
            }
        }
        return null;
    }

    private static final boolean e(Name name) {
        String strF = name.f();
        Intrinsics.i(strF, "asString(...)");
        if (!KeywordStringsGenerated.f51665a.contains(strF)) {
            for (int i7 = 0; i7 < strF.length(); i7++) {
                char cCharAt = strF.charAt(i7);
                if (Character.isLetterOrDigit(cCharAt) || cCharAt == '_') {
                }
            }
            if (strF.length() != 0 && Character.isJavaIdentifierStart(strF.codePointAt(0))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x003e  */
    /* JADX WARN: Instruction removed from duplicated block: B:8:0x003e, please report this as an issue */
    public static final boolean f(String lower, String upper) {
        Intrinsics.j(lower, "lower");
        Intrinsics.j(upper, "upper");
        if (!Intrinsics.e(lower, kotlin.text.m.E(upper, "?", "", false, 4, null))) {
            if (kotlin.text.m.u(upper, "?", false, 2, null)) {
                if (!Intrinsics.e(lower + '?', upper)) {
                    if (Intrinsics.e('(' + lower + ")?", upper)) {
                        return false;
                    }
                }
            } else {
                if (Intrinsics.e('(' + lower + ")?", upper)) {
                    return false;
                }
            }
        }
        return true;
    }
}
