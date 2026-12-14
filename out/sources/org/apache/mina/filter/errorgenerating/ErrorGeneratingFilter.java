package org.apache.mina.filter.errorgenerating;

import i6.a;
import i6.b;
import java.util.Random;
import net.easyconn.carman.utils.FileUtils;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.core.filterchain.IoFilter;
import org.apache.mina.core.filterchain.IoFilterAdapter;
import org.apache.mina.core.session.IoSession;
import org.apache.mina.core.write.DefaultWriteRequest;
import org.apache.mina.core.write.WriteRequest;

/* JADX INFO: loaded from: classes8.dex */
public class ErrorGeneratingFilter extends IoFilterAdapter {
    private int removeByteProbability = 0;
    private int insertByteProbability = 0;
    private int changeByteProbability = 0;
    private int removePduProbability = 0;
    private int duplicatePduProbability = 0;
    private int resendPduLasterProbability = 0;
    private int maxInsertByte = 10;
    private boolean manipulateWrites = false;
    private boolean manipulateReads = false;
    private Random rng = new Random();
    private final a logger = b.i(ErrorGeneratingFilter.class);

    private IoBuffer insertBytesToNewIoBuffer(IoSession ioSession, IoBuffer ioBuffer) {
        if (this.insertByteProbability <= this.rng.nextInt(1000)) {
            return null;
        }
        this.logger.n(ioBuffer.getHexDump());
        int iNextInt = this.rng.nextInt(ioBuffer.remaining()) - 1;
        int iNextInt2 = this.rng.nextInt(this.maxInsertByte - 1) + 1;
        IoBuffer ioBufferAllocate = IoBuffer.allocate(ioBuffer.remaining() + iNextInt2);
        for (int i7 = 0; i7 < iNextInt; i7++) {
            ioBufferAllocate.put(ioBuffer.get());
        }
        for (int i8 = 0; i8 < iNextInt2; i8++) {
            ioBufferAllocate.put((byte) this.rng.nextInt(256));
        }
        while (ioBuffer.remaining() > 0) {
            ioBufferAllocate.put(ioBuffer.get());
        }
        ioBufferAllocate.flip();
        this.logger.n("Inserted " + iNextInt2 + " bytes.");
        this.logger.n(ioBufferAllocate.getHexDump());
        return ioBufferAllocate;
    }

