package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
abstract class UnknownFieldSchema<T, B> {
    UnknownFieldSchema() {
    }

    abstract void addFixed32(B b7, int i7, int i8);

    abstract void addFixed64(B b7, int i7, long j7);

    abstract void addGroup(B b7, int i7, T t6);

    abstract void addLengthDelimited(B b7, int i7, ByteString byteString);

    abstract void addVarint(B b7, int i7, long j7);

    abstract B getBuilderFromMessage(Object obj);

    abstract T getFromMessage(Object obj);

    abstract int getSerializedSize(T t6);

    abstract int getSerializedSizeAsMessageSet(T t6);

    abstract void makeImmutable(Object obj);

    abstract T merge(T t6, T t7);

    final void mergeFrom(B b7, Reader reader) throws IOException {
        while (reader.getFieldNumber() != Integer.MAX_VALUE && mergeOneFieldFrom(b7, reader)) {
        }
    }

    final boolean mergeOneFieldFrom(B b7, Reader reader) throws IOException {
        int tag = reader.getTag();
        int tagFieldNumber = WireFormat.getTagFieldNumber(tag);
        int tagWireType = WireFormat.getTagWireType(tag);
        if (tagWireType == 0) {
            addVarint(b7, tagFieldNumber, reader.readInt64());
            return true;
        }
        if (tagWireType == 1) {
            addFixed64(b7, tagFieldNumber, reader.readFixed64());
            return true;
        }
        if (tagWireType == 2) {
            addLengthDelimited(b7, tagFieldNumber, reader.readBytes());
            return true;
        }
        if (tagWireType != 3) {
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            addFixed32(b7, tagFieldNumber, reader.readFixed32());
            return true;
        }
        B bNewBuilder = newBuilder();
        int iMakeTag = WireFormat.makeTag(tagFieldNumber, 4);
        mergeFrom(bNewBuilder, reader);
        if (iMakeTag != reader.getTag()) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
        addGroup(b7, tagFieldNumber, toImmutable(bNewBuilder));
        return true;
    }

    abstract B newBuilder();

    abstract void setBuilderToMessage(Object obj, B b7);

    abstract void setToMessage(Object obj, T t6);

    abstract boolean shouldDiscardUnknownFields(Reader reader);

    abstract T toImmutable(B b7);

    abstract void writeAsMessageSetTo(T t6, Writer writer) throws IOException;

    abstract void writeTo(T t6, Writer writer) throws IOException;
}
