package j$.nio.file;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class w implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f48131a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Path f48132b;

    w(Path path) {
        this.f48132b = path;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f48131a < this.f48132b.getNameCount();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i7 = this.f48131a;
        Path path = this.f48132b;
        if (i7 >= path.getNameCount()) {
            throw new NoSuchElementException();
        }
        Path name = path.getName(this.f48131a);
        this.f48131a++;
        return name;
    }
}
