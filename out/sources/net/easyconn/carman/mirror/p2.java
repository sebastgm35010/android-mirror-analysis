package net.easyconn.carman.mirror;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class p2 {
    public static /* synthetic */ BigDecimal a(BigDecimal bigDecimal) {
        return bigDecimal.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimal.stripTrailingZeros();
    }
}
