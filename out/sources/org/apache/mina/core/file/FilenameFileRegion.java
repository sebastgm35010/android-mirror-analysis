package org.apache.mina.core.file;

import java.io.File;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes8.dex */
public class FilenameFileRegion extends DefaultFileRegion {
    private final File file;

    public FilenameFileRegion(File file, FileChannel fileChannel) throws IOException {
        this(file, fileChannel, 0L, file.length());
    }

    @Override // org.apache.mina.core.file.DefaultFileRegion, org.apache.mina.core.file.FileRegion
    public String getFilename() {
        return this.file.getAbsolutePath();
    }

    public FilenameFileRegion(File file, FileChannel fileChannel, long j7, long j8) {
        super(fileChannel, j7, j8);
        if (file == null) {
            throw new IllegalArgumentException("file can not be null");
        }
        this.file = file;
    }
}
