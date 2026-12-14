package com.github.mjdev.libaums.driver.scsi.commands;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/github/mjdev/libaums/driver/scsi/commands/ScsiRequestSense;", "Lcom/github/mjdev/libaums/driver/scsi/commands/CommandBlockWrapper;", "allocationLength", "", "lun", "(BB)V", "serialize", "", "buffer", "Ljava/nio/ByteBuffer;", "Companion", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class ScsiRequestSense extends CommandBlockWrapper {
    private static final byte LENGTH = 6;
    private static final byte OPCODE = 3;
    private final byte allocationLength;

    public ScsiRequestSense(byte b7, byte b8) {
        super(0, CommandBlockWrapper.Direction.NONE, b8, (byte) 6);
        this.allocationLength = b7;
    }

    @Override // com.github.mjdev.libaums.driver.scsi.commands.CommandBlockWrapper
    public void serialize(@NotNull ByteBuffer buffer) {
        Intrinsics.k(buffer, "buffer");
        super.serialize(buffer);
        buffer.put((byte) 3);
        byte b7 = (byte) 0;
        buffer.put(b7);
        buffer.put(b7);
        buffer.put(b7);
        buffer.put(this.allocationLength);
    }
}
