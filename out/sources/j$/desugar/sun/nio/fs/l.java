package j$.desugar.sun.nio.fs;

import j$.nio.file.Path;
import java.io.File;
import java.io.IOException;
import java.nio.file.DirectoryIteratorException;
import java.nio.file.DirectoryStream;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class l implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DirectoryStream.Filter f48025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File[] f48026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f48027c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ m f48028d;

    l(m mVar, Path path, DirectoryStream.Filter filter) {
        this.f48028d = mVar;
        File[] fileArrListFiles = path.toFile().listFiles();
        this.f48026b = fileArrListFiles == null ? new File[0] : fileArrListFiles;
        this.f48025a = filter;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final o next() {
        o oVar;
        do {
            int i7 = this.f48027c;
            File[] fileArr = this.f48026b;
            if (i7 >= fileArr.length) {
                return null;
            }
            this.f48027c = i7 + 1;
            File file = fileArr[i7];
            m mVar = this.f48028d;
            oVar = new o(mVar.f48031d, file.getPath(), mVar.f48029b, mVar.f48030c);
            try {
            } catch (IOException e7) {
                throw new DirectoryIteratorException(e7);
            }
        } while (!this.f48025a.accept(oVar));
        return oVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (next() == null) {
            return false;
        }
        this.f48027c--;
        return true;
    }
}
