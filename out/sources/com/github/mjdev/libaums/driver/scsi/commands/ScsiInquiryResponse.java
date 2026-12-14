package com.github.mjdev.libaums.driver.scsi.commands;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR$\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u0012R$\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/github/mjdev/libaums/driver/scsi/commands/ScsiInquiryResponse;", "", "()V", "<set-?>", "", "isRemovableMedia", "()Z", "setRemovableMedia$libaums_release", "(Z)V", "", "peripheralDeviceType", "getPeripheralDeviceType", "()B", "peripheralQualifier", "getPeripheralQualifier", "responseDataFormat", "getResponseDataFormat", "setResponseDataFormat$libaums_release", "(B)V", "spcVersion", "getSpcVersion", "setSpcVersion$libaums_release", "toString", "", "Companion", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class ScsiInquiryResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: isRemovableMedia, reason: from kotlin metadata and from toString */
    private boolean removableMedia;
    private byte peripheralDeviceType;
    private byte peripheralQualifier;
    private byte responseDataFormat;
    private byte spcVersion;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/github/mjdev/libaums/driver/scsi/commands/ScsiInquiryResponse$Companion;", "", "()V", "read", "Lcom/github/mjdev/libaums/driver/scsi/commands/ScsiInquiryResponse;", "buffer", "Ljava/nio/ByteBuffer;", "libaums_release"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final ScsiInquiryResponse read(@NotNull ByteBuffer buffer) {
            Intrinsics.k(buffer, "buffer");
            buffer.order(ByteOrder.LITTLE_ENDIAN);
            byte b7 = buffer.get();
            ScsiInquiryResponse scsiInquiryResponse = new ScsiInquiryResponse(null);
            scsiInquiryResponse.peripheralQualifier = (byte) (((byte) 224) & b7);
            scsiInquiryResponse.peripheralDeviceType = (byte) (b7 & ((byte) 31));
            scsiInquiryResponse.setRemovableMedia$libaums_release(buffer.get() == 128);
            scsiInquiryResponse.setSpcVersion$libaums_release(buffer.get());
            scsiInquiryResponse.setResponseDataFormat$libaums_release((byte) (buffer.get() & ((byte) 7)));
            return scsiInquiryResponse;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private ScsiInquiryResponse() {
    }

    public final byte getPeripheralDeviceType() {
        return this.peripheralDeviceType;
    }

    public final byte getPeripheralQualifier() {
        return this.peripheralQualifier;
    }

    public final byte getResponseDataFormat() {
        return this.responseDataFormat;
    }

    public final byte getSpcVersion() {
        return this.spcVersion;
    }

    /* JADX INFO: renamed from: isRemovableMedia, reason: from getter */
    public final boolean getRemovableMedia() {
        return this.removableMedia;
    }

    public final void setRemovableMedia$libaums_release(boolean z6) {
        this.removableMedia = z6;
    }

    public final void setResponseDataFormat$libaums_release(byte b7) {
        this.responseDataFormat = b7;
    }

    public final void setSpcVersion$libaums_release(byte b7) {
        this.spcVersion = b7;
    }

    @NotNull
    public String toString() {
        return "ScsiInquiryResponse [peripheralQualifier=" + ((int) this.peripheralQualifier) + ", peripheralDeviceType=" + ((int) this.peripheralDeviceType) + ", removableMedia=" + this.removableMedia + ", spcVersion=" + ((int) this.spcVersion) + ", responseDataFormat=" + ((int) this.responseDataFormat) + "]";
    }

    public /* synthetic */ ScsiInquiryResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
