package kotlin.text;

import java.util.List;
import java.util.regex.Matcher;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class MatcherMatchResult implements MatchResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matcher f52754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f52755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MatchGroupCollection f52756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List f52757d;

    public MatcherMatchResult(Matcher matcher, CharSequence input) {
        Intrinsics.j(matcher, "matcher");
        Intrinsics.j(input, "input");
        this.f52754a = matcher;
        this.f52755b = input;
        this.f52756c = new MatcherMatchResult$groups$1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final java.util.regex.MatchResult d() {
        return this.f52754a;
    }

    @Override // kotlin.text.MatchResult
    public MatchResult.Destructured a() {
        return MatchResult.DefaultImpls.a(this);
    }

    @Override // kotlin.text.MatchResult
    public List b() {
        if (this.f52757d == null) {
            this.f52757d = new AbstractList<String>() { // from class: kotlin.text.MatcherMatchResult$groupValues$1
                @Override // kotlin.collections.AbstractCollection, java.util.Collection
                public final /* bridge */ boolean contains(Object obj) {
                    if (obj instanceof String) {
                        return h((String) obj);
                    }
                    return false;
                }

                @Override // kotlin.collections.AbstractCollection
                public int g() {
                    return this.f52758f0.d().groupCount() + 1;
                }

                public /* bridge */ boolean h(String str) {
                    return super.contains(str);
                }

                @Override // kotlin.collections.AbstractList, java.util.List
                public final /* bridge */ int indexOf(Object obj) {
                    if (obj instanceof String) {
                        return s((String) obj);
                    }
                    return -1;
                }

                @Override // kotlin.collections.AbstractList, java.util.List
                public final /* bridge */ int lastIndexOf(Object obj) {
                    if (obj instanceof String) {
                        return t((String) obj);
                    }
                    return -1;
                }

                @Override // kotlin.collections.AbstractList, java.util.List
                /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
                public String get(int index) {
                    String strGroup = this.f52758f0.d().group(index);
                    return strGroup == null ? "" : strGroup;
                }

                public /* bridge */ int s(String str) {
                    return super.indexOf(str);
                }

                public /* bridge */ int t(String str) {
                    return super.lastIndexOf(str);
                }
            };
        }
        List list = this.f52757d;
        Intrinsics.g(list);
        return list;
    }
}