    private void manipulateIoBuffer(IoSession ioSession, IoBuffer ioBuffer) {
        if (ioBuffer.remaining() > 0 && this.removeByteProbability > this.rng.nextInt(1000)) {
            this.logger.n(ioBuffer.getHexDump());
            int iNextInt = this.rng.nextInt(ioBuffer.remaining());
            int iNextInt2 = this.rng.nextInt(ioBuffer.remaining() - iNextInt) + 1;
            if (iNextInt2 == ioBuffer.remaining()) {
                iNextInt2 = ioBuffer.remaining() - 1;
            }
            IoBuffer ioBufferAllocate = IoBuffer.allocate(ioBuffer.remaining() - iNextInt2);
            for (int i7 = 0; i7 < iNextInt; i7++) {
                ioBufferAllocate.put(ioBuffer.get());
            }
            ioBuffer.skip(iNextInt2);
            while (ioBufferAllocate.remaining() > 0) {
                ioBufferAllocate.put(ioBuffer.get());
            }
            ioBufferAllocate.flip();
            ioBuffer.rewind();
            ioBuffer.put(ioBufferAllocate);
            ioBuffer.flip();
            this.logger.n("Removed " + iNextInt2 + " bytes at position " + iNextInt + FileUtils.FILE_EXTENSION_SEPARATOR);
            this.logger.n(ioBuffer.getHexDump());
        }
        if (ioBuffer.remaining() <= 0 || this.changeByteProbability <= this.rng.nextInt(1000)) {
            return;
        }
        this.logger.n(ioBuffer.getHexDump());
        int iNextInt3 = this.rng.nextInt(ioBuffer.remaining() - 1) + 1;
        byte[] bArr = new byte[iNextInt3];
        this.rng.nextBytes(bArr);
        for (int i8 = 0; i8 < iNextInt3; i8++) {
            ioBuffer.put(this.rng.nextInt(ioBuffer.remaining()), bArr[i8]);
        }
        this.logger.n("Modified " + iNextInt3 + " bytes.");
        this.logger.n(ioBuffer.getHexDump());
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void filterWrite(IoFilter.NextFilter nextFilter, IoSession ioSession, WriteRequest writeRequest) throws Exception {
        if (this.manipulateWrites) {
            if (writeRequest.getMessage() instanceof IoBuffer) {
                manipulateIoBuffer(ioSession, (IoBuffer) writeRequest.getMessage());
                IoBuffer ioBufferInsertBytesToNewIoBuffer = insertBytesToNewIoBuffer(ioSession, (IoBuffer) writeRequest.getMessage());
                if (ioBufferInsertBytesToNewIoBuffer != null) {
                    writeRequest = new DefaultWriteRequest(ioBufferInsertBytesToNewIoBuffer, writeRequest.getFuture(), writeRequest.getDestination());
                }
            } else {
                if (this.duplicatePduProbability > this.rng.nextInt()) {
                    nextFilter.filterWrite(ioSession, writeRequest);
                }
                this.rng.nextInt();
                if (this.removePduProbability > this.rng.nextInt()) {
                    return;
                }
            }
        }
        nextFilter.filterWrite(ioSession, writeRequest);
    }

    public int getChangeByteProbability() {
        return this.changeByteProbability;
    }

    public int getDuplicatePduProbability() {
        return this.duplicatePduProbability;
    }

    public int getInsertByteProbability() {
        return this.insertByteProbability;
    }

    public int getMaxInsertByte() {
        return this.maxInsertByte;
    }

    public int getRemoveByteProbability() {
        return this.removeByteProbability;
    }

    public int getRemovePduProbability() {
        return this.removePduProbability;
    }

    public int getResendPduLasterProbability() {
        return this.resendPduLasterProbability;
    }

    public boolean isManipulateReads() {
        return this.manipulateReads;
    }

    public boolean isManipulateWrites() {
        return this.manipulateWrites;
    }

    @Override // org.apache.mina.core.filterchain.IoFilterAdapter, org.apache.mina.core.filterchain.IoFilter
    public void messageReceived(IoFilter.NextFilter nextFilter, IoSession ioSession, Object obj) throws Exception {
        if (this.manipulateReads && (obj instanceof IoBuffer)) {
            IoBuffer ioBuffer = (IoBuffer) obj;
            manipulateIoBuffer(ioSession, ioBuffer);
            IoBuffer ioBufferInsertBytesToNewIoBuffer = insertBytesToNewIoBuffer(ioSession, ioBuffer);
            if (ioBufferInsertBytesToNewIoBuffer != null) {
                obj = ioBufferInsertBytesToNewIoBuffer;
            }
        }
        nextFilter.messageReceived(ioSession, obj);
    }

    public void setChangeByteProbability(int i7) {
        this.changeByteProbability = i7;
    }

    public void setDuplicatePduProbability(int i7) {
        this.duplicatePduProbability = i7;
    }

    public void setInsertByteProbability(int i7) {
        this.insertByteProbability = i7;
    }

    public void setManipulateReads(boolean z6) {
        this.manipulateReads = z6;
    }

    public void setManipulateWrites(boolean z6) {
        this.manipulateWrites = z6;
    }

    public void setMaxInsertByte(int i7) {
        this.maxInsertByte = i7;
    }

    public void setRemoveByteProbability(int i7) {
        this.removeByteProbability = i7;
    }

    public void setRemovePduProbability(int i7) {
        this.removePduProbability = i7;
    }

    public void setResendPduLasterProbability(int i7) {
        this.resendPduLasterProbability = i7;
    }
}
