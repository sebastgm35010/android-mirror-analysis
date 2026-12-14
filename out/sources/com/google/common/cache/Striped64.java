package com.google.common.cache;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.annotations.GwtIncompatible;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import javax.annotation.CheckForNull;
import net.easyconn.carman.common.stats.EasyDriveProp;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
abstract class Striped64 extends Number {
    private static final Unsafe UNSAFE;
    private static final long baseOffset;
    private static final long busyOffset;
    volatile transient long base;
    volatile transient int busy;

    @CheckForNull
    volatile transient Cell[] cells;
    static final ThreadLocal<int[]> threadHashCode = new ThreadLocal<>();
    static final Random rng = new Random();
    static final int NCPU = Runtime.getRuntime().availableProcessors();

    static final class Cell {
        private static final Unsafe UNSAFE;
        private static final long valueOffset;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        volatile long f42876p0;

        /* JADX INFO: renamed from: p1, reason: collision with root package name */
        volatile long f42877p1;

        /* JADX INFO: renamed from: p2, reason: collision with root package name */
        volatile long f42878p2;

        /* JADX INFO: renamed from: p3, reason: collision with root package name */
        volatile long f42879p3;

        /* JADX INFO: renamed from: p4, reason: collision with root package name */
        volatile long f42880p4;

        /* JADX INFO: renamed from: p5, reason: collision with root package name */
        volatile long f42881p5;
        volatile long p6;

        /* JADX INFO: renamed from: q0, reason: collision with root package name */
        volatile long f42882q0;

        /* JADX INFO: renamed from: q1, reason: collision with root package name */
        volatile long f42883q1;

        /* JADX INFO: renamed from: q2, reason: collision with root package name */
        volatile long f42884q2;

        /* JADX INFO: renamed from: q3, reason: collision with root package name */
        volatile long f42885q3;

        /* JADX INFO: renamed from: q4, reason: collision with root package name */
        volatile long f42886q4;

        /* JADX INFO: renamed from: q5, reason: collision with root package name */
        volatile long f42887q5;
        volatile long q6;
        volatile long value;

        static {
            try {
                Unsafe unsafe = Striped64.getUnsafe();
                UNSAFE = unsafe;
                valueOffset = unsafe.objectFieldOffset(Cell.class.getDeclaredField(EasyDriveProp.VALUE));
            } catch (Exception e7) {
                throw new Error(e7);
            }
        }

        Cell(long j7) {
            this.value = j7;
        }

        final boolean cas(long j7, long j8) {
            return UNSAFE.compareAndSwapLong(this, valueOffset, j7, j8);
        }
    }

    static {
        try {
            Unsafe unsafe = getUnsafe();
            UNSAFE = unsafe;
            baseOffset = unsafe.objectFieldOffset(Striped64.class.getDeclaredField(TtmlNode.RUBY_BASE));
            busyOffset = unsafe.objectFieldOffset(Striped64.class.getDeclaredField("busy"));
        } catch (Exception e7) {
            throw new Error(e7);
        }
    }

    Striped64() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Unsafe getUnsafe() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e7) {
                throw new RuntimeException("Could not initialize intrinsics", e7.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.common.cache.Striped64.1
                @Override // java.security.PrivilegedExceptionAction
                public Unsafe run() throws Exception {
                    for (Field field : Unsafe.class.getDeclaredFields()) {
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        if (Unsafe.class.isInstance(obj)) {
                            return (Unsafe) Unsafe.class.cast(obj);
                        }
                    }
                    throw new NoSuchFieldError("the Unsafe");
                }
            });
        }
    }

    final boolean casBase(long j7, long j8) {
        return UNSAFE.compareAndSwapLong(this, baseOffset, j7, j8);
    }

    final boolean casBusy() {
        return UNSAFE.compareAndSwapInt(this, busyOffset, 0, 1);
    }

    abstract long fn(long j7, long j8);

    final void internalReset(long j7) {
        Cell[] cellArr = this.cells;
        this.base = j7;
        if (cellArr != null) {
            for (Cell cell : cellArr) {
                if (cell != null) {
                    cell.value = j7;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    final void retryUpdate(long j7, @CheckForNull int[] iArr, boolean z6) {
        int iNextInt;
        int[] iArr2;
        boolean z7;
        int length;
        boolean z8;
        int length2;
        if (iArr == null) {
            iArr2 = new int[1];
            threadHashCode.set(iArr2);
            iNextInt = rng.nextInt();
            if (iNextInt == 0) {
                iNextInt = 1;
            }
            iArr2[0] = iNextInt;
        } else {
            iNextInt = iArr[0];
            iArr2 = iArr;
        }
        boolean z9 = false;
        int i7 = iNextInt;
        boolean z10 = z6;
        while (true) {
            Cell[] cellArr = this.cells;
            if (cellArr != null && (length = cellArr.length) > 0) {
                Cell cell = cellArr[(length - 1) & i7];
                if (cell == null) {
                    if (this.busy == 0) {
                        Cell cell2 = new Cell(j7);
                        if (this.busy == 0 && casBusy()) {
                            try {
                                Cell[] cellArr2 = this.cells;
                                if (cellArr2 == null || (length2 = cellArr2.length) <= 0) {
                                    z8 = false;
                                } else {
                                    int i8 = (length2 - 1) & i7;
                                    if (cellArr2[i8] == null) {
                                        cellArr2[i8] = cell2;
                                        z8 = true;
                                    } else {
                                        z8 = false;
                                    }
                                }
                                this.busy = 0;
                                if (z8) {
                                    return;
                                }
                            } catch (Throwable th) {
                                this.busy = 0;
                                throw th;
                            }
                        }
                    }
                    z9 = false;
                    int i9 = i7 ^ (i7 << 13);
                    int i10 = i9 ^ (i9 >>> 17);
                    i7 = i10 ^ (i10 << 5);
                    iArr2[0] = i7;
                } else {
                    if (z10) {
                        long j8 = cell.value;
                        if (cell.cas(j8, fn(j8, j7))) {
                            return;
                        }
                        if (length >= NCPU || this.cells != cellArr) {
                            z9 = false;
                        } else if (!z9) {
                            z9 = true;
                        } else if (this.busy == 0 && casBusy()) {
                            try {
                                if (this.cells == cellArr) {
                                    Cell[] cellArr3 = new Cell[length << 1];
                                    for (int i11 = 0; i11 < length; i11++) {
                                        cellArr3[i11] = cellArr[i11];
                                    }
                                    this.cells = cellArr3;
                                }
                                this.busy = 0;
                                z9 = false;
                            } catch (Throwable th2) {
                                this.busy = 0;
                                throw th2;
                            }
                        }
                    } else {
                        z10 = true;
                    }
                    int i12 = i7 ^ (i7 << 13);
                    int i13 = i12 ^ (i12 >>> 17);
                    i7 = i13 ^ (i13 << 5);
                    iArr2[0] = i7;
                }
            } else if (this.busy == 0 && this.cells == cellArr && casBusy()) {
                try {
                    if (this.cells == cellArr) {
                        Cell[] cellArr4 = new Cell[2];
                        cellArr4[i7 & 1] = new Cell(j7);
                        this.cells = cellArr4;
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    this.busy = 0;
                    if (z7) {
                        return;
                    }
                } catch (Throwable th3) {
                    this.busy = 0;
                    throw th3;
                }
            } else {
                long j9 = this.base;
                if (casBase(j9, fn(j9, j7))) {
                    return;
                }
            }
        }
    }
}
