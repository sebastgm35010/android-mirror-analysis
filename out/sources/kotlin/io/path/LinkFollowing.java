package kotlin.io.path;

import com.umeng.analytics.pro.bc;
import j$.nio.file.FileVisitOption;
import j$.nio.file.LinkOption;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.w;
import kotlin.collections.x;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u000f\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011¨\u0006\u0017"}, d2 = {"Lkotlin/io/path/LinkFollowing;", "", "", "followLinks", "", "j$/nio/file/LinkOption", bc.aB, "(Z)[Lj$/nio/file/LinkOption;", "", "j$/nio/file/FileVisitOption", "b", "(Z)Ljava/util/Set;", "[Lj$/nio/file/LinkOption;", "nofollowLinkOption", bc.aL, "followLinkOption", "d", "Ljava/util/Set;", "nofollowVisitOption", "e", "followVisitOption", "<init>", "()V", "kotlin-stdlib-jdk7"}, k = 1, mv = {1, 9, 0})
public final class LinkFollowing {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkFollowing f49048a = new LinkFollowing();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final LinkOption[] nofollowLinkOption = {LinkOption.NOFOLLOW_LINKS};

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final LinkOption[] followLinkOption = new LinkOption[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final Set nofollowVisitOption = x.e();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final Set followVisitOption = w.d(FileVisitOption.FOLLOW_LINKS);

    private LinkFollowing() {
    }

    public final LinkOption[] a(boolean followLinks) {
        return followLinks ? followLinkOption : nofollowLinkOption;
    }

    public final Set b(boolean followLinks) {
        return followLinks ? followVisitOption : nofollowVisitOption;
    }
}
