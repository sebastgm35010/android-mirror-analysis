package com.github.mjdev.libaums.driver.file;

import com.github.mjdev.libaums.driver.BlockDeviceDriver;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B#\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007B#\b\u0017\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\nJ\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/github/mjdev/libaums/driver/file/FileBlockDeviceDriver;", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "file", "Ljava/io/File;", "byteOffset", "", "blockSize", "(Ljava/io/File;II)V", "url", "Ljava/net/URL;", "(Ljava/net/URL;II)V", "<set-?>", "getBlockSize", "()I", "blocks", "", "getBlocks", "()J", "Ljava/io/RandomAccessFile;", "init", "", "read", "deviceOffset", "buffer", "Ljava/nio/ByteBuffer;", "write", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class FileBlockDeviceDriver implements BlockDeviceDriver {
    private int blockSize;
    private int byteOffset;
    private RandomAccessFile file;

    @JvmOverloads
    public FileBlockDeviceDriver(@NotNull File file) throws FileNotFoundException {
        this(file, 0, 0, 6, (DefaultConstructorMarker) null);
    }

    @Override // com.github.mjdev.libaums.driver.BlockDeviceDriver
    public int getBlockSize() {
        return this.blockSize;
    }

    @Override // com.github.mjdev.libaums.driver.BlockDeviceDriver
    public long getBlocks() {
        return this.file.length() / ((long) getBlockSize());
    }

    @Override // com.github.mjdev.libaums.driver.BlockDeviceDriver
    public void init() throws IOException {
    }

    @Override // com.github.mjdev.libaums.driver.BlockDeviceDriver
    public void read(long deviceOffset, @NotNull ByteBuffer buffer) throws IOException {
        Intrinsics.k(buffer, "buffer");
        this.file.seek((deviceOffset * ((long) getBlockSize())) + ((long) this.byteOffset));
        int i7 = this.file.read(buffer.array(), buffer.position(), buffer.remaining());
        if (i7 == -1) {
            throw new IOException("EOF");
        }
        buffer.position(buffer.position() + i7);
    }

    @Override // com.github.mjdev.libaums.driver.BlockDeviceDriver
    public void write(long deviceOffset, @NotNull ByteBuffer buffer) throws IOException {
        Intrinsics.k(buffer, "buffer");
        this.file.seek((deviceOffset * ((long) getBlockSize())) + ((long) this.byteOffset));
        this.file.write(buffer.array(), buffer.position(), buffer.remaining());
        buffer.position(buffer.limit());
    }

    @JvmOverloads
    public FileBlockDeviceDriver(@NotNull File file, int i7) throws FileNotFoundException {
        this(file, i7, 0, 4, (DefaultConstructorMarker) null);
    }

    @JvmOverloads
    public FileBlockDeviceDriver(@NotNull URL url) throws IOException {
        this(url, 0, 0, 6, (DefaultConstructorMarker) null);
    }

    @JvmOverloads
    public FileBlockDeviceDriver(@NotNull URL url, int i7) throws IOException {
        this(url, i7, 0, 4, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ FileBlockDeviceDriver(File file, int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) throws FileNotFoundException {
        this(file, (i9 & 2) != 0 ? 0 : i7, (i9 & 4) != 0 ? 512 : i8);
    }

    @JvmOverloads
    public FileBlockDeviceDriver(@NotNull File file, int i7, int i8) throws FileNotFoundException {
        Intrinsics.k(file, "file");
        this.file = new RandomAccessFile(file, "rw");
        this.blockSize = i8;
        this.byteOffset = i7;
    }

    public /* synthetic */ FileBlockDeviceDriver(URL url, int i7, int i8, int i9, DefaultConstructorMarker defaultConstructorMarker) throws IOException {
        this(url, (i9 & 2) != 0 ? 0 : i7, (i9 & 4) != 0 ? 512 : i8);
    }

    @JvmOverloads
    public FileBlockDeviceDriver(@NotNull URL url, int i7, int i8) throws IOException {
        Intrinsics.k(url, "url");
        this.byteOffset = i7;
        ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(url.openStream());
        File fileCreateTempFile = File.createTempFile("libaums_file_blockdevice", ".bin");
        fileCreateTempFile.deleteOnExit();
        new FileOutputStream(fileCreateTempFile).getChannel().transferFrom(readableByteChannelNewChannel, 0L, Long.MAX_VALUE);
        this.file = new RandomAccessFile(fileCreateTempFile, "rw");
        this.blockSize = i8;
    }
}
