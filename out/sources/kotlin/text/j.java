package kotlin.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes7.dex */
public abstract class j extends i {
    public static StringBuilder i(StringBuilder sb, String... value) {
        Intrinsics.j(sb, "<this>");
        Intrinsics.j(value, "value");
        for (String str : value) {
            sb.append(str);
        }
        return sb;
    }
}
