package com.github.mjdev.libaums.fs.fat32;

import com.github.mjdev.libaums.driver.BlockDeviceDriver;
import com.github.mjdev.libaums.fs.AbstractUsbFile;
import com.github.mjdev.libaums.fs.UsbFile;
import com.mapbox.navigation.ui.maps.route.RouteLayerConstants;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\b\u0010%\u001a\u00020&H\u0016J\u0010\u0010'\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\u0010\u0010)\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010*\u001a\u00020\u0014H\u0016J\b\u0010+\u001a\u00020&H\u0016J\b\u0010,\u001a\u00020&H\u0016J\b\u0010-\u001a\u00020&H\u0002J\b\u0010.\u001a\u00020\u0014H\u0016J\b\u0010/\u001a\u00020\u0014H\u0016J\u0013\u00100\u001a\b\u0012\u0004\u0012\u00020\u001b01H\u0016¢\u0006\u0002\u00102J\u0013\u00103\u001a\b\u0012\u0004\u0012\u00020(01H\u0016¢\u0006\u0002\u00104J\u0010\u00105\u001a\u00020&2\u0006\u00106\u001a\u00020(H\u0016J\u0018\u00107\u001a\u00020&2\u0006\u00108\u001a\u00020\u00142\u0006\u00106\u001a\u000209H\u0016J\u0018\u0010:\u001a\u00020&2\u0006\u00108\u001a\u00020\u00142\u0006\u0010;\u001a\u000209H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0011R$\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00148V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006<"}, d2 = {"Lcom/github/mjdev/libaums/fs/fat32/FatFile;", "Lcom/github/mjdev/libaums/fs/AbstractUsbFile;", "blockDevice", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "fat", "Lcom/github/mjdev/libaums/fs/fat32/FAT;", "bootSector", "Lcom/github/mjdev/libaums/fs/fat32/Fat32BootSector;", "entry", "Lcom/github/mjdev/libaums/fs/fat32/FatLfnDirectoryEntry;", "parent", "Lcom/github/mjdev/libaums/fs/fat32/FatDirectory;", "(Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;Lcom/github/mjdev/libaums/fs/fat32/FAT;Lcom/github/mjdev/libaums/fs/fat32/Fat32BootSector;Lcom/github/mjdev/libaums/fs/fat32/FatLfnDirectoryEntry;Lcom/github/mjdev/libaums/fs/fat32/FatDirectory;)V", "chain", "Lcom/github/mjdev/libaums/fs/fat32/ClusterChain;", "isDirectory", "", "()Z", "isRoot", "newLength", "", "length", "getLength", "()J", "setLength", "(J)V", "newName", "", "name", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "getParent", "()Lcom/github/mjdev/libaums/fs/fat32/FatDirectory;", "setParent", "(Lcom/github/mjdev/libaums/fs/fat32/FatDirectory;)V", "close", "", "createDirectory", "Lcom/github/mjdev/libaums/fs/UsbFile;", "createFile", "createdAt", "delete", "flush", "initChain", "lastAccessed", "lastModified", "list", "", "()[Ljava/lang/String;", "listFiles", "()[Lcom/github/mjdev/libaums/fs/UsbFile;", "moveTo", RouteLayerConstants.WAYPOINT_DESTINATION_VALUE, "read", "offset", "Ljava/nio/ByteBuffer;", "write", "source", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class FatFile extends AbstractUsbFile {
    private final BlockDeviceDriver blockDevice;
    private final Fat32BootSector bootSector;
    private ClusterChain chain;
    private final FatLfnDirectoryEntry entry;
    private final FAT fat;

    @Nullable
    private FatDirectory parent;

    /* JADX INFO: renamed from: com.github.mjdev.libaums.fs.fat32.FatFile$initChain$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    final /* synthetic */ class AnonymousClass1 extends MutablePropertyReference0 {
        AnonymousClass1(FatFile fatFile) {
            super(fatFile);
        }

        @Override // kotlin.reflect.KProperty0
        @Nullable
        public Object get() {
            return FatFile.access$getChain$p((FatFile) this.receiver);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public String getName() {
            return "chain";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public KDeclarationContainer getOwner() {
            return Reflection.b(FatFile.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public String getSignature() {
            return "getChain()Lcom/github/mjdev/libaums/fs/fat32/ClusterChain;";
        }

        public void set(@Nullable Object obj) {
            ((FatFile) this.receiver).chain = (ClusterChain) obj;
        }
    }

    public FatFile(@NotNull BlockDeviceDriver blockDevice, @NotNull FAT fat, @NotNull Fat32BootSector bootSector, @NotNull FatLfnDirectoryEntry entry, @Nullable FatDirectory fatDirectory) {
        Intrinsics.k(blockDevice, "blockDevice");
        Intrinsics.k(fat, "fat");
        Intrinsics.k(bootSector, "bootSector");
        Intrinsics.k(entry, "entry");
        this.blockDevice = blockDevice;
        this.fat = fat;
        this.bootSector = bootSector;
        this.entry = entry;
        this.parent = fatDirectory;
    }

    public static final /* synthetic */ ClusterChain access$getChain$p(FatFile fatFile) {
        ClusterChain clusterChain = fatFile.chain;
        if (clusterChain == null) {
            Intrinsics.B("chain");
        }
        return clusterChain;
    }

    private final void initChain() throws IOException {
        if (this.chain == null) {
            this.chain = new ClusterChain(this.entry.getStartCluster(), this.blockDevice, this.fat, this.bootSector);
        }
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flush();
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    @NotNull
    public UsbFile createDirectory(@NotNull String name) throws IOException {
        Intrinsics.k(name, "name");
        throw new UnsupportedOperationException("This is a file!");
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    @NotNull
    public UsbFile createFile(@NotNull String name) throws IOException {
        Intrinsics.k(name, "name");
        throw new UnsupportedOperationException("This is a file!");
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public long createdAt() {
        return this.entry.getActualEntry().getCreatedDateTime();
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public void delete() throws IOException {
        initChain();
        FatDirectory parent = getParent();
        if (parent == null) {
            Intrinsics.v();
        }
        parent.removeEntry$libaums_release(this.entry);
        FatDirectory parent2 = getParent();
        if (parent2 == null) {
            Intrinsics.v();
        }
        parent2.write$libaums_release();
        ClusterChain clusterChain = this.chain;
        if (clusterChain == null) {
            Intrinsics.B("chain");
        }
        clusterChain.setLength$libaums_release(0L);
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public void flush() throws IOException {
        FatDirectory parent = getParent();
        if (parent == null) {
            Intrinsics.v();
        }
        parent.write$libaums_release();
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public long getLength() {
        return this.entry.getFileSize();
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    @NotNull
    public String getName() {
        return this.entry.getName$libaums_release();
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public boolean isDirectory() {
        return false;
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public boolean isRoot() {
        return false;
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public long lastAccessed() {
        return this.entry.getActualEntry().getLastAccessedDateTime();
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public long lastModified() {
        return this.entry.getActualEntry().getLastModifiedDateTime();
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    @NotNull
    public String[] list() {
        throw new UnsupportedOperationException("This is a file!");
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    @NotNull
    public UsbFile[] listFiles() throws IOException {
        throw new UnsupportedOperationException("This is a file!");
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public void moveTo(@NotNull UsbFile destination) throws IOException {
        Intrinsics.k(destination, "destination");
        FatDirectory parent = getParent();
        if (parent == null) {
            Intrinsics.v();
        }
        parent.move$libaums_release(this.entry, destination);
        setParent((FatDirectory) destination);
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public void read(long offset, @NotNull ByteBuffer destination) throws IOException {
        Intrinsics.k(destination, "destination");
        initChain();
        this.entry.setLastAccessedTimeToNow();
        ClusterChain clusterChain = this.chain;
        if (clusterChain == null) {
            Intrinsics.B("chain");
        }
        clusterChain.read$libaums_release(offset, destination);
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public void setLength(long j7) throws IOException {
        initChain();
        ClusterChain clusterChain = this.chain;
        if (clusterChain == null) {
            Intrinsics.B("chain");
        }
        clusterChain.setLength$libaums_release(j7);
        this.entry.setFileSize(j7);
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public void setName(@NotNull String newName) throws IOException {
        Intrinsics.k(newName, "newName");
        FatDirectory parent = getParent();
        if (parent == null) {
            Intrinsics.v();
        }
        parent.renameEntry$libaums_release(this.entry, newName);
    }

    public void setParent(@Nullable FatDirectory fatDirectory) {
        this.parent = fatDirectory;
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    public void write(long offset, @NotNull ByteBuffer source) throws IOException {
        Intrinsics.k(source, "source");
        initChain();
        long jRemaining = ((long) source.remaining()) + offset;
        if (jRemaining > getLength()) {
            setLength(jRemaining);
        }
        this.entry.setLastModifiedTimeToNow();
        ClusterChain clusterChain = this.chain;
        if (clusterChain == null) {
            Intrinsics.B("chain");
        }
        clusterChain.write$libaums_release(offset, source);
    }

    @Override // com.github.mjdev.libaums.fs.UsbFile
    @Nullable
    public FatDirectory getParent() {
        return this.parent;
    }
}
