package org.apache.mina.filter.codec.demux;

/* JADX INFO: loaded from: classes8.dex */
public class MessageDecoderResult {
    private final String name;
    public static final MessageDecoderResult OK = new MessageDecoderResult("OK");
    public static final MessageDecoderResult NEED_DATA = new MessageDecoderResult("NEED_DATA");
    public static final MessageDecoderResult NOT_OK = new MessageDecoderResult("NOT_OK");

    private MessageDecoderResult(String str) {
        this.name = str;
    }

    public String toString() {
        return this.name;
    }
}
