package com.github.mjdev.libaums.partition;

import com.github.mjdev.libaums.driver.BlockDeviceDriver;
import com.github.mjdev.libaums.partition.fs.FileSystemPartitionTableCreator;
import com.github.mjdev.libaums.partition.mbr.MasterBootRecordCreator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\r\u000eB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/github/mjdev/libaums/partition/PartitionTableFactory;", "", "()V", "partitionTables", "Ljava/util/ArrayList;", "Lcom/github/mjdev/libaums/partition/PartitionTableFactory$PartitionTableCreator;", "createPartitionTable", "Lcom/github/mjdev/libaums/partition/PartitionTable;", "blockDevice", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "registerPartitionTable", "", "creator", "PartitionTableCreator", "UnsupportedPartitionTableException", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class PartitionTableFactory {
    public static final PartitionTableFactory INSTANCE;
    private static final ArrayList<PartitionTableCreator> partitionTables;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/github/mjdev/libaums/partition/PartitionTableFactory$PartitionTableCreator;", "", "read", "Lcom/github/mjdev/libaums/partition/PartitionTable;", "blockDevice", "Lcom/github/mjdev/libaums/driver/BlockDeviceDriver;", "libaums_release"}, k = 1, mv = {1, 1, 15})
    public interface PartitionTableCreator {
        @Nullable
        PartitionTable read(@NotNull BlockDeviceDriver blockDevice) throws IOException;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/github/mjdev/libaums/partition/PartitionTableFactory$UnsupportedPartitionTableException;", "Ljava/io/IOException;", "()V", "libaums_release"}, k = 1, mv = {1, 1, 15})
    public static final class UnsupportedPartitionTableException extends IOException {
    }

    static {
        PartitionTableFactory partitionTableFactory = new PartitionTableFactory();
        INSTANCE = partitionTableFactory;
        partitionTables = new ArrayList<>();
        partitionTableFactory.registerPartitionTable(new FileSystemPartitionTableCreator());
        partitionTableFactory.registerPartitionTable(new MasterBootRecordCreator());
    }

    private PartitionTableFactory() {
    }

    @NotNull
    public final PartitionTable createPartitionTable(@NotNull BlockDeviceDriver blockDevice) throws IOException {
        Intrinsics.k(blockDevice, "blockDevice");
        Iterator<PartitionTableCreator> it = partitionTables.iterator();
        while (it.hasNext()) {
            PartitionTable partitionTable = it.next().read(blockDevice);
            if (partitionTable != null) {
                return partitionTable;
            }
        }
        throw new UnsupportedPartitionTableException();
    }

    public final synchronized void registerPartitionTable(@NotNull PartitionTableCreator creator) {
        Intrinsics.k(creator, "creator");
        partitionTables.add(creator);
    }
}
