package com.github.mjdev.libaums.driver.scsi;

import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/github/mjdev/libaums/driver/scsi/UnitNotReady;", "Ljava/io/IOException;", "()V", "libaums_release"}, k = 1, mv = {1, 1, 15})
public final class UnitNotReady extends IOException {
    public UnitNotReady() {
        super("Device is not ready (Unsuccessful ScsiTestUnitReady Csw status)");
    }
}
