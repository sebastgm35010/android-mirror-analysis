package j$.desugar.sun.nio.fs;

import j$.nio.file.attribute.BasicFileAttributes;
import j$.nio.file.attribute.v;

/* JADX INFO: loaded from: classes2.dex */
final class c implements BasicFileAttributes {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f48004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f48005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f48006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f48007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f48008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f48009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f48010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f48011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f48012i;

    public c(v vVar, v vVar2, v vVar3, boolean z6, boolean z7, boolean z8, boolean z9, long j7, Integer num) {
        this.f48004a = vVar;
        this.f48005b = vVar2;
        this.f48006c = vVar3;
        this.f48007d = z6;
        this.f48008e = z7;
        this.f48009f = z8;
        this.f48010g = z9;
        this.f48011h = j7;
        this.f48012i = num;
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final v creationTime() {
        return this.f48006c;
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final Object fileKey() {
        return this.f48012i;
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final boolean isDirectory() {
        return this.f48008e;
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final boolean isOther() {
        return this.f48010g;
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final boolean isRegularFile() {
        return this.f48007d;
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final boolean isSymbolicLink() {
        return this.f48009f;
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final v lastAccessTime() {
        return this.f48005b;
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final v lastModifiedTime() {
        return this.f48004a;
    }

    @Override // j$.nio.file.attribute.BasicFileAttributes
    public final long size() {
        return this.f48011h;
    }
}
