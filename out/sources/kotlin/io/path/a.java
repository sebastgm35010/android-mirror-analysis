package kotlin.io.path;

import j$.nio.file.FileVisitResult;
import j$.nio.file.Files;
import j$.nio.file.Path;
import j$.nio.file.SimpleFileVisitor;
import j$.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
final class a extends SimpleFileVisitor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f49073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f49074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayDeque f49075c = new ArrayDeque();

    public a(boolean z6) {
        this.f49073a = z6;
    }

    @Override // j$.nio.file.SimpleFileVisitor, j$.nio.file.FileVisitor
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) {
        Intrinsics.j(dir, "dir");
        Intrinsics.j(attrs, "attrs");
        this.f49075c.add(new b(dir, attrs.fileKey(), this.f49074b));
        FileVisitResult fileVisitResultPreVisitDirectory = super.preVisitDirectory(dir, attrs);
        Intrinsics.i(fileVisitResultPreVisitDirectory, "preVisitDirectory(...)");
        return fileVisitResultPreVisitDirectory;
    }

    public final List b(b directoryNode) {
        Intrinsics.j(directoryNode, "directoryNode");
        this.f49074b = directoryNode;
        Files.walkFileTree(directoryNode.d(), LinkFollowing.f49048a.b(this.f49073a), 1, this);
        this.f49075c.removeFirst();
        ArrayDeque arrayDeque = this.f49075c;
        this.f49075c = new ArrayDeque();
        return arrayDeque;
    }

    @Override // j$.nio.file.SimpleFileVisitor, j$.nio.file.FileVisitor
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
        Intrinsics.j(file, "file");
        Intrinsics.j(attrs, "attrs");
        this.f49075c.add(new b(file, null, this.f49074b));
        FileVisitResult fileVisitResultVisitFile = super.visitFile(file, attrs);
        Intrinsics.i(fileVisitResultVisitFile, "visitFile(...)");
        return fileVisitResultVisitFile;
    }
}
