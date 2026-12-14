package com.github.mjdev.libaums.partition;

import android.util.Log;
import com.github.mjdev.libaums.driver.BlockDeviceDriver;
import com.github.mjdev.libaums.driver.ByteBlockDevice;
import com.github.mjdev.libaums.fs.FileSystem;
import com.github.mjdev.libaums.fs.FileSystemFactory;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/github/mjdev/libaums/partition/Partition;", "Lcom/github/mjdev/libaums/driver/ByteBlockDevice;", "blockDevice", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "entry", "Lcom/github/mjdev/libaums/partition/PartitionTableEntry;", "(Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;Lcom/github/mjdev/libaums/partition/PartitionTableEntry;)V", "<set-?>", "Lcom/github/mjdev/libaums/fs/FileSystem;", "fileSystem", "getFileSystem", "()Lcom/github/mjdev/libaums/fs/FileSystem;", "volumeLabel", "", "getVolumeLabel", "()Ljava/lang/String;", "Companion", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class Partition extends ByteBlockDevice {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG;

    @NotNull
    private FileSystem fileSystem;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/github/mjdev/libaums/partition/Partition$Companion;", "", "()V", "TAG", "", "createPartition", "Lcom/github/mjdev/libaums/partition/Partition;", "entry", "Lcom/github/mjdev/libaums/partition/PartitionTableEntry;", "blockDevice", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "libaums_release"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final Partition createPartition(@NotNull PartitionTableEntry entry, @NotNull BlockDeviceDriver blockDevice) throws IOException {
            Intrinsics.k(entry, "entry");
            Intrinsics.k(blockDevice, "blockDevice");
            try {
                Partition partition = new Partition(blockDevice, entry);
                partition.fileSystem = FileSystemFactory.INSTANCE.createFileSystem(entry, partition);
                return partition;
            } catch (FileSystemFactory.UnsupportedFileSystemException unused) {
                Log.w(Partition.TAG, "Unsupported fs on partition");
                return null;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        String simpleName = Partition.class.getSimpleName();
        Intrinsics.f(simpleName, "Partition::class.java.simpleName");
        TAG = simpleName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Partition(@NotNull BlockDeviceDriver blockDevice, @NotNull PartitionTableEntry entry) {
        super(blockDevice, entry.getLogicalBlockAddress());
        Intrinsics.k(blockDevice, "blockDevice");
        Intrinsics.k(entry, "entry");
    }

    public static final /* synthetic */ FileSystem access$getFileSystem$p(Partition partition) {
        FileSystem fileSystem = partition.fileSystem;
        if (fileSystem == null) {
            Intrinsics.B("fileSystem");
        }
        return fileSystem;
    }

    @NotNull
    public final FileSystem getFileSystem() {
        FileSystem fileSystem = this.fileSystem;
        if (fileSystem == null) {
            Intrinsics.B("fileSystem");
        }
        return fileSystem;
    }

    @NotNull
    public final String getVolumeLabel() {
        FileSystem fileSystem = this.fileSystem;
        if (fileSystem == null) {
            Intrinsics.B("fileSystem");
        }
        return fileSystem.getVolumeLabel();
    }
}
