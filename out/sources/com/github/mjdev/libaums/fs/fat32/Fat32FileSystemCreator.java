package com.github.mjdev.libaums.fs.fat32;

import com.github.mjdev.libaums.driver.BlockDeviceDriver;
import com.github.mjdev.libaums.fs.FileSystem;
import com.github.mjdev.libaums.fs.FileSystemCreator;
import com.github.mjdev.libaums.partition.PartitionTableEntry;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/github/mjdev/libaums/fs/fat32/Fat32FileSystemCreator;", "Lcom/github/mjdev/libaums/fs/FileSystemCreator;", "()V", "read", "Lcom/github/mjdev/libaums/fs/FileSystem;", "entry", "Lcom/github/mjdev/libaums/partition/PartitionTableEntry;", "blockDevice", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class Fat32FileSystemCreator implements FileSystemCreator {
    @Override // com.github.mjdev.libaums.fs.FileSystemCreator
    @Nullable
    public FileSystem read(@NotNull PartitionTableEntry entry, @NotNull BlockDeviceDriver blockDevice) throws IOException {
        Intrinsics.k(entry, "entry");
        Intrinsics.k(blockDevice, "blockDevice");
        return Fat32FileSystem.INSTANCE.read(blockDevice);
    }
}
