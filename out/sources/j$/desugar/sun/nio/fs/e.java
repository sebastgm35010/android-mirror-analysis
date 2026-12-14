package j$.desugar.sun.nio.fs;

import j$.nio.file.H;
import j$.nio.file.Path;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class e extends FileChannel implements SeekableByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final FileChannel f48014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f48015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f48016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Path f48017d;

    private e(FileChannel fileChannel, boolean z6, boolean z7, Path path) {
        this.f48014a = fileChannel;
        this.f48015b = z6;
        this.f48016c = z7;
        this.f48017d = z6 ? path : null;
    }

    public static FileChannel a(FileChannel fileChannel, Set set, Path path) {
        if (fileChannel instanceof e) {
            fileChannel = ((e) fileChannel).f48014a;
        }
        return new e(fileChannel, set.contains(H.DELETE_ON_CLOSE), set.contains(H.APPEND), path);
    }

    @Override // java.nio.channels.FileChannel
    public final void force(boolean z6) throws IOException {
        this.f48014a.force(z6);
    }

    @Override // java.nio.channels.spi.AbstractInterruptibleChannel
    public final void implCloseChannel() throws IOException {
        this.f48014a.close();
        if (this.f48015b) {
            this.f48017d.toFile().delete();
        }
    }

    @Override // java.nio.channels.FileChannel
    public final FileLock lock(long j7, long j8, boolean z6) throws IOException {
        FileLock fileLockLock = this.f48014a.lock(j7, j8, z6);
        if (fileLockLock == null) {
            return null;
        }
        return new f(fileLockLock, this);
    }

    @Override // java.nio.channels.FileChannel
    public final MappedByteBuffer map(FileChannel.MapMode mapMode, long j7, long j8) {
        return this.f48014a.map(mapMode, j7, j8);
    }

    @Override // java.nio.channels.FileChannel, java.nio.channels.SeekableByteChannel
    public final long position() {
        return this.f48014a.position();
    }

    @Override // java.nio.channels.FileChannel, java.nio.channels.SeekableByteChannel
    public final FileChannel position(long j7) throws IOException {
        FileChannel fileChannelPosition = this.f48014a.position(j7);
        return fileChannelPosition instanceof e ? fileChannelPosition : new e(fileChannelPosition, false, false, null);
    }

    @Override // java.nio.channels.FileChannel, java.nio.channels.SeekableByteChannel, java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        return this.f48014a.read(byteBuffer);
    }

    @Override // java.nio.channels.FileChannel
    public final int read(ByteBuffer byteBuffer, long j7) {
        return this.f48014a.read(byteBuffer, j7);
    }

    @Override // java.nio.channels.FileChannel, java.nio.channels.ScatteringByteChannel
    public final long read(ByteBuffer[] byteBufferArr, int i7, int i8) {
        return this.f48014a.read(byteBufferArr, i7, i8);
    }

    @Override // java.nio.channels.FileChannel, java.nio.channels.SeekableByteChannel
    public final long size() {
        return this.f48014a.size();
    }

    @Override // java.nio.channels.FileChannel
    public final long transferFrom(ReadableByteChannel readableByteChannel, long j7, long j8) {
        return this.f48014a.transferFrom(readableByteChannel, j7, j8);
    }

    @Override // java.nio.channels.FileChannel
    public final long transferTo(long j7, long j8, WritableByteChannel writableByteChannel) {
        return this.f48014a.transferTo(j7, j8, writableByteChannel);
    }

    @Override // java.nio.channels.FileChannel, java.nio.channels.SeekableByteChannel
    public final FileChannel truncate(long j7) throws IOException {
        FileChannel fileChannelTruncate = this.f48014a.truncate(j7);
        return fileChannelTruncate instanceof e ? fileChannelTruncate : new e(fileChannelTruncate, false, false, null);
    }

    @Override // java.nio.channels.FileChannel
    public final FileLock tryLock(long j7, long j8, boolean z6) throws IOException {
        FileLock fileLockTryLock = this.f48014a.tryLock(j7, j8, z6);
        if (fileLockTryLock == null) {
            return null;
        }
        return new f(fileLockTryLock, this);
    }

    @Override // java.nio.channels.FileChannel, java.nio.channels.SeekableByteChannel, java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        boolean z6 = this.f48016c;
        FileChannel fileChannel = this.f48014a;
        return z6 ? fileChannel.write(byteBuffer, fileChannel.size()) : fileChannel.write(byteBuffer);
    }

    @Override // java.nio.channels.FileChannel
    public final int write(ByteBuffer byteBuffer, long j7) {
        return this.f48014a.write(byteBuffer, j7);
    }

    @Override // java.nio.channels.FileChannel, java.nio.channels.GatheringByteChannel
    public final long write(ByteBuffer[] byteBufferArr, int i7, int i8) {
        return this.f48014a.write(byteBufferArr, i7, i8);
    }
}
