package com.github.mjdev.libaums.driver.scsi.commands;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB'\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000b\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/github/mjdev/libaums/driver/scsi/commands/CommandBlockWrapper;", "", "dCbwDataTransferLength", "", "direction", "Lcom/github/mjdev/libaums/driver/scsi/commands/CommandBlockWrapper$Direction;", "bCbwLun", "", "bCbwcbLength", "(ILcom/github/mjdev/libaums/driver/scsi/commands/CommandBlockWrapper$Direction;BB)V", "getBCbwcbLength", "()B", "bmCbwFlags", "getBmCbwFlags", "setBmCbwFlags", "(B)V", "getDCbwDataTransferLength", "()I", "setDCbwDataTransferLength", "(I)V", "dCbwTag", "getDCbwTag", "setDCbwTag", "getDirection", "()Lcom/github/mjdev/libaums/driver/scsi/commands/CommandBlockWrapper$Direction;", "serialize", "", "buffer", "Ljava/nio/ByteBuffer;", "Companion", "Direction", "libaums_release"}, k = 1, mv = {1, 1, 15})
public abstract class CommandBlockWrapper {
    private static final int D_CBW_SIGNATURE = 1128420181;
    private final byte bCbwLun;
    private final byte bCbwcbLength;
    private byte bmCbwFlags;
    private int dCbwDataTransferLength;
    private int dCbwTag;

    @NotNull
    private final Direction direction;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/github/mjdev/libaums/driver/scsi/commands/CommandBlockWrapper$Direction;", "", "(Ljava/lang/String;I)V", "IN", "OUT", "NONE", "libaums_release"}, k = 1, mv = {1, 1, 15})
    public enum Direction {
        IN,
        OUT,
        NONE
    }

    protected CommandBlockWrapper(int i7, @NotNull Direction direction, byte b7, byte b8) {
        Intrinsics.k(direction, "direction");
        this.dCbwDataTransferLength = i7;
        this.direction = direction;
        this.bCbwLun = b7;
        this.bCbwcbLength = b8;
        if (direction == Direction.IN) {
            this.bmCbwFlags = (byte) 128;
        }
    }

    public final byte getBCbwcbLength() {
        return this.bCbwcbLength;
    }

    public final byte getBmCbwFlags() {
        return this.bmCbwFlags;
    }

    public final int getDCbwDataTransferLength() {
        return this.dCbwDataTransferLength;
    }

    public final int getDCbwTag() {
        return this.dCbwTag;
    }

    @NotNull
    public final Direction getDirection() {
        return this.direction;
    }

    public void serialize(@NotNull ByteBuffer buffer) {
        Intrinsics.k(buffer, "buffer");
        buffer.order(ByteOrder.LITTLE_ENDIAN);
        buffer.putInt(D_CBW_SIGNATURE);
        buffer.putInt(this.dCbwTag);
        buffer.putInt(this.dCbwDataTransferLength);
        buffer.put(this.bmCbwFlags);
        buffer.put(this.bCbwLun);
        buffer.put(this.bCbwcbLength);
    }

    public final void setBmCbwFlags(byte b7) {
        this.bmCbwFlags = b7;
    }

    public final void setDCbwDataTransferLength(int i7) {
        this.dCbwDataTransferLength = i7;
    }

    public final void setDCbwTag(int i7) {
        this.dCbwTag = i7;
    }
}
