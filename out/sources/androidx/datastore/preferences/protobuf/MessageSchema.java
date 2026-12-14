package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class MessageSchema<T> implements Schema<T> {
    private static final int ENFORCE_UTF8_MASK = 536870912;
    private static final int FIELD_TYPE_MASK = 267386880;
    private static final int INTS_PER_FIELD = 3;
    private static final int OFFSET_BITS = 20;
    private static final int OFFSET_MASK = 1048575;
    static final int ONEOF_TYPE_OFFSET = 51;
    private static final int REQUIRED_MASK = 268435456;
    private final int[] buffer;
    private final int checkInitializedCount;
    private final MessageLite defaultInstance;
    private final ExtensionSchema<?> extensionSchema;
    private final boolean hasExtensions;
    private final int[] intArray;
    private final ListFieldSchema listFieldSchema;
    private final boolean lite;
    private final MapFieldSchema mapFieldSchema;
    private final int maxFieldNumber;
    private final int minFieldNumber;
    private final NewInstanceSchema newInstanceSchema;
    private final Object[] objects;
    private final boolean proto3;
    private final int repeatedFieldOffsetStart;
    private final UnknownFieldSchema<?, ?> unknownFieldSchema;
    private final boolean useCachedSizeField;
    private static final int[] EMPTY_INT_ARRAY = new int[0];
    private static final Unsafe UNSAFE = UnsafeUtil.getUnsafe();

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.MessageSchema$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$WireFormat$FieldType;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            $SwitchMap$com$google$protobuf$WireFormat$FieldType = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED32.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SFIXED64.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.ENUM.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.INT64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.UINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.MESSAGE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT32.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.SINT64.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$google$protobuf$WireFormat$FieldType[WireFormat.FieldType.STRING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private MessageSchema(int[] iArr, Object[] objArr, int i7, int i8, MessageLite messageLite, boolean z6, boolean z7, int[] iArr2, int i9, int i10, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        this.buffer = iArr;
        this.objects = objArr;
        this.minFieldNumber = i7;
        this.maxFieldNumber = i8;
        this.lite = messageLite instanceof GeneratedMessageLite;
        this.proto3 = z6;
        this.hasExtensions = extensionSchema != null && extensionSchema.hasExtensions(messageLite);
        this.useCachedSizeField = z7;
        this.intArray = iArr2;
        this.checkInitializedCount = i9;
        this.repeatedFieldOffsetStart = i10;
        this.newInstanceSchema = newInstanceSchema;
        this.listFieldSchema = listFieldSchema;
        this.unknownFieldSchema = unknownFieldSchema;
        this.extensionSchema = extensionSchema;
        this.defaultInstance = messageLite;
        this.mapFieldSchema = mapFieldSchema;
    }

    private boolean arePresentForEquals(T t6, T t7, int i7) {
        return isFieldPresent(t6, i7) == isFieldPresent(t7, i7);
    }

    private static <T> boolean booleanAt(T t6, long j7) {
        return UnsafeUtil.getBoolean(t6, j7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <K, V> int decodeMapEntry(byte[] bArr, int i7, int i8, MapEntryLite.Metadata<K, V> metadata, Map<K, V> map, ArrayDecoders.Registers registers) throws IOException {
        int iDecodeVarint32;
        int iDecodeVarint33 = ArrayDecoders.decodeVarint32(bArr, i7, registers);
        int i9 = registers.int1;
        if (i9 < 0 || i9 > i8 - iDecodeVarint33) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i10 = iDecodeVarint33 + i9;
        Object obj = metadata.defaultKey;
        Object obj2 = metadata.defaultValue;
        while (iDecodeVarint33 < i10) {
            int i11 = iDecodeVarint33 + 1;
            int i12 = bArr[iDecodeVarint33];
            if (i12 < 0) {
                iDecodeVarint32 = ArrayDecoders.decodeVarint32(i12, bArr, i11, registers);
                i12 = registers.int1;
            } else {
                iDecodeVarint32 = i11;
            }
            int i13 = i12 >>> 3;
            int i14 = i12 & 7;
            if (i13 != 1) {
                if (i13 == 2 && i14 == metadata.valueType.getWireType()) {
                    iDecodeVarint33 = decodeMapEntryValue(bArr, iDecodeVarint32, i8, metadata.valueType, metadata.defaultValue.getClass(), registers);
                    obj2 = registers.object1;
                } else {
                    iDecodeVarint33 = ArrayDecoders.skipField(i12, bArr, iDecodeVarint32, i8, registers);
                }
            } else if (i14 == metadata.keyType.getWireType()) {
                iDecodeVarint33 = decodeMapEntryValue(bArr, iDecodeVarint32, i8, metadata.keyType, null, registers);
                obj = registers.object1;
            } else {
                iDecodeVarint33 = ArrayDecoders.skipField(i12, bArr, iDecodeVarint32, i8, registers);
            }
        }
        if (iDecodeVarint33 != i10) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        map.put(obj, obj2);
        return i10;
    }

    private int decodeMapEntryValue(byte[] bArr, int i7, int i8, WireFormat.FieldType fieldType, Class<?> cls, ArrayDecoders.Registers registers) throws IOException {
        switch (AnonymousClass1.$SwitchMap$com$google$protobuf$WireFormat$FieldType[fieldType.ordinal()]) {
            case 1:
                int iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i7, registers);
                registers.object1 = Boolean.valueOf(registers.long1 != 0);
                return iDecodeVarint64;
            case 2:
                return ArrayDecoders.decodeBytes(bArr, i7, registers);
            case 3:
                registers.object1 = Double.valueOf(ArrayDecoders.decodeDouble(bArr, i7));
                return i7 + 8;
            case 4:
            case 5:
                registers.object1 = Integer.valueOf(ArrayDecoders.decodeFixed32(bArr, i7));
                return i7 + 4;
            case 6:
            case 7:
                registers.object1 = Long.valueOf(ArrayDecoders.decodeFixed64(bArr, i7));
                return i7 + 8;
            case 8:
                registers.object1 = Float.valueOf(ArrayDecoders.decodeFloat(bArr, i7));
                return i7 + 4;
            case 9:
            case 10:
            case 11:
                int iDecodeVarint32 = ArrayDecoders.decodeVarint32(bArr, i7, registers);
                registers.object1 = Integer.valueOf(registers.int1);
                return iDecodeVarint32;
            case 12:
            case 13:
                int iDecodeVarint65 = ArrayDecoders.decodeVarint64(bArr, i7, registers);
                registers.object1 = Long.valueOf(registers.long1);
                return iDecodeVarint65;
            case 14:
                return ArrayDecoders.decodeMessageField(Protobuf.getInstance().schemaFor((Class) cls), bArr, i7, i8, registers);
            case 15:
                int iDecodeVarint33 = ArrayDecoders.decodeVarint32(bArr, i7, registers);
                registers.object1 = Integer.valueOf(CodedInputStream.decodeZigZag32(registers.int1));
                return iDecodeVarint33;
            case 16:
                int iDecodeVarint66 = ArrayDecoders.decodeVarint64(bArr, i7, registers);
                registers.object1 = Long.valueOf(CodedInputStream.decodeZigZag64(registers.long1));
                return iDecodeVarint66;
            case 17:
                return ArrayDecoders.decodeStringRequireUtf8(bArr, i7, registers);
            default:
                throw new RuntimeException("unsupported field type.");
        }
    }

    private static <T> double doubleAt(T t6, long j7) {
        return UnsafeUtil.getDouble(t6, j7);
    }

    private final <UT, UB> UB filterMapUnknownEnumValues(Object obj, int i7, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        Internal.EnumVerifier enumFieldVerifier;
        int iNumberAt = numberAt(i7);
        Object object = UnsafeUtil.getObject(obj, offset(typeAndOffsetAt(i7)));
        return (object == null || (enumFieldVerifier = getEnumFieldVerifier(i7)) == null) ? ub : (UB) filterUnknownEnumMap(i7, iNumberAt, this.mapFieldSchema.forMutableMapData(object), enumFieldVerifier, ub, unknownFieldSchema);
    }

    private final <K, V, UT, UB> UB filterUnknownEnumMap(int i7, int i8, Map<K, V> map, Internal.EnumVerifier enumVerifier, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        MapEntryLite.Metadata<?, ?> metadataForMapMetadata = this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i7));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!enumVerifier.isInRange(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = unknownFieldSchema.newBuilder();
                }
                ByteString.CodedBuilder codedBuilderNewCodedBuilder = ByteString.newCodedBuilder(MapEntryLite.computeSerializedSize(metadataForMapMetadata, next.getKey(), next.getValue()));
                try {
                    MapEntryLite.writeTo(codedBuilderNewCodedBuilder.getCodedOutput(), metadataForMapMetadata, next.getKey(), next.getValue());
                    unknownFieldSchema.addLengthDelimited(ub, i8, codedBuilderNewCodedBuilder.build());
                    it.remove();
                } catch (IOException e7) {
                    throw new RuntimeException(e7);
                }
            }
        }
        return ub;
    }

    private static <T> float floatAt(T t6, long j7) {
        return UnsafeUtil.getFloat(t6, j7);
    }

    private Internal.EnumVerifier getEnumFieldVerifier(int i7) {
        return (Internal.EnumVerifier) this.objects[((i7 / 3) * 2) + 1];
    }

    private Object getMapFieldDefaultEntry(int i7) {
        return this.objects[(i7 / 3) * 2];
    }

    private Schema getMessageFieldSchema(int i7) {
        int i8 = (i7 / 3) * 2;
        Schema schema = (Schema) this.objects[i8];
        if (schema != null) {
            return schema;
        }
        Schema<T> schemaSchemaFor = Protobuf.getInstance().schemaFor((Class) this.objects[i8 + 1]);
        this.objects[i8] = schemaSchemaFor;
        return schemaSchemaFor;
    }

    static UnknownFieldSetLite getMutableUnknownFields(Object obj) {
        GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) obj;
        UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
        if (unknownFieldSetLite != UnknownFieldSetLite.getDefaultInstance()) {
            return unknownFieldSetLite;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        generatedMessageLite.unknownFields = unknownFieldSetLiteNewInstance;
        return unknownFieldSetLiteNewInstance;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x0079 A[PHI: r6
  0x0079: PHI (r6v4 int) = 
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v8 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v1 int)
  (r6v9 int)
  (r6v1 int)
 binds: [B:21:0x0060, B:225:0x04ca, B:222:0x04bf, B:216:0x04a3, B:213:0x0491, B:210:0x0481, B:207:0x0473, B:204:0x0465, B:201:0x045a, B:198:0x0450, B:195:0x0442, B:192:0x0434, B:189:0x0420, B:165:0x032f, B:159:0x0311, B:153:0x02f3, B:147:0x02d5, B:141:0x02b7, B:135:0x0299, B:129:0x027b, B:123:0x025d, B:117:0x023f, B:111:0x0222, B:105:0x0205, B:99:0x01e8, B:93:0x01cb, B:86:0x01ab, B:81:0x0177, B:78:0x016b, B:75:0x015b, B:72:0x014b, B:69:0x013b, B:66:0x012f, B:63:0x0123, B:60:0x0116, B:54:0x00f8, B:51:0x00e5, B:48:0x00d4, B:45:0x00c5, B:42:0x00b6, B:40:0x00b0, B:38:0x00a9, B:35:0x009e, B:32:0x008f, B:29:0x0080, B:26:0x0078, B:24:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    private int getSerializedSizeProto2(T t6) {
        int i7;
        int i8;
        int iComputeDoubleSize;
        int iComputeBoolSize;
        int iComputeSFixed32Size;
        boolean z6;
        int iComputeSizeFixed32List;
        int iComputeSizeFixed64ListNoTag;
        int iComputeTagSize;
        int iComputeUInt32SizeNoTag;
        Unsafe unsafe = UNSAFE;
        int i9 = -1;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < this.buffer.length) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i10);
            int iNumberAt = numberAt(i10);
            int iType = type(iTypeAndOffsetAt);
            if (iType <= 17) {
                i7 = this.buffer[i10 + 2];
                int i13 = OFFSET_MASK & i7;
                int i14 = 1 << (i7 >>> 20);
                if (i13 != i9) {
                    i12 = unsafe.getInt(t6, i13);
                    i9 = i13;
                }
                i8 = i14;
            } else {
                i7 = (!this.useCachedSizeField || iType < FieldType.DOUBLE_LIST_PACKED.id() || iType > FieldType.SINT64_LIST_PACKED.id()) ? 0 : this.buffer[i10 + 2] & OFFSET_MASK;
                i8 = 0;
            }
            long jOffset = offset(iTypeAndOffsetAt);
            int i15 = i9;
            switch (iType) {
                case 0:
                    if ((i12 & i8) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 1:
                    if ((i12 & i8) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 2:
                    if ((i12 & i8) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iNumberAt, unsafe.getLong(t6, jOffset));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 3:
                    if ((i12 & i8) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iNumberAt, unsafe.getLong(t6, jOffset));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 4:
                    if ((i12 & i8) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iNumberAt, unsafe.getInt(t6, jOffset));
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 5:
                    if ((i12 & i8) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 6:
                    if ((i12 & i8) != 0) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        i11 += iComputeDoubleSize;
                    }
                    break;
                case 7:
                    if ((i12 & i8) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 8:
                    if ((i12 & i8) != 0) {
                        Object object = unsafe.getObject(t6, jOffset);
                        iComputeBoolSize = object instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object) : CodedOutputStream.computeStringSize(iNumberAt, (String) object);
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 9:
                    if ((i12 & i8) != 0) {
                        iComputeBoolSize = SchemaUtil.computeSizeMessage(iNumberAt, unsafe.getObject(t6, jOffset), getMessageFieldSchema(i10));
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 10:
                    if ((i12 & i8) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) unsafe.getObject(t6, jOffset));
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 11:
                    if ((i12 & i8) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeUInt32Size(iNumberAt, unsafe.getInt(t6, jOffset));
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 12:
                    if ((i12 & i8) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeEnumSize(iNumberAt, unsafe.getInt(t6, jOffset));
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 13:
                    if ((i12 & i8) != 0) {
                        iComputeSFixed32Size = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 14:
                    if ((i12 & i8) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 15:
                    if ((i12 & i8) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeSInt32Size(iNumberAt, unsafe.getInt(t6, jOffset));
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 16:
                    if ((i12 & i8) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeSInt64Size(iNumberAt, unsafe.getLong(t6, jOffset));
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 17:
                    if ((i12 & i8) != 0) {
                        iComputeBoolSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) unsafe.getObject(t6, jOffset), getMessageFieldSchema(i10));
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 18:
                    iComputeBoolSize = SchemaUtil.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t6, jOffset), false);
                    i11 += iComputeBoolSize;
                    break;
                case 19:
                    z6 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t6, jOffset), false);
                    i11 += iComputeSizeFixed32List;
                    break;
                case 20:
                    z6 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeInt64List(iNumberAt, (List) unsafe.getObject(t6, jOffset), false);
                    i11 += iComputeSizeFixed32List;
                    break;
                case 21:
                    z6 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeUInt64List(iNumberAt, (List) unsafe.getObject(t6, jOffset), false);
                    i11 += iComputeSizeFixed32List;
                    break;
                case 22:
                    z6 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeInt32List(iNumberAt, (List) unsafe.getObject(t6, jOffset), false);
                    i11 += iComputeSizeFixed32List;
                    break;
                case 23:
                    z6 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t6, jOffset), false);
                    i11 += iComputeSizeFixed32List;
                    break;
                case 24:
                    z6 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t6, jOffset), false);
                    i11 += iComputeSizeFixed32List;
                    break;
                case 25:
                    z6 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeBoolList(iNumberAt, (List) unsafe.getObject(t6, jOffset), false);
                    i11 += iComputeSizeFixed32List;
                    break;
                case 26:
                    iComputeBoolSize = SchemaUtil.computeSizeStringList(iNumberAt, (List) unsafe.getObject(t6, jOffset));
                    i11 += iComputeBoolSize;
                    break;
                case 27:
                    iComputeBoolSize = SchemaUtil.computeSizeMessageList(iNumberAt, (List) unsafe.getObject(t6, jOffset), getMessageFieldSchema(i10));
                    i11 += iComputeBoolSize;
                    break;
                case 28:
                    iComputeBoolSize = SchemaUtil.computeSizeByteStringList(iNumberAt, (List) unsafe.getObject(t6, jOffset));
                    i11 += iComputeBoolSize;
                    break;
                case 29:
                    iComputeBoolSize = SchemaUtil.computeSizeUInt32List(iNumberAt, (List) unsafe.getObject(t6, jOffset), false);
                    i11 += iComputeBoolSize;
                    break;
                case 30:
                    z6 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeEnumList(iNumberAt, (List) unsafe.getObject(t6, jOffset), false);
                    i11 += iComputeSizeFixed32List;
                    break;
                case 31:
                    z6 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeFixed32List(iNumberAt, (List) unsafe.getObject(t6, jOffset), false);
                    i11 += iComputeSizeFixed32List;
                    break;
                case 32:
                    z6 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeFixed64List(iNumberAt, (List) unsafe.getObject(t6, jOffset), false);
                    i11 += iComputeSizeFixed32List;
                    break;
                case 33:
                    z6 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeSInt32List(iNumberAt, (List) unsafe.getObject(t6, jOffset), false);
                    i11 += iComputeSizeFixed32List;
                    break;
                case 34:
                    z6 = false;
                    iComputeSizeFixed32List = SchemaUtil.computeSizeSInt64List(iNumberAt, (List) unsafe.getObject(t6, jOffset), false);
                    i11 += iComputeSizeFixed32List;
                    break;
                case 35:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i7, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 36:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i7, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 37:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeInt64ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i7, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 38:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeUInt64ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i7, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 39:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeInt32ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i7, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 40:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i7, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 41:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i7, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 42:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeBoolListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i7, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 43:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeUInt32ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i7, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 44:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeEnumListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i7, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 45:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i7, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 46:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i7, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 47:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeSInt32ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i7, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 48:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeSInt64ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i7, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeSFixed32Size = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 49:
                    iComputeBoolSize = SchemaUtil.computeSizeGroupList(iNumberAt, (List) unsafe.getObject(t6, jOffset), getMessageFieldSchema(i10));
                    i11 += iComputeBoolSize;
                    break;
                case 50:
                    iComputeBoolSize = this.mapFieldSchema.getSerializedSize(iNumberAt, unsafe.getObject(t6, jOffset), getMapFieldDefaultEntry(i10));
                    i11 += iComputeBoolSize;
                    break;
                case 51:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 52:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 53:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeInt64Size(iNumberAt, oneofLongAt(t6, jOffset));
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 54:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt64Size(iNumberAt, oneofLongAt(t6, jOffset));
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 55:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeInt32Size(iNumberAt, oneofIntAt(t6, jOffset));
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 56:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 57:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeSFixed32Size = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 58:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 59:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        Object object2 = unsafe.getObject(t6, jOffset);
                        iComputeBoolSize = object2 instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object2) : CodedOutputStream.computeStringSize(iNumberAt, (String) object2);
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 60:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeBoolSize = SchemaUtil.computeSizeMessage(iNumberAt, unsafe.getObject(t6, jOffset), getMessageFieldSchema(i10));
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 61:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) unsafe.getObject(t6, jOffset));
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 62:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeUInt32Size(iNumberAt, oneofIntAt(t6, jOffset));
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 63:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeEnumSize(iNumberAt, oneofIntAt(t6, jOffset));
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 64:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeSFixed32Size = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        i11 += iComputeSFixed32Size;
                    }
                    break;
                case 65:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 66:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt32Size(iNumberAt, oneofIntAt(t6, jOffset));
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 67:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeSInt64Size(iNumberAt, oneofLongAt(t6, jOffset));
                        i11 += iComputeBoolSize;
                    }
                    break;
                case 68:
                    if (isOneofPresent(t6, iNumberAt, i10)) {
                        iComputeBoolSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) unsafe.getObject(t6, jOffset), getMessageFieldSchema(i10));
                        i11 += iComputeBoolSize;
                    }
                    break;
                default:
                    break;
            }
            i10 += 3;
            i9 = i15;
        }
        int unknownFieldsSerializedSize = i11 + getUnknownFieldsSerializedSize(this.unknownFieldSchema, t6);
        return this.hasExtensions ? unknownFieldsSerializedSize + this.extensionSchema.getExtensions(t6).getSerializedSize() : unknownFieldsSerializedSize;
    }

    private int getSerializedSizeProto3(T t6) {
        int iComputeDoubleSize;
        int iComputeSizeFixed64ListNoTag;
        int iComputeTagSize;
        int iComputeUInt32SizeNoTag;
        Unsafe unsafe = UNSAFE;
        int i7 = 0;
        for (int i8 = 0; i8 < this.buffer.length; i8 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i8);
            int iType = type(iTypeAndOffsetAt);
            int iNumberAt = numberAt(i8);
            long jOffset = offset(iTypeAndOffsetAt);
            int i9 = (iType < FieldType.DOUBLE_LIST_PACKED.id() || iType > FieldType.SINT64_LIST_PACKED.id()) ? 0 : this.buffer[i8 + 2] & OFFSET_MASK;
            switch (iType) {
                case 0:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 1:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 2:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iNumberAt, UnsafeUtil.getLong(t6, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 3:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iNumberAt, UnsafeUtil.getLong(t6, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 4:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iNumberAt, UnsafeUtil.getInt(t6, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 5:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 6:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 7:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 8:
                    if (isFieldPresent(t6, i8)) {
                        Object object = UnsafeUtil.getObject(t6, jOffset);
                        iComputeDoubleSize = object instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object) : CodedOutputStream.computeStringSize(iNumberAt, (String) object);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 9:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = SchemaUtil.computeSizeMessage(iNumberAt, UnsafeUtil.getObject(t6, jOffset), getMessageFieldSchema(i8));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 10:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) UnsafeUtil.getObject(t6, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 11:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt32Size(iNumberAt, UnsafeUtil.getInt(t6, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 12:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeEnumSize(iNumberAt, UnsafeUtil.getInt(t6, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 13:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 14:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 15:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt32Size(iNumberAt, UnsafeUtil.getInt(t6, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 16:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt64Size(iNumberAt, UnsafeUtil.getLong(t6, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 17:
                    if (isFieldPresent(t6, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) UnsafeUtil.getObject(t6, jOffset), getMessageFieldSchema(i8));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 18:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed64List(iNumberAt, listAt(t6, jOffset), false);
                    i7 += iComputeDoubleSize;
                    break;
                case 19:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed32List(iNumberAt, listAt(t6, jOffset), false);
                    i7 += iComputeDoubleSize;
                    break;
                case 20:
                    iComputeDoubleSize = SchemaUtil.computeSizeInt64List(iNumberAt, listAt(t6, jOffset), false);
                    i7 += iComputeDoubleSize;
                    break;
                case 21:
                    iComputeDoubleSize = SchemaUtil.computeSizeUInt64List(iNumberAt, listAt(t6, jOffset), false);
                    i7 += iComputeDoubleSize;
                    break;
                case 22:
                    iComputeDoubleSize = SchemaUtil.computeSizeInt32List(iNumberAt, listAt(t6, jOffset), false);
                    i7 += iComputeDoubleSize;
                    break;
                case 23:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed64List(iNumberAt, listAt(t6, jOffset), false);
                    i7 += iComputeDoubleSize;
                    break;
                case 24:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed32List(iNumberAt, listAt(t6, jOffset), false);
                    i7 += iComputeDoubleSize;
                    break;
                case 25:
                    iComputeDoubleSize = SchemaUtil.computeSizeBoolList(iNumberAt, listAt(t6, jOffset), false);
                    i7 += iComputeDoubleSize;
                    break;
                case 26:
                    iComputeDoubleSize = SchemaUtil.computeSizeStringList(iNumberAt, listAt(t6, jOffset));
                    i7 += iComputeDoubleSize;
                    break;
                case 27:
                    iComputeDoubleSize = SchemaUtil.computeSizeMessageList(iNumberAt, listAt(t6, jOffset), getMessageFieldSchema(i8));
                    i7 += iComputeDoubleSize;
                    break;
                case 28:
                    iComputeDoubleSize = SchemaUtil.computeSizeByteStringList(iNumberAt, listAt(t6, jOffset));
                    i7 += iComputeDoubleSize;
                    break;
                case 29:
                    iComputeDoubleSize = SchemaUtil.computeSizeUInt32List(iNumberAt, listAt(t6, jOffset), false);
                    i7 += iComputeDoubleSize;
                    break;
                case 30:
                    iComputeDoubleSize = SchemaUtil.computeSizeEnumList(iNumberAt, listAt(t6, jOffset), false);
                    i7 += iComputeDoubleSize;
                    break;
                case 31:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed32List(iNumberAt, listAt(t6, jOffset), false);
                    i7 += iComputeDoubleSize;
                    break;
                case 32:
                    iComputeDoubleSize = SchemaUtil.computeSizeFixed64List(iNumberAt, listAt(t6, jOffset), false);
                    i7 += iComputeDoubleSize;
                    break;
                case 33:
                    iComputeDoubleSize = SchemaUtil.computeSizeSInt32List(iNumberAt, listAt(t6, jOffset), false);
                    i7 += iComputeDoubleSize;
                    break;
                case 34:
                    iComputeDoubleSize = SchemaUtil.computeSizeSInt64List(iNumberAt, listAt(t6, jOffset), false);
                    i7 += iComputeDoubleSize;
                    break;
                case 35:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i9, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 36:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i9, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 37:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeInt64ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i9, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 38:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeUInt64ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i9, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 39:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeInt32ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i9, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 40:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i9, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 41:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i9, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 42:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeBoolListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i9, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 43:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeUInt32ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i9, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 44:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeEnumListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i9, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 45:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed32ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i9, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 46:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeFixed64ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i9, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 47:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeSInt32ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i9, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 48:
                    iComputeSizeFixed64ListNoTag = SchemaUtil.computeSizeSInt64ListNoTag((List) unsafe.getObject(t6, jOffset));
                    if (iComputeSizeFixed64ListNoTag > 0) {
                        if (this.useCachedSizeField) {
                            unsafe.putInt(t6, i9, iComputeSizeFixed64ListNoTag);
                        }
                        iComputeTagSize = CodedOutputStream.computeTagSize(iNumberAt);
                        iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(iComputeSizeFixed64ListNoTag);
                        iComputeDoubleSize = iComputeTagSize + iComputeUInt32SizeNoTag + iComputeSizeFixed64ListNoTag;
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 49:
                    iComputeDoubleSize = SchemaUtil.computeSizeGroupList(iNumberAt, listAt(t6, jOffset), getMessageFieldSchema(i8));
                    i7 += iComputeDoubleSize;
                    break;
                case 50:
                    iComputeDoubleSize = this.mapFieldSchema.getSerializedSize(iNumberAt, UnsafeUtil.getObject(t6, jOffset), getMapFieldDefaultEntry(i8));
                    i7 += iComputeDoubleSize;
                    break;
                case 51:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeDoubleSize(iNumberAt, 0.0d);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 52:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeFloatSize(iNumberAt, 0.0f);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 53:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt64Size(iNumberAt, oneofLongAt(t6, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 54:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt64Size(iNumberAt, oneofLongAt(t6, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 55:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeInt32Size(iNumberAt, oneofIntAt(t6, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 56:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed64Size(iNumberAt, 0L);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 57:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeFixed32Size(iNumberAt, 0);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 58:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeBoolSize(iNumberAt, true);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 59:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        Object object2 = UnsafeUtil.getObject(t6, jOffset);
                        iComputeDoubleSize = object2 instanceof ByteString ? CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) object2) : CodedOutputStream.computeStringSize(iNumberAt, (String) object2);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 60:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = SchemaUtil.computeSizeMessage(iNumberAt, UnsafeUtil.getObject(t6, jOffset), getMessageFieldSchema(i8));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 61:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeBytesSize(iNumberAt, (ByteString) UnsafeUtil.getObject(t6, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 62:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeUInt32Size(iNumberAt, oneofIntAt(t6, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 63:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeEnumSize(iNumberAt, oneofIntAt(t6, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 64:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed32Size(iNumberAt, 0);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 65:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeSFixed64Size(iNumberAt, 0L);
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 66:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt32Size(iNumberAt, oneofIntAt(t6, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 67:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeSInt64Size(iNumberAt, oneofLongAt(t6, jOffset));
                        i7 += iComputeDoubleSize;
                    }
                    break;
                case 68:
                    if (isOneofPresent(t6, iNumberAt, i8)) {
                        iComputeDoubleSize = CodedOutputStream.computeGroupSize(iNumberAt, (MessageLite) UnsafeUtil.getObject(t6, jOffset), getMessageFieldSchema(i8));
                        i7 += iComputeDoubleSize;
                    }
                    break;
            }
        }
        return i7 + getUnknownFieldsSerializedSize(this.unknownFieldSchema, t6);
    }

    private <UT, UB> int getUnknownFieldsSerializedSize(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t6) {
        return unknownFieldSchema.getSerializedSize(unknownFieldSchema.getFromMessage(t6));
    }

    private static <T> int intAt(T t6, long j7) {
        return UnsafeUtil.getInt(t6, j7);
    }

    private static boolean isEnforceUtf8(int i7) {
        return (i7 & 536870912) != 0;
    }

    private boolean isFieldPresent(T t6, int i7, int i8, int i9) {
        if (this.proto3) {
            return isFieldPresent(t6, i7);
        }
        return (i8 & i9) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <N> boolean isListInitialized(Object obj, int i7, int i8) {
        List list = (List) UnsafeUtil.getObject(obj, offset(i7));
        if (list.isEmpty()) {
            return true;
        }
        Schema messageFieldSchema = getMessageFieldSchema(i8);
        for (int i9 = 0; i9 < list.size(); i9++) {
            if (!messageFieldSchema.isInitialized(list.get(i9))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [androidx.datastore.preferences.protobuf.Schema] */
    private boolean isMapInitialized(T t6, int i7, int i8) {
        Map<?, ?> mapForMapData = this.mapFieldSchema.forMapData(UnsafeUtil.getObject(t6, offset(i7)));
        if (mapForMapData.isEmpty()) {
            return true;
        }
        if (this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i8)).valueType.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
        }
        ?? SchemaFor = 0;
        for (Object obj : mapForMapData.values()) {
            SchemaFor = SchemaFor;
            if (SchemaFor == 0) {
                SchemaFor = Protobuf.getInstance().schemaFor((Class) obj.getClass());
            }
            if (!SchemaFor.isInitialized(obj)) {
                return false;
            }
        }
        return true;
    }

    private boolean isOneofCaseEqual(T t6, T t7, int i7) {
        long jPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i7) & OFFSET_MASK;
        return UnsafeUtil.getInt(t6, jPresenceMaskAndOffsetAt) == UnsafeUtil.getInt(t7, jPresenceMaskAndOffsetAt);
    }

    private boolean isOneofPresent(T t6, int i7, int i8) {
        return UnsafeUtil.getInt(t6, (long) (presenceMaskAndOffsetAt(i8) & OFFSET_MASK)) == i7;
    }

    private static boolean isRequired(int i7) {
        return (i7 & 268435456) != 0;
    }

    private static List<?> listAt(Object obj, long j7) {
        return (List) UnsafeUtil.getObject(obj, j7);
    }

    private static <T> long longAt(T t6, long j7) {
        return UnsafeUtil.getLong(t6, j7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends FieldSet.FieldDescriptorLite<ET>> void mergeFromHelper(UnknownFieldSchema<UT, UB> unknownFieldSchema, ExtensionSchema<ET> extensionSchema, T t6, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        Object objFilterMapUnknownEnumValues = null;
        Object mutableExtensions = null;
        while (true) {
            try {
                int fieldNumber = reader.getFieldNumber();
                int iPositionForFieldNumber = positionForFieldNumber(fieldNumber);
                if (iPositionForFieldNumber >= 0) {
                    int iTypeAndOffsetAt = typeAndOffsetAt(iPositionForFieldNumber);
                    try {
                        switch (type(iTypeAndOffsetAt)) {
                            case 0:
                                UnsafeUtil.putDouble(t6, offset(iTypeAndOffsetAt), reader.readDouble());
                                setFieldPresent(t6, iPositionForFieldNumber);
                                break;
                            case 1:
                                UnsafeUtil.putFloat(t6, offset(iTypeAndOffsetAt), reader.readFloat());
                                setFieldPresent(t6, iPositionForFieldNumber);
                                break;
                            case 2:
                                UnsafeUtil.putLong(t6, offset(iTypeAndOffsetAt), reader.readInt64());
                                setFieldPresent(t6, iPositionForFieldNumber);
                                break;
                            case 3:
                                UnsafeUtil.putLong(t6, offset(iTypeAndOffsetAt), reader.readUInt64());
                                setFieldPresent(t6, iPositionForFieldNumber);
                                break;
                            case 4:
                                UnsafeUtil.putInt(t6, offset(iTypeAndOffsetAt), reader.readInt32());
                                setFieldPresent(t6, iPositionForFieldNumber);
                                break;
                            case 5:
                                UnsafeUtil.putLong(t6, offset(iTypeAndOffsetAt), reader.readFixed64());
                                setFieldPresent(t6, iPositionForFieldNumber);
                                break;
                            case 6:
                                UnsafeUtil.putInt(t6, offset(iTypeAndOffsetAt), reader.readFixed32());
                                setFieldPresent(t6, iPositionForFieldNumber);
                                break;
                            case 7:
                                UnsafeUtil.putBoolean(t6, offset(iTypeAndOffsetAt), reader.readBool());
                                setFieldPresent(t6, iPositionForFieldNumber);
                                break;
                            case 8:
                                readString(t6, iTypeAndOffsetAt, reader);
                                setFieldPresent(t6, iPositionForFieldNumber);
                                break;
                            case 9:
                                if (isFieldPresent(t6, iPositionForFieldNumber)) {
                                    UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Internal.mergeMessage(UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), reader.readMessageBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite)));
                                } else {
                                    UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), reader.readMessageBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite));
                                    setFieldPresent(t6, iPositionForFieldNumber);
                                }
                                break;
                            case 10:
                                UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), reader.readBytes());
                                setFieldPresent(t6, iPositionForFieldNumber);
                                break;
                            case 11:
                                UnsafeUtil.putInt(t6, offset(iTypeAndOffsetAt), reader.readUInt32());
                                setFieldPresent(t6, iPositionForFieldNumber);
                                break;
                            case 12:
                                int i7 = reader.readEnum();
                                Internal.EnumVerifier enumFieldVerifier = getEnumFieldVerifier(iPositionForFieldNumber);
                                if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i7)) {
                                    UnsafeUtil.putInt(t6, offset(iTypeAndOffsetAt), i7);
                                    setFieldPresent(t6, iPositionForFieldNumber);
                                } else {
                                    objFilterMapUnknownEnumValues = SchemaUtil.storeUnknownEnum(fieldNumber, i7, objFilterMapUnknownEnumValues, unknownFieldSchema);
                                }
                                break;
                            case 13:
                                UnsafeUtil.putInt(t6, offset(iTypeAndOffsetAt), reader.readSFixed32());
                                setFieldPresent(t6, iPositionForFieldNumber);
                                break;
                            case 14:
                                UnsafeUtil.putLong(t6, offset(iTypeAndOffsetAt), reader.readSFixed64());
                                setFieldPresent(t6, iPositionForFieldNumber);
                                break;
                            case 15:
                                UnsafeUtil.putInt(t6, offset(iTypeAndOffsetAt), reader.readSInt32());
                                setFieldPresent(t6, iPositionForFieldNumber);
                                break;
                            case 16:
                                UnsafeUtil.putLong(t6, offset(iTypeAndOffsetAt), reader.readSInt64());
                                setFieldPresent(t6, iPositionForFieldNumber);
                                break;
                            case 17:
                                if (isFieldPresent(t6, iPositionForFieldNumber)) {
                                    UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Internal.mergeMessage(UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), reader.readGroupBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite)));
                                } else {
                                    UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), reader.readGroupBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite));
                                    setFieldPresent(t6, iPositionForFieldNumber);
                                }
                                break;
                            case 18:
                                reader.readDoubleList(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 19:
                                reader.readFloatList(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 20:
                                reader.readInt64List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 21:
                                reader.readUInt64List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 22:
                                reader.readInt32List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 23:
                                reader.readFixed64List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 24:
                                reader.readFixed32List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 25:
                                reader.readBoolList(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 26:
                                readStringList(t6, iTypeAndOffsetAt, reader);
                                break;
                            case 27:
                                readMessageList(t6, iTypeAndOffsetAt, reader, getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite);
                                break;
                            case 28:
                                reader.readBytesList(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 29:
                                reader.readUInt32List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 30:
                                List<Integer> listMutableListAt = this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt));
                                reader.readEnumList(listMutableListAt);
                                objFilterMapUnknownEnumValues = SchemaUtil.filterUnknownEnumList(fieldNumber, listMutableListAt, getEnumFieldVerifier(iPositionForFieldNumber), objFilterMapUnknownEnumValues, unknownFieldSchema);
                                break;
                            case 31:
                                reader.readSFixed32List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 32:
                                reader.readSFixed64List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 33:
                                reader.readSInt32List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 34:
                                reader.readSInt64List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 35:
                                reader.readDoubleList(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 36:
                                reader.readFloatList(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 37:
                                reader.readInt64List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 38:
                                reader.readUInt64List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 39:
                                reader.readInt32List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 40:
                                reader.readFixed64List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 41:
                                reader.readFixed32List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 42:
                                reader.readBoolList(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 43:
                                reader.readUInt32List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 44:
                                List<Integer> listMutableListAt2 = this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt));
                                reader.readEnumList(listMutableListAt2);
                                objFilterMapUnknownEnumValues = SchemaUtil.filterUnknownEnumList(fieldNumber, listMutableListAt2, getEnumFieldVerifier(iPositionForFieldNumber), objFilterMapUnknownEnumValues, unknownFieldSchema);
                                break;
                            case 45:
                                reader.readSFixed32List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 46:
                                reader.readSFixed64List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 47:
                                reader.readSInt32List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 48:
                                reader.readSInt64List(this.listFieldSchema.mutableListAt(t6, offset(iTypeAndOffsetAt)));
                                break;
                            case 49:
                                readGroupList(t6, offset(iTypeAndOffsetAt), reader, getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite);
                                break;
                            case 50:
                                mergeMap(t6, iPositionForFieldNumber, getMapFieldDefaultEntry(iPositionForFieldNumber), extensionRegistryLite, reader);
                                break;
                            case 51:
                                UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Double.valueOf(reader.readDouble()));
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 52:
                                UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Float.valueOf(reader.readFloat()));
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 53:
                                UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Long.valueOf(reader.readInt64()));
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 54:
                                UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Long.valueOf(reader.readUInt64()));
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 55:
                                UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readInt32()));
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 56:
                                UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Long.valueOf(reader.readFixed64()));
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 57:
                                UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readFixed32()));
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 58:
                                UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Boolean.valueOf(reader.readBool()));
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 59:
                                readString(t6, iTypeAndOffsetAt, reader);
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 60:
                                if (isOneofPresent(t6, fieldNumber, iPositionForFieldNumber)) {
                                    UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Internal.mergeMessage(UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), reader.readMessageBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite)));
                                } else {
                                    UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), reader.readMessageBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite));
                                    setFieldPresent(t6, iPositionForFieldNumber);
                                }
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 61:
                                UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), reader.readBytes());
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 62:
                                UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readUInt32()));
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 63:
                                int i8 = reader.readEnum();
                                Internal.EnumVerifier enumFieldVerifier2 = getEnumFieldVerifier(iPositionForFieldNumber);
                                if (enumFieldVerifier2 == null || enumFieldVerifier2.isInRange(i8)) {
                                    UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Integer.valueOf(i8));
                                    setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                } else {
                                    objFilterMapUnknownEnumValues = SchemaUtil.storeUnknownEnum(fieldNumber, i8, objFilterMapUnknownEnumValues, unknownFieldSchema);
                                }
                                break;
                            case 64:
                                UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readSFixed32()));
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 65:
                                UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Long.valueOf(reader.readSFixed64()));
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 66:
                                UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Integer.valueOf(reader.readSInt32()));
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 67:
                                UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), Long.valueOf(reader.readSInt64()));
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            case 68:
                                UnsafeUtil.putObject(t6, offset(iTypeAndOffsetAt), reader.readGroupBySchemaWithCheck(getMessageFieldSchema(iPositionForFieldNumber), extensionRegistryLite));
                                setOneofPresent(t6, fieldNumber, iPositionForFieldNumber);
                                break;
                            default:
                                if (objFilterMapUnknownEnumValues == null) {
                                    objFilterMapUnknownEnumValues = unknownFieldSchema.newBuilder();
                                }
                                if (!unknownFieldSchema.mergeOneFieldFrom(objFilterMapUnknownEnumValues, reader)) {
                                    for (int i9 = this.checkInitializedCount; i9 < this.repeatedFieldOffsetStart; i9++) {
                                        objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t6, this.intArray[i9], objFilterMapUnknownEnumValues, unknownFieldSchema);
                                    }
                                    if (objFilterMapUnknownEnumValues != null) {
                                        unknownFieldSchema.setBuilderToMessage(t6, objFilterMapUnknownEnumValues);
                                        return;
                                    }
                                    return;
                                }
                                break;
                                break;
                        }
                    } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                        if (!unknownFieldSchema.shouldDiscardUnknownFields(reader)) {
                            if (objFilterMapUnknownEnumValues == null) {
                                objFilterMapUnknownEnumValues = unknownFieldSchema.getBuilderFromMessage(t6);
                            }
                            if (!unknownFieldSchema.mergeOneFieldFrom(objFilterMapUnknownEnumValues, reader)) {
                                for (int i10 = this.checkInitializedCount; i10 < this.repeatedFieldOffsetStart; i10++) {
                                    objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t6, this.intArray[i10], objFilterMapUnknownEnumValues, unknownFieldSchema);
                                }
                                if (objFilterMapUnknownEnumValues != null) {
                                    unknownFieldSchema.setBuilderToMessage(t6, objFilterMapUnknownEnumValues);
                                    return;
                                }
                                return;
                            }
                        } else if (!reader.skipField()) {
                            for (int i11 = this.checkInitializedCount; i11 < this.repeatedFieldOffsetStart; i11++) {
                                objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t6, this.intArray[i11], objFilterMapUnknownEnumValues, unknownFieldSchema);
                            }
                            if (objFilterMapUnknownEnumValues != null) {
                                unknownFieldSchema.setBuilderToMessage(t6, objFilterMapUnknownEnumValues);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    if (fieldNumber == Integer.MAX_VALUE) {
                        for (int i12 = this.checkInitializedCount; i12 < this.repeatedFieldOffsetStart; i12++) {
                            objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t6, this.intArray[i12], objFilterMapUnknownEnumValues, unknownFieldSchema);
                        }
                        if (objFilterMapUnknownEnumValues != null) {
                            unknownFieldSchema.setBuilderToMessage(t6, objFilterMapUnknownEnumValues);
                            return;
                        }
                        return;
                    }
                    Object objFindExtensionByNumber = !this.hasExtensions ? null : extensionSchema.findExtensionByNumber(extensionRegistryLite, this.defaultInstance, fieldNumber);
                    if (objFindExtensionByNumber != null) {
                        if (mutableExtensions == null) {
                            mutableExtensions = extensionSchema.getMutableExtensions(t6);
                        }
                        objFilterMapUnknownEnumValues = extensionSchema.parseExtension(reader, objFindExtensionByNumber, extensionRegistryLite, mutableExtensions, objFilterMapUnknownEnumValues, unknownFieldSchema);
                    } else if (!unknownFieldSchema.shouldDiscardUnknownFields(reader)) {
                        if (objFilterMapUnknownEnumValues == null) {
                            objFilterMapUnknownEnumValues = unknownFieldSchema.getBuilderFromMessage(t6);
                        }
                        if (unknownFieldSchema.mergeOneFieldFrom(objFilterMapUnknownEnumValues, reader)) {
                        }
                    } else if (reader.skipField()) {
                    }
                }
            } catch (Throwable th) {
                for (int i13 = this.checkInitializedCount; i13 < this.repeatedFieldOffsetStart; i13++) {
                    objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t6, this.intArray[i13], objFilterMapUnknownEnumValues, unknownFieldSchema);
                }
                if (objFilterMapUnknownEnumValues != null) {
                    unknownFieldSchema.setBuilderToMessage(t6, objFilterMapUnknownEnumValues);
                }
                throw th;
            }
        }
        for (int i14 = this.checkInitializedCount; i14 < this.repeatedFieldOffsetStart; i14++) {
            objFilterMapUnknownEnumValues = filterMapUnknownEnumValues(t6, this.intArray[i14], objFilterMapUnknownEnumValues, unknownFieldSchema);
        }
        if (objFilterMapUnknownEnumValues != null) {
            unknownFieldSchema.setBuilderToMessage(t6, objFilterMapUnknownEnumValues);
        }
    }

    private final <K, V> void mergeMap(Object obj, int i7, Object obj2, ExtensionRegistryLite extensionRegistryLite, Reader reader) throws IOException {
        long jOffset = offset(typeAndOffsetAt(i7));
        Object object = UnsafeUtil.getObject(obj, jOffset);
        if (object == null) {
            object = this.mapFieldSchema.newMapField(obj2);
            UnsafeUtil.putObject(obj, jOffset, object);
        } else if (this.mapFieldSchema.isImmutable(object)) {
            Object objNewMapField = this.mapFieldSchema.newMapField(obj2);
            this.mapFieldSchema.mergeFrom(objNewMapField, object);
            UnsafeUtil.putObject(obj, jOffset, objNewMapField);
            object = objNewMapField;
        }
        reader.readMap(this.mapFieldSchema.forMutableMapData(object), this.mapFieldSchema.forMapMetadata(obj2), extensionRegistryLite);
    }

    private void mergeMessage(T t6, T t7, int i7) {
        long jOffset = offset(typeAndOffsetAt(i7));
        if (isFieldPresent(t7, i7)) {
            Object object = UnsafeUtil.getObject(t6, jOffset);
            Object object2 = UnsafeUtil.getObject(t7, jOffset);
            if (object != null && object2 != null) {
                UnsafeUtil.putObject(t6, jOffset, Internal.mergeMessage(object, object2));
                setFieldPresent(t6, i7);
            } else if (object2 != null) {
                UnsafeUtil.putObject(t6, jOffset, object2);
                setFieldPresent(t6, i7);
            }
        }
    }

    private void mergeOneofMessage(T t6, T t7, int i7) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i7);
        int iNumberAt = numberAt(i7);
        long jOffset = offset(iTypeAndOffsetAt);
        if (isOneofPresent(t7, iNumberAt, i7)) {
            Object object = UnsafeUtil.getObject(t6, jOffset);
            Object object2 = UnsafeUtil.getObject(t7, jOffset);
            if (object != null && object2 != null) {
                UnsafeUtil.putObject(t6, jOffset, Internal.mergeMessage(object, object2));
                setOneofPresent(t6, iNumberAt, i7);
            } else if (object2 != null) {
                UnsafeUtil.putObject(t6, jOffset, object2);
                setOneofPresent(t6, iNumberAt, i7);
            }
        }
    }

    private void mergeSingleField(T t6, T t7, int i7) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i7);
        long jOffset = offset(iTypeAndOffsetAt);
        int iNumberAt = numberAt(i7);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                if (isFieldPresent(t7, i7)) {
                    UnsafeUtil.putDouble(t6, jOffset, UnsafeUtil.getDouble(t7, jOffset));
                    setFieldPresent(t6, i7);
                }
                break;
            case 1:
                if (isFieldPresent(t7, i7)) {
                    UnsafeUtil.putFloat(t6, jOffset, UnsafeUtil.getFloat(t7, jOffset));
                    setFieldPresent(t6, i7);
                }
                break;
            case 2:
                if (isFieldPresent(t7, i7)) {
                    UnsafeUtil.putLong(t6, jOffset, UnsafeUtil.getLong(t7, jOffset));
                    setFieldPresent(t6, i7);
                }
                break;
            case 3:
                if (isFieldPresent(t7, i7)) {
                    UnsafeUtil.putLong(t6, jOffset, UnsafeUtil.getLong(t7, jOffset));
                    setFieldPresent(t6, i7);
                }
                break;
            case 4:
                if (isFieldPresent(t7, i7)) {
                    UnsafeUtil.putInt(t6, jOffset, UnsafeUtil.getInt(t7, jOffset));
                    setFieldPresent(t6, i7);
                }
                break;
            case 5:
                if (isFieldPresent(t7, i7)) {
                    UnsafeUtil.putLong(t6, jOffset, UnsafeUtil.getLong(t7, jOffset));
                    setFieldPresent(t6, i7);
                }
                break;
            case 6:
                if (isFieldPresent(t7, i7)) {
                    UnsafeUtil.putInt(t6, jOffset, UnsafeUtil.getInt(t7, jOffset));
                    setFieldPresent(t6, i7);
                }
                break;
            case 7:
                if (isFieldPresent(t7, i7)) {
                    UnsafeUtil.putBoolean(t6, jOffset, UnsafeUtil.getBoolean(t7, jOffset));
                    setFieldPresent(t6, i7);
                }
                break;
            case 8:
                if (isFieldPresent(t7, i7)) {
                    UnsafeUtil.putObject(t6, jOffset, UnsafeUtil.getObject(t7, jOffset));
                    setFieldPresent(t6, i7);
                }
                break;
            case 9:
                mergeMessage(t6, t7, i7);
                break;
            case 10:
                if (isFieldPresent(t7, i7)) {
                    UnsafeUtil.putObject(t6, jOffset, UnsafeUtil.getObject(t7, jOffset));
                    setFieldPresent(t6, i7);
                }
                break;
            case 11:
                if (isFieldPresent(t7, i7)) {
                    UnsafeUtil.putInt(t6, jOffset, UnsafeUtil.getInt(t7, jOffset));
                    setFieldPresent(t6, i7);
                }
                break;
            case 12:
                if (isFieldPresent(t7, i7)) {
                    UnsafeUtil.putInt(t6, jOffset, UnsafeUtil.getInt(t7, jOffset));
                    setFieldPresent(t6, i7);
                }
                break;
            case 13:
                if (isFieldPresent(t7, i7)) {
                    UnsafeUtil.putInt(t6, jOffset, UnsafeUtil.getInt(t7, jOffset));
                    setFieldPresent(t6, i7);
                }
                break;
            case 14:
                if (isFieldPresent(t7, i7)) {
                    UnsafeUtil.putLong(t6, jOffset, UnsafeUtil.getLong(t7, jOffset));
                    setFieldPresent(t6, i7);
                }
                break;
            case 15:
                if (isFieldPresent(t7, i7)) {
                    UnsafeUtil.putInt(t6, jOffset, UnsafeUtil.getInt(t7, jOffset));
                    setFieldPresent(t6, i7);
                }
                break;
            case 16:
                if (isFieldPresent(t7, i7)) {
                    UnsafeUtil.putLong(t6, jOffset, UnsafeUtil.getLong(t7, jOffset));
                    setFieldPresent(t6, i7);
                }
                break;
            case 17:
                mergeMessage(t6, t7, i7);
                break;
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                this.listFieldSchema.mergeListsAt(t6, t7, jOffset);
                break;
            case 50:
                SchemaUtil.mergeMap(this.mapFieldSchema, t6, t7, jOffset);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (isOneofPresent(t7, iNumberAt, i7)) {
                    UnsafeUtil.putObject(t6, jOffset, UnsafeUtil.getObject(t7, jOffset));
                    setOneofPresent(t6, iNumberAt, i7);
                }
                break;
            case 60:
                mergeOneofMessage(t6, t7, i7);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (isOneofPresent(t7, iNumberAt, i7)) {
                    UnsafeUtil.putObject(t6, jOffset, UnsafeUtil.getObject(t7, jOffset));
                    setOneofPresent(t6, iNumberAt, i7);
                }
                break;
            case 68:
                mergeOneofMessage(t6, t7, i7);
                break;
        }
    }

    static <T> MessageSchema<T> newSchema(Class<T> cls, MessageInfo messageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        return messageInfo instanceof RawMessageInfo ? newSchemaForRawMessageInfo((RawMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema) : newSchemaForMessageInfo((StructuralMessageInfo) messageInfo, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    static <T> MessageSchema<T> newSchemaForMessageInfo(StructuralMessageInfo structuralMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        int fieldNumber;
        int fieldNumber2;
        boolean z6 = structuralMessageInfo.getSyntax() == ProtoSyntax.PROTO3;
        FieldInfo[] fields = structuralMessageInfo.getFields();
        if (fields.length == 0) {
            fieldNumber = 0;
            fieldNumber2 = 0;
        } else {
            fieldNumber = fields[0].getFieldNumber();
            fieldNumber2 = fields[fields.length - 1].getFieldNumber();
        }
        int length = fields.length;
        int[] iArr = new int[length * 3];
        Object[] objArr = new Object[length * 2];
        int i7 = 0;
        int i8 = 0;
        for (FieldInfo fieldInfo : fields) {
            if (fieldInfo.getType() == FieldType.MAP) {
                i7++;
            } else if (fieldInfo.getType().id() >= 18 && fieldInfo.getType().id() <= 49) {
                i8++;
            }
        }
        int[] iArr2 = i7 > 0 ? new int[i7] : null;
        int[] iArr3 = i8 > 0 ? new int[i8] : null;
        int[] checkInitialized = structuralMessageInfo.getCheckInitialized();
        if (checkInitialized == null) {
            checkInitialized = EMPTY_INT_ARRAY;
        }
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i9 < fields.length) {
            FieldInfo fieldInfo2 = fields[i9];
            int fieldNumber3 = fieldInfo2.getFieldNumber();
            storeFieldData(fieldInfo2, iArr, i10, z6, objArr);
            if (i11 < checkInitialized.length && checkInitialized[i11] == fieldNumber3) {
                checkInitialized[i11] = i10;
                i11++;
            }
            if (fieldInfo2.getType() == FieldType.MAP) {
                iArr2[i12] = i10;
                i12++;
            } else {
                if (fieldInfo2.getType().id() >= 18 && fieldInfo2.getType().id() <= 49) {
                    iArr3[i13] = (int) UnsafeUtil.objectFieldOffset(fieldInfo2.getField());
                    i13++;
                }
                i9++;
                i10 += 3;
            }
            i9++;
            i10 += 3;
        }
        if (iArr2 == null) {
            iArr2 = EMPTY_INT_ARRAY;
        }
        if (iArr3 == null) {
            iArr3 = EMPTY_INT_ARRAY;
        }
        int[] iArr4 = new int[checkInitialized.length + iArr2.length + iArr3.length];
        System.arraycopy(checkInitialized, 0, iArr4, 0, checkInitialized.length);
        System.arraycopy(iArr2, 0, iArr4, checkInitialized.length, iArr2.length);
        System.arraycopy(iArr3, 0, iArr4, checkInitialized.length + iArr2.length, iArr3.length);
        return new MessageSchema<>(iArr, objArr, fieldNumber, fieldNumber2, structuralMessageInfo.getDefaultInstance(), z6, true, iArr4, checkInitialized.length, checkInitialized.length + iArr2.length, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0278  */
    /* JADX WARN: Code duplicated, block: B:126:0x027e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0294  */
    /* JADX WARN: Code duplicated, block: B:131:0x0298  */
    /* JADX WARN: Code duplicated, block: B:166:0x034f  */
    /* JADX WARN: Code duplicated, block: B:181:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:184:0x03ab  */
    static <T> MessageSchema<T> newSchemaForRawMessageInfo(RawMessageInfo rawMessageInfo, NewInstanceSchema newInstanceSchema, ListFieldSchema listFieldSchema, UnknownFieldSchema<?, ?> unknownFieldSchema, ExtensionSchema<?> extensionSchema, MapFieldSchema mapFieldSchema) {
        int i7;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int i8;
        int i9;
        int[] iArr;
        int i10;
        int i11;
        char cCharAt;
        int i12;
        char cCharAt2;
        int i13;
        char cCharAt3;
        int i14;
        char cCharAt4;
        int i15;
        char cCharAt5;
        int i16;
        char cCharAt6;
        int i17;
        char cCharAt7;
        int i18;
        char cCharAt8;
        int i19;
        int i20;
        boolean z6;
        int i21;
        int i22;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i23;
        int i24;
        int i25;
        java.lang.reflect.Field fieldReflectField;
        int i26;
        char cCharAt9;
        int i27;
        int i28;
        int i29;
        Object obj;
        java.lang.reflect.Field fieldReflectField2;
        int i30;
        Object obj2;
        java.lang.reflect.Field fieldReflectField3;
        int i31;
        char cCharAt10;
        int i32;
        char cCharAt11;
        int i33;
        char cCharAt12;
        int i34;
        char cCharAt13;
        char cCharAt14;
        int i35 = 0;
        boolean z7 = rawMessageInfo.getSyntax() == ProtoSyntax.PROTO3;
        String stringInfo = rawMessageInfo.getStringInfo();
        int length = stringInfo.length();
        int iCharAt4 = stringInfo.charAt(0);
        if (iCharAt4 >= 55296) {
            int i36 = iCharAt4 & 8191;
            int i37 = 1;
            int i38 = 13;
            while (true) {
                i7 = i37 + 1;
                cCharAt14 = stringInfo.charAt(i37);
                if (cCharAt14 < 55296) {
                    break;
                }
                i36 |= (cCharAt14 & 8191) << i38;
                i38 += 13;
                i37 = i7;
            }
            iCharAt4 = i36 | (cCharAt14 << i38);
        } else {
            i7 = 1;
        }
        int i39 = i7 + 1;
        int iCharAt5 = stringInfo.charAt(i7);
        if (iCharAt5 >= 55296) {
            int i40 = iCharAt5 & 8191;
            int i41 = 13;
            while (true) {
                i34 = i39 + 1;
                cCharAt13 = stringInfo.charAt(i39);
                if (cCharAt13 < 55296) {
                    break;
                }
                i40 |= (cCharAt13 & 8191) << i41;
                i41 += 13;
                i39 = i34;
            }
            iCharAt5 = i40 | (cCharAt13 << i41);
            i39 = i34;
        }
        if (iCharAt5 == 0) {
            i10 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i8 = 0;
            iCharAt3 = 0;
            iArr = EMPTY_INT_ARRAY;
            i9 = 0;
        } else {
            int i42 = i39 + 1;
            int iCharAt6 = stringInfo.charAt(i39);
            if (iCharAt6 >= 55296) {
                int i43 = iCharAt6 & 8191;
                int i44 = 13;
                while (true) {
                    i18 = i42 + 1;
                    cCharAt8 = stringInfo.charAt(i42);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt8 & 8191) << i44;
                    i44 += 13;
                    i42 = i18;
                }
                iCharAt6 = i43 | (cCharAt8 << i44);
                i42 = i18;
            }
            int i45 = i42 + 1;
            int iCharAt7 = stringInfo.charAt(i42);
            if (iCharAt7 >= 55296) {
                int i46 = iCharAt7 & 8191;
                int i47 = 13;
                while (true) {
                    i17 = i45 + 1;
                    cCharAt7 = stringInfo.charAt(i45);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt7 & 8191) << i47;
                    i47 += 13;
                    i45 = i17;
                }
                iCharAt7 = i46 | (cCharAt7 << i47);
                i45 = i17;
            }
            int i48 = i45 + 1;
            int iCharAt8 = stringInfo.charAt(i45);
            if (iCharAt8 >= 55296) {
                int i49 = iCharAt8 & 8191;
                int i50 = 13;
                while (true) {
                    i16 = i48 + 1;
                    cCharAt6 = stringInfo.charAt(i48);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt6 & 8191) << i50;
                    i50 += 13;
                    i48 = i16;
                }
                iCharAt8 = i49 | (cCharAt6 << i50);
                i48 = i16;
            }
            int i51 = i48 + 1;
            iCharAt = stringInfo.charAt(i48);
            if (iCharAt >= 55296) {
                int i52 = iCharAt & 8191;
                int i53 = 13;
                while (true) {
                    i15 = i51 + 1;
                    cCharAt5 = stringInfo.charAt(i51);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt5 & 8191) << i53;
                    i53 += 13;
                    i51 = i15;
                }
                iCharAt = i52 | (cCharAt5 << i53);
                i51 = i15;
            }
            int i54 = i51 + 1;
            iCharAt2 = stringInfo.charAt(i51);
            if (iCharAt2 >= 55296) {
                int i55 = iCharAt2 & 8191;
                int i56 = 13;
                while (true) {
                    i14 = i54 + 1;
                    cCharAt4 = stringInfo.charAt(i54);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt4 & 8191) << i56;
                    i56 += 13;
                    i54 = i14;
                }
                iCharAt2 = i55 | (cCharAt4 << i56);
                i54 = i14;
            }
            int i57 = i54 + 1;
            int iCharAt9 = stringInfo.charAt(i54);
            if (iCharAt9 >= 55296) {
                int i58 = iCharAt9 & 8191;
                int i59 = 13;
                while (true) {
                    i13 = i57 + 1;
                    cCharAt3 = stringInfo.charAt(i57);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt3 & 8191) << i59;
                    i59 += 13;
                    i57 = i13;
                }
                iCharAt9 = i58 | (cCharAt3 << i59);
                i57 = i13;
            }
            int i60 = i57 + 1;
            int iCharAt10 = stringInfo.charAt(i57);
            if (iCharAt10 >= 55296) {
                int i61 = iCharAt10 & 8191;
                int i62 = 13;
                while (true) {
                    i12 = i60 + 1;
                    cCharAt2 = stringInfo.charAt(i60);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt2 & 8191) << i62;
                    i62 += 13;
                    i60 = i12;
                }
                iCharAt10 = i61 | (cCharAt2 << i62);
                i60 = i12;
            }
            int i63 = i60 + 1;
            iCharAt3 = stringInfo.charAt(i60);
            if (iCharAt3 >= 55296) {
                int i64 = iCharAt3 & 8191;
                int i65 = i63;
                int i66 = 13;
                while (true) {
                    i11 = i65 + 1;
                    cCharAt = stringInfo.charAt(i65);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i64 |= (cCharAt & 8191) << i66;
                    i66 += 13;
                    i65 = i11;
                }
                iCharAt3 = i64 | (cCharAt << i66);
                i63 = i11;
            }
            int[] iArr2 = new int[iCharAt3 + iCharAt9 + iCharAt10];
            i8 = (iCharAt6 * 2) + iCharAt7;
            i9 = iCharAt6;
            i39 = i63;
            int i67 = iCharAt9;
            iArr = iArr2;
            i35 = iCharAt8;
            i10 = i67;
        }
        Unsafe unsafe = UNSAFE;
        Object[] objects = rawMessageInfo.getObjects();
        Class<?> cls = rawMessageInfo.getDefaultInstance().getClass();
        int[] iArr3 = new int[iCharAt2 * 3];
        Object[] objArr = new Object[iCharAt2 * 2];
        int i68 = iCharAt3 + i10;
        int i69 = iCharAt3;
        int i70 = i68;
        int i71 = 0;
        int i72 = 0;
        while (i39 < length) {
            int i73 = i39 + 1;
            int iCharAt11 = stringInfo.charAt(i39);
            int i74 = length;
            if (iCharAt11 >= 55296) {
                int i75 = iCharAt11 & 8191;
                int i76 = i73;
                int i77 = 13;
                while (true) {
                    i33 = i76 + 1;
                    cCharAt12 = stringInfo.charAt(i76);
                    i19 = iCharAt3;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i75 |= (cCharAt12 & 8191) << i77;
                    i77 += 13;
                    i76 = i33;
                    iCharAt3 = i19;
                }
                iCharAt11 = i75 | (cCharAt12 << i77);
                i20 = i33;
            } else {
                i19 = iCharAt3;
                i20 = i73;
            }
            int i78 = i20 + 1;
            int iCharAt12 = stringInfo.charAt(i20);
            if (iCharAt12 >= 55296) {
                int i79 = iCharAt12 & 8191;
                int i80 = i78;
                int i81 = 13;
                while (true) {
                    i32 = i80 + 1;
                    cCharAt11 = stringInfo.charAt(i80);
                    z6 = z7;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i79 |= (cCharAt11 & 8191) << i81;
                    i81 += 13;
                    i80 = i32;
                    z7 = z6;
                }
                iCharAt12 = i79 | (cCharAt11 << i81);
                i21 = i32;
            } else {
                z6 = z7;
                i21 = i78;
            }
            int i82 = iCharAt12 & 255;
            int i83 = iCharAt;
            if ((iCharAt12 & 1024) != 0) {
                iArr[i71] = i72;
                i71++;
            }
            int i84 = i71;
            if (i82 >= 51) {
                int i85 = i21 + 1;
                int iCharAt13 = stringInfo.charAt(i21);
                char c7 = 55296;
                if (iCharAt13 >= 55296) {
                    int i86 = iCharAt13 & 8191;
                    int i87 = 13;
                    while (true) {
                        i31 = i85 + 1;
                        cCharAt10 = stringInfo.charAt(i85);
                        if (cCharAt10 < c7) {
                            break;
                        }
                        i86 |= (cCharAt10 & 8191) << i87;
                        i87 += 13;
                        i85 = i31;
                        c7 = 55296;
                    }
                    iCharAt13 = i86 | (cCharAt10 << i87);
                    i85 = i31;
                }
                int i88 = i82 - 51;
                int i89 = i85;
                if (i88 == 9 || i88 == 17) {
                    i28 = i8 + 1;
                    objArr[((i72 / 3) * 2) + 1] = objects[i8];
                } else {
                    if (i88 == 12 && (iCharAt4 & 1) == 1) {
                        i28 = i8 + 1;
                        objArr[((i72 / 3) * 2) + 1] = objects[i8];
                    }
                    i29 = iCharAt13 * 2;
                    obj = objects[i29];
                    if (obj instanceof java.lang.reflect.Field) {
                        fieldReflectField2 = (java.lang.reflect.Field) obj;
                    } else {
                        fieldReflectField2 = reflectField(cls, (String) obj);
                        objects[i29] = fieldReflectField2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldReflectField2);
                    i30 = i29 + 1;
                    obj2 = objects[i30];
                    if (obj2 instanceof java.lang.reflect.Field) {
                        fieldReflectField3 = (java.lang.reflect.Field) obj2;
                    } else {
                        fieldReflectField3 = reflectField(cls, (String) obj2);
                        objects[i30] = fieldReflectField3;
                    }
                    i22 = i35;
                    iCharAt4 = iCharAt4;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField3);
                    i24 = iObjectFieldOffset3;
                    i25 = i8;
                    i39 = i89;
                    i23 = 0;
                    cls = cls;
                }
                i8 = i28;
                i29 = iCharAt13 * 2;
                obj = objects[i29];
                if (obj instanceof java.lang.reflect.Field) {
                    fieldReflectField2 = (java.lang.reflect.Field) obj;
                } else {
                    fieldReflectField2 = reflectField(cls, (String) obj);
                    objects[i29] = fieldReflectField2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldReflectField2);
                i30 = i29 + 1;
                obj2 = objects[i30];
                if (obj2 instanceof java.lang.reflect.Field) {
                    fieldReflectField3 = (java.lang.reflect.Field) obj2;
                } else {
                    fieldReflectField3 = reflectField(cls, (String) obj2);
                    objects[i30] = fieldReflectField3;
                }
                i22 = i35;
                iCharAt4 = iCharAt4;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField3);
                i24 = iObjectFieldOffset4;
                i25 = i8;
                i39 = i89;
                i23 = 0;
                cls = cls;
            } else {
                int i90 = i8 + 1;
                java.lang.reflect.Field fieldReflectField4 = reflectField(cls, (String) objects[i8]);
                if (i82 == 9 || i82 == 17) {
                    i22 = i35;
                    objArr[((i72 / 3) * 2) + 1] = fieldReflectField4.getType();
                } else {
                    if (i82 == 27 || i82 == 49) {
                        i22 = i35;
                        i27 = i8 + 2;
                        objArr[((i72 / 3) * 2) + 1] = objects[i90];
                    } else if (i82 == 12 || i82 == 30 || i82 == 44) {
                        i22 = i35;
                        if ((iCharAt4 & 1) == 1) {
                            i27 = i8 + 2;
                            objArr[((i72 / 3) * 2) + 1] = objects[i90];
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
                        if ((iCharAt4 & 1) == 1 || i82 > 17) {
                            iObjectFieldOffset2 = 0;
                            i23 = 0;
                        } else {
                            int i91 = i21 + 1;
                            int iCharAt14 = stringInfo.charAt(i21);
                            if (iCharAt14 >= 55296) {
                                int i92 = iCharAt14 & 8191;
                                int i93 = 13;
                                while (true) {
                                    i26 = i91 + 1;
                                    cCharAt9 = stringInfo.charAt(i91);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i92 |= (cCharAt9 & 8191) << i93;
                                    i93 += 13;
                                    i91 = i26;
                                }
                                iCharAt14 = i92 | (cCharAt9 << i93);
                                i91 = i26;
                            }
                            int i94 = (i9 * 2) + (iCharAt14 / 32);
                            Object obj3 = objects[i94];
                            if (obj3 instanceof java.lang.reflect.Field) {
                                fieldReflectField = (java.lang.reflect.Field) obj3;
                            } else {
                                fieldReflectField = reflectField(cls, (String) obj3);
                                objects[i94] = fieldReflectField;
                            }
                            i21 = i91;
                            i23 = iCharAt14 % 32;
                            iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldReflectField);
                        }
                        if (i82 >= 18 && i82 <= 49) {
                            iArr[i70] = iObjectFieldOffset;
                            i70++;
                        }
                        i39 = i21;
                        int i95 = i90;
                        i24 = iObjectFieldOffset;
                        i25 = i95;
                    } else if (i82 == 50) {
                        int i96 = i69 + 1;
                        iArr[i69] = i72;
                        int i97 = (i72 / 3) * 2;
                        int i98 = i8 + 2;
                        objArr[i97] = objects[i90];
                        if ((iCharAt12 & 2048) != 0) {
                            i90 = i8 + 3;
                            objArr[i97 + 1] = objects[i98];
                            i22 = i35;
                            i69 = i96;
                        } else {
                            i69 = i96;
                            i90 = i98;
                            i22 = i35;
                        }
                    } else {
                        i22 = i35;
                    }
                    i90 = i27;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
                    if ((iCharAt4 & 1) == 1) {
                        iObjectFieldOffset2 = 0;
                        i23 = 0;
                    } else {
                        iObjectFieldOffset2 = 0;
                        i23 = 0;
                    }
                    if (i82 >= 18) {
                        iArr[i70] = iObjectFieldOffset;
                        i70++;
                    }
                    i39 = i21;
                    int i99 = i90;
                    i24 = iObjectFieldOffset;
                    i25 = i99;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldReflectField4);
                if ((iCharAt4 & 1) == 1) {
                    iObjectFieldOffset2 = 0;
                    i23 = 0;
                } else {
                    iObjectFieldOffset2 = 0;
                    i23 = 0;
                }
                if (i82 >= 18) {
                    iArr[i70] = iObjectFieldOffset;
                    i70++;
                }
                i39 = i21;
                int i910 = i90;
                i24 = iObjectFieldOffset;
                i25 = i910;
            }
            int i100 = i72 + 1;
            iArr3[i72] = iCharAt11;
            int i101 = i72 + 2;
            iArr3[i100] = ((iCharAt12 & 256) != 0 ? 268435456 : 0) | ((iCharAt12 & 512) != 0 ? 536870912 : 0) | (i82 << 20) | i24;
            i72 += 3;
            iArr3[i101] = (i23 << 20) | iObjectFieldOffset2;
            i8 = i25;
            cls = cls;
            iArr3 = iArr3;
            iCharAt4 = iCharAt4;
            iCharAt = i83;
            length = i74;
            i35 = i22;
            iCharAt3 = i19;
            z7 = z6;
            i71 = i84;
        }
        return new MessageSchema<>(iArr3, objArr, i35, iCharAt, rawMessageInfo.getDefaultInstance(), z7, false, iArr, iCharAt3, i68, newInstanceSchema, listFieldSchema, unknownFieldSchema, extensionSchema, mapFieldSchema);
    }

    private int numberAt(int i7) {
        return this.buffer[i7];
    }

    private static long offset(int i7) {
        return i7 & OFFSET_MASK;
    }

    private static <T> boolean oneofBooleanAt(T t6, long j7) {
        return ((Boolean) UnsafeUtil.getObject(t6, j7)).booleanValue();
    }

    private static <T> double oneofDoubleAt(T t6, long j7) {
        return ((Double) UnsafeUtil.getObject(t6, j7)).doubleValue();
    }

    private static <T> float oneofFloatAt(T t6, long j7) {
        return ((Float) UnsafeUtil.getObject(t6, j7)).floatValue();
    }

    private static <T> int oneofIntAt(T t6, long j7) {
        return ((Integer) UnsafeUtil.getObject(t6, j7)).intValue();
    }

    private static <T> long oneofLongAt(T t6, long j7) {
        return ((Long) UnsafeUtil.getObject(t6, j7)).longValue();
    }

    private <K, V> int parseMapField(T t6, byte[] bArr, int i7, int i8, int i9, long j7, ArrayDecoders.Registers registers) throws IOException {
        Unsafe unsafe = UNSAFE;
        Object mapFieldDefaultEntry = getMapFieldDefaultEntry(i9);
        Object object = unsafe.getObject(t6, j7);
        if (this.mapFieldSchema.isImmutable(object)) {
            Object objNewMapField = this.mapFieldSchema.newMapField(mapFieldDefaultEntry);
            this.mapFieldSchema.mergeFrom(objNewMapField, object);
            unsafe.putObject(t6, j7, objNewMapField);
            object = objNewMapField;
        }
        return decodeMapEntry(bArr, i7, i8, this.mapFieldSchema.forMapMetadata(mapFieldDefaultEntry), this.mapFieldSchema.forMutableMapData(object), registers);
    }

    private int parseOneofField(T t6, byte[] bArr, int i7, int i8, int i9, int i10, int i11, int i12, int i13, long j7, int i14, ArrayDecoders.Registers registers) throws IOException {
        Unsafe unsafe = UNSAFE;
        long j8 = this.buffer[i14 + 2] & OFFSET_MASK;
        switch (i13) {
            case 51:
                if (i11 != 1) {
                    return i7;
                }
                unsafe.putObject(t6, j7, Double.valueOf(ArrayDecoders.decodeDouble(bArr, i7)));
                int i15 = i7 + 8;
                unsafe.putInt(t6, j8, i10);
                return i15;
            case 52:
                if (i11 != 5) {
                    return i7;
                }
                unsafe.putObject(t6, j7, Float.valueOf(ArrayDecoders.decodeFloat(bArr, i7)));
                int i16 = i7 + 4;
                unsafe.putInt(t6, j8, i10);
                return i16;
            case 53:
            case 54:
                if (i11 != 0) {
                    return i7;
                }
                int iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i7, registers);
                unsafe.putObject(t6, j7, Long.valueOf(registers.long1));
                unsafe.putInt(t6, j8, i10);
                return iDecodeVarint64;
            case 55:
            case 62:
                if (i11 != 0) {
                    return i7;
                }
                int iDecodeVarint32 = ArrayDecoders.decodeVarint32(bArr, i7, registers);
                unsafe.putObject(t6, j7, Integer.valueOf(registers.int1));
                unsafe.putInt(t6, j8, i10);
                return iDecodeVarint32;
            case 56:
            case 65:
                if (i11 != 1) {
                    return i7;
                }
                unsafe.putObject(t6, j7, Long.valueOf(ArrayDecoders.decodeFixed64(bArr, i7)));
                int i17 = i7 + 8;
                unsafe.putInt(t6, j8, i10);
                return i17;
            case 57:
            case 64:
                if (i11 != 5) {
                    return i7;
                }
                unsafe.putObject(t6, j7, Integer.valueOf(ArrayDecoders.decodeFixed32(bArr, i7)));
                int i18 = i7 + 4;
                unsafe.putInt(t6, j8, i10);
                return i18;
            case 58:
                if (i11 != 0) {
                    return i7;
                }
                int iDecodeVarint65 = ArrayDecoders.decodeVarint64(bArr, i7, registers);
                unsafe.putObject(t6, j7, Boolean.valueOf(registers.long1 != 0));
                unsafe.putInt(t6, j8, i10);
                return iDecodeVarint65;
            case 59:
                if (i11 != 2) {
                    return i7;
                }
                int iDecodeVarint33 = ArrayDecoders.decodeVarint32(bArr, i7, registers);
                int i19 = registers.int1;
                if (i19 == 0) {
                    unsafe.putObject(t6, j7, "");
                } else {
                    if ((i12 & 536870912) != 0 && !Utf8.isValidUtf8(bArr, iDecodeVarint33, iDecodeVarint33 + i19)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putObject(t6, j7, new String(bArr, iDecodeVarint33, i19, Internal.UTF_8));
                    iDecodeVarint33 += i19;
                }
                unsafe.putInt(t6, j8, i10);
                return iDecodeVarint33;
            case 60:
                if (i11 != 2) {
                    return i7;
                }
                int iDecodeMessageField = ArrayDecoders.decodeMessageField(getMessageFieldSchema(i14), bArr, i7, i8, registers);
                Object object = unsafe.getInt(t6, j8) == i10 ? unsafe.getObject(t6, j7) : null;
                if (object == null) {
                    unsafe.putObject(t6, j7, registers.object1);
                } else {
                    unsafe.putObject(t6, j7, Internal.mergeMessage(object, registers.object1));
                }
                unsafe.putInt(t6, j8, i10);
                return iDecodeMessageField;
            case 61:
                if (i11 != 2) {
                    return i7;
                }
                int iDecodeBytes = ArrayDecoders.decodeBytes(bArr, i7, registers);
                unsafe.putObject(t6, j7, registers.object1);
                unsafe.putInt(t6, j8, i10);
                return iDecodeBytes;
            case 63:
                if (i11 != 0) {
                    return i7;
                }
                int iDecodeVarint34 = ArrayDecoders.decodeVarint32(bArr, i7, registers);
                int i20 = registers.int1;
                Internal.EnumVerifier enumFieldVerifier = getEnumFieldVerifier(i14);
                if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i20)) {
                    unsafe.putObject(t6, j7, Integer.valueOf(i20));
                    unsafe.putInt(t6, j8, i10);
                } else {
                    getMutableUnknownFields(t6).storeField(i9, Long.valueOf(i20));
                }
                return iDecodeVarint34;
            case 66:
                if (i11 != 0) {
                    return i7;
                }
                int iDecodeVarint35 = ArrayDecoders.decodeVarint32(bArr, i7, registers);
                unsafe.putObject(t6, j7, Integer.valueOf(CodedInputStream.decodeZigZag32(registers.int1)));
                unsafe.putInt(t6, j8, i10);
                return iDecodeVarint35;
            case 67:
                if (i11 != 0) {
                    return i7;
                }
                int iDecodeVarint66 = ArrayDecoders.decodeVarint64(bArr, i7, registers);
                unsafe.putObject(t6, j7, Long.valueOf(CodedInputStream.decodeZigZag64(registers.long1)));
                unsafe.putInt(t6, j8, i10);
                return iDecodeVarint66;
            case 68:
                if (i11 != 3) {
                    return i7;
                }
                int iDecodeGroupField = ArrayDecoders.decodeGroupField(getMessageFieldSchema(i14), bArr, i7, i8, (i9 & (-8)) | 4, registers);
                Object object2 = unsafe.getInt(t6, j8) == i10 ? unsafe.getObject(t6, j7) : null;
                if (object2 == null) {
                    unsafe.putObject(t6, j7, registers.object1);
                } else {
                    unsafe.putObject(t6, j7, Internal.mergeMessage(object2, registers.object1));
                }
                unsafe.putInt(t6, j8, i10);
                return iDecodeGroupField;
            default:
                return i7;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x023e, code lost:
    
        if (r0 != r15) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01dd, code lost:
    
        if (r0 != r15) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01f3, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x021f, code lost:
    
        if (r0 != r15) goto L91;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:18:0x005d. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int parseProto3Message(T r28, byte[] r29, int r30, int r31, androidx.datastore.preferences.protobuf.ArrayDecoders.Registers r32) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.MessageSchema.parseProto3Message(java.lang.Object, byte[], int, int, androidx.datastore.preferences.protobuf.ArrayDecoders$Registers):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int parseRepeatedField(T t6, byte[] bArr, int i7, int i8, int i9, int i10, int i11, int i12, long j7, int i13, long j8, ArrayDecoders.Registers registers) throws IOException {
        int iDecodeVarint32List;
        Unsafe unsafe = UNSAFE;
        Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe.getObject(t6, j8);
        if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
            int size = protobufListMutableCopyWithCapacity2.size();
            protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            unsafe.putObject(t6, j8, protobufListMutableCopyWithCapacity2);
        }
        switch (i13) {
            case 18:
            case 35:
                if (i11 == 2) {
                    return ArrayDecoders.decodePackedDoubleList(bArr, i7, protobufListMutableCopyWithCapacity2, registers);
                }
                return i11 == 1 ? ArrayDecoders.decodeDoubleList(i9, bArr, i7, i8, protobufListMutableCopyWithCapacity2, registers) : i7;
            case 19:
            case 36:
                if (i11 == 2) {
                    return ArrayDecoders.decodePackedFloatList(bArr, i7, protobufListMutableCopyWithCapacity2, registers);
                }
                return i11 == 5 ? ArrayDecoders.decodeFloatList(i9, bArr, i7, i8, protobufListMutableCopyWithCapacity2, registers) : i7;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i11 == 2) {
                    return ArrayDecoders.decodePackedVarint64List(bArr, i7, protobufListMutableCopyWithCapacity2, registers);
                }
                return i11 == 0 ? ArrayDecoders.decodeVarint64List(i9, bArr, i7, i8, protobufListMutableCopyWithCapacity2, registers) : i7;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i11 == 2) {
                    return ArrayDecoders.decodePackedVarint32List(bArr, i7, protobufListMutableCopyWithCapacity2, registers);
                }
                return i11 == 0 ? ArrayDecoders.decodeVarint32List(i9, bArr, i7, i8, protobufListMutableCopyWithCapacity2, registers) : i7;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i11 == 2) {
                    return ArrayDecoders.decodePackedFixed64List(bArr, i7, protobufListMutableCopyWithCapacity2, registers);
                }
                return i11 == 1 ? ArrayDecoders.decodeFixed64List(i9, bArr, i7, i8, protobufListMutableCopyWithCapacity2, registers) : i7;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i11 == 2) {
                    return ArrayDecoders.decodePackedFixed32List(bArr, i7, protobufListMutableCopyWithCapacity2, registers);
                }
                return i11 == 5 ? ArrayDecoders.decodeFixed32List(i9, bArr, i7, i8, protobufListMutableCopyWithCapacity2, registers) : i7;
            case 25:
            case 42:
                if (i11 == 2) {
                    return ArrayDecoders.decodePackedBoolList(bArr, i7, protobufListMutableCopyWithCapacity2, registers);
                }
                return i11 == 0 ? ArrayDecoders.decodeBoolList(i9, bArr, i7, i8, protobufListMutableCopyWithCapacity2, registers) : i7;
            case 26:
                if (i11 == 2) {
                    return (j7 & 536870912) == 0 ? ArrayDecoders.decodeStringList(i9, bArr, i7, i8, protobufListMutableCopyWithCapacity2, registers) : ArrayDecoders.decodeStringListRequireUtf8(i9, bArr, i7, i8, protobufListMutableCopyWithCapacity2, registers);
                }
                return i7;
            case 27:
                return i11 == 2 ? ArrayDecoders.decodeMessageList(getMessageFieldSchema(i12), i9, bArr, i7, i8, protobufListMutableCopyWithCapacity2, registers) : i7;
            case 28:
                return i11 == 2 ? ArrayDecoders.decodeBytesList(i9, bArr, i7, i8, protobufListMutableCopyWithCapacity2, registers) : i7;
            case 30:
            case 44:
                if (i11 == 2) {
                    iDecodeVarint32List = ArrayDecoders.decodePackedVarint32List(bArr, i7, protobufListMutableCopyWithCapacity2, registers);
                } else {
                    if (i11 != 0) {
                        return i7;
                    }
                    iDecodeVarint32List = ArrayDecoders.decodeVarint32List(i9, bArr, i7, i8, protobufListMutableCopyWithCapacity2, registers);
                }
                GeneratedMessageLite generatedMessageLite = (GeneratedMessageLite) t6;
                UnknownFieldSetLite unknownFieldSetLite = generatedMessageLite.unknownFields;
                if (unknownFieldSetLite == UnknownFieldSetLite.getDefaultInstance()) {
                    unknownFieldSetLite = null;
                }
                UnknownFieldSetLite unknownFieldSetLite2 = (UnknownFieldSetLite) SchemaUtil.filterUnknownEnumList(i10, (List<Integer>) protobufListMutableCopyWithCapacity2, getEnumFieldVerifier(i12), unknownFieldSetLite, (UnknownFieldSchema<UT, UnknownFieldSetLite>) this.unknownFieldSchema);
                if (unknownFieldSetLite2 != null) {
                    generatedMessageLite.unknownFields = unknownFieldSetLite2;
                }
                return iDecodeVarint32List;
            case 33:
            case 47:
                if (i11 == 2) {
                    return ArrayDecoders.decodePackedSInt32List(bArr, i7, protobufListMutableCopyWithCapacity2, registers);
                }
                return i11 == 0 ? ArrayDecoders.decodeSInt32List(i9, bArr, i7, i8, protobufListMutableCopyWithCapacity2, registers) : i7;
            case 34:
            case 48:
                if (i11 == 2) {
                    return ArrayDecoders.decodePackedSInt64List(bArr, i7, protobufListMutableCopyWithCapacity2, registers);
                }
                return i11 == 0 ? ArrayDecoders.decodeSInt64List(i9, bArr, i7, i8, protobufListMutableCopyWithCapacity2, registers) : i7;
            case 49:
                return i11 == 3 ? ArrayDecoders.decodeGroupList(getMessageFieldSchema(i12), i9, bArr, i7, i8, protobufListMutableCopyWithCapacity2, registers) : i7;
            default:
                return i7;
        }
    }

    private int positionForFieldNumber(int i7) {
        if (i7 < this.minFieldNumber || i7 > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i7, 0);
    }

    private int presenceMaskAndOffsetAt(int i7) {
        return this.buffer[i7 + 2];
    }

    private <E> void readGroupList(Object obj, long j7, Reader reader, Schema<E> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        reader.readGroupList(this.listFieldSchema.mutableListAt(obj, j7), schema, extensionRegistryLite);
    }

    private <E> void readMessageList(Object obj, int i7, Reader reader, Schema<E> schema, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        reader.readMessageList(this.listFieldSchema.mutableListAt(obj, offset(i7)), schema, extensionRegistryLite);
    }

    private void readString(Object obj, int i7, Reader reader) throws IOException {
        if (isEnforceUtf8(i7)) {
            UnsafeUtil.putObject(obj, offset(i7), reader.readStringRequireUtf8());
        } else if (this.lite) {
            UnsafeUtil.putObject(obj, offset(i7), reader.readString());
        } else {
            UnsafeUtil.putObject(obj, offset(i7), reader.readBytes());
        }
    }

    private void readStringList(Object obj, int i7, Reader reader) throws IOException {
        if (isEnforceUtf8(i7)) {
            reader.readStringListRequireUtf8(this.listFieldSchema.mutableListAt(obj, offset(i7)));
        } else {
            reader.readStringList(this.listFieldSchema.mutableListAt(obj, offset(i7)));
        }
    }

    private static java.lang.reflect.Field reflectField(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            java.lang.reflect.Field[] declaredFields = cls.getDeclaredFields();
            for (java.lang.reflect.Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private void setFieldPresent(T t6, int i7) {
        if (this.proto3) {
            return;
        }
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i7);
        long j7 = iPresenceMaskAndOffsetAt & OFFSET_MASK;
        UnsafeUtil.putInt(t6, j7, UnsafeUtil.getInt(t6, j7) | (1 << (iPresenceMaskAndOffsetAt >>> 20)));
    }

    private void setOneofPresent(T t6, int i7, int i8) {
        UnsafeUtil.putInt(t6, presenceMaskAndOffsetAt(i8) & OFFSET_MASK, i7);
    }

    private int slowPositionForFieldNumber(int i7, int i8) {
        int length = (this.buffer.length / 3) - 1;
        while (i8 <= length) {
            int i9 = (length + i8) >>> 1;
            int i10 = i9 * 3;
            int iNumberAt = numberAt(i10);
            if (i7 == iNumberAt) {
                return i10;
            }
            if (i7 < iNumberAt) {
                length = i9 - 1;
            } else {
                i8 = i9 + 1;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0081  */
    /* JADX WARN: Code duplicated, block: B:20:0x0084  */
    /* JADX WARN: Code duplicated, block: B:23:0x008b  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    private static void storeFieldData(FieldInfo fieldInfo, int[] iArr, int i7, boolean z6, Object[] objArr) {
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int iId;
        int iNumberOfTrailingZeros;
        int i8;
        int i9;
        int i10;
        Class<?> messageFieldClass;
        int i11;
        OneofInfo oneof = fieldInfo.getOneof();
        if (oneof == null) {
            FieldType type = fieldInfo.getType();
            iObjectFieldOffset = (int) UnsafeUtil.objectFieldOffset(fieldInfo.getField());
            int iId2 = type.id();
            if (!z6 && !type.isList() && !type.isMap()) {
                int iObjectFieldOffset3 = (int) UnsafeUtil.objectFieldOffset(fieldInfo.getPresenceField());
                iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(fieldInfo.getPresenceMask());
                iId = iId2;
                i8 = iObjectFieldOffset;
                i9 = iObjectFieldOffset3;
            } else if (fieldInfo.getCachedSizeField() == null) {
                iNumberOfTrailingZeros = 0;
                iId = iId2;
                i8 = iObjectFieldOffset;
                i9 = 0;
            } else {
                iObjectFieldOffset2 = (int) UnsafeUtil.objectFieldOffset(fieldInfo.getCachedSizeField());
                iId = iId2;
            }
            iArr[i7] = fieldInfo.getFieldNumber();
            int i12 = i7 + 1;
            if (fieldInfo.isEnforceUtf8()) {
                i10 = 536870912;
            } else {
                i10 = 0;
            }
            iArr[i12] = (iId << 20) | (fieldInfo.isRequired() ? 268435456 : 0) | i10 | i8;
            iArr[i7 + 2] = (iNumberOfTrailingZeros << 20) | i9;
            messageFieldClass = fieldInfo.getMessageFieldClass();
            if (fieldInfo.getMapDefaultEntry() != null) {
                if (messageFieldClass != null) {
                    objArr[((i7 / 3) * 2) + 1] = messageFieldClass;
                    return;
                } else {
                    if (fieldInfo.getEnumVerifier() != null) {
                        objArr[((i7 / 3) * 2) + 1] = fieldInfo.getEnumVerifier();
                        return;
                    }
                    return;
                }
            }
            i11 = (i7 / 3) * 2;
            objArr[i11] = fieldInfo.getMapDefaultEntry();
            if (messageFieldClass != null) {
                objArr[i11 + 1] = messageFieldClass;
            } else if (fieldInfo.getEnumVerifier() != null) {
                objArr[i11 + 1] = fieldInfo.getEnumVerifier();
            }
        }
        iId = fieldInfo.getType().id() + 51;
        iObjectFieldOffset = (int) UnsafeUtil.objectFieldOffset(oneof.getValueField());
        iObjectFieldOffset2 = (int) UnsafeUtil.objectFieldOffset(oneof.getCaseField());
        i8 = iObjectFieldOffset;
        i9 = iObjectFieldOffset2;
        iNumberOfTrailingZeros = 0;
        iArr[i7] = fieldInfo.getFieldNumber();
        int i13 = i7 + 1;
        if (fieldInfo.isEnforceUtf8()) {
            i10 = 536870912;
        } else {
            i10 = 0;
        }
        iArr[i13] = (iId << 20) | (fieldInfo.isRequired() ? 268435456 : 0) | i10 | i8;
        iArr[i7 + 2] = (iNumberOfTrailingZeros << 20) | i9;
        messageFieldClass = fieldInfo.getMessageFieldClass();
        if (fieldInfo.getMapDefaultEntry() != null) {
            if (messageFieldClass != null) {
                objArr[((i7 / 3) * 2) + 1] = messageFieldClass;
                return;
            } else {
                if (fieldInfo.getEnumVerifier() != null) {
                    objArr[((i7 / 3) * 2) + 1] = fieldInfo.getEnumVerifier();
                    return;
                }
                return;
            }
        }
        i11 = (i7 / 3) * 2;
        objArr[i11] = fieldInfo.getMapDefaultEntry();
        if (messageFieldClass != null) {
            objArr[i11 + 1] = messageFieldClass;
        } else if (fieldInfo.getEnumVerifier() != null) {
            objArr[i11 + 1] = fieldInfo.getEnumVerifier();
        }
    }

    private static int type(int i7) {
        return (i7 & FIELD_TYPE_MASK) >>> 20;
    }

    private int typeAndOffsetAt(int i7) {
        return this.buffer[i7 + 1];
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void writeFieldsInAscendingOrderProto2(T t6, Writer writer) throws IOException {
        Iterator it;
        Map.Entry<?, ?> entry;
        Map.Entry<?, ?> entry2;
        int i7;
        if (this.hasExtensions) {
            FieldSet<T> extensions = this.extensionSchema.getExtensions(t6);
            if (extensions.isEmpty()) {
                it = null;
                entry = null;
            } else {
                it = extensions.iterator();
                entry = (Map.Entry) it.next();
            }
        } else {
            it = null;
            entry = null;
        }
        int length = this.buffer.length;
        Unsafe unsafe = UNSAFE;
        int i8 = -1;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i9);
            int iNumberAt = numberAt(i9);
            int iType = type(iTypeAndOffsetAt);
            if (this.proto3 || iType > 17) {
                entry2 = entry;
                i7 = 0;
            } else {
                int i11 = this.buffer[i9 + 2];
                int i12 = i11 & OFFSET_MASK;
                Map.Entry<?, ?> entry3 = entry;
                if (i12 != i8) {
                    i10 = unsafe.getInt(t6, i12);
                    i8 = i12;
                }
                i7 = 1 << (i11 >>> 20);
                entry2 = entry3;
            }
            while (entry2 != null && this.extensionSchema.extensionNumber(entry2) <= iNumberAt) {
                this.extensionSchema.serializeExtension(writer, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            Map.Entry<?, ?> entry4 = entry2;
            int i13 = length;
            long jOffset = offset(iTypeAndOffsetAt);
            switch (iType) {
                case 0:
                    if ((i7 & i10) != 0) {
                        writer.writeDouble(iNumberAt, doubleAt(t6, jOffset));
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 1:
                    if ((i7 & i10) != 0) {
                        writer.writeFloat(iNumberAt, floatAt(t6, jOffset));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 2:
                    if ((i7 & i10) != 0) {
                        writer.writeInt64(iNumberAt, unsafe.getLong(t6, jOffset));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 3:
                    if ((i7 & i10) != 0) {
                        writer.writeUInt64(iNumberAt, unsafe.getLong(t6, jOffset));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 4:
                    if ((i7 & i10) != 0) {
                        writer.writeInt32(iNumberAt, unsafe.getInt(t6, jOffset));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 5:
                    if ((i7 & i10) != 0) {
                        writer.writeFixed64(iNumberAt, unsafe.getLong(t6, jOffset));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 6:
                    if ((i7 & i10) != 0) {
                        writer.writeFixed32(iNumberAt, unsafe.getInt(t6, jOffset));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 7:
                    if ((i7 & i10) != 0) {
                        writer.writeBool(iNumberAt, booleanAt(t6, jOffset));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 8:
                    if ((i7 & i10) != 0) {
                        writeString(iNumberAt, unsafe.getObject(t6, jOffset), writer);
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 9:
                    if ((i7 & i10) != 0) {
                        writer.writeMessage(iNumberAt, unsafe.getObject(t6, jOffset), getMessageFieldSchema(i9));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 10:
                    if ((i7 & i10) != 0) {
                        writer.writeBytes(iNumberAt, (ByteString) unsafe.getObject(t6, jOffset));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 11:
                    if ((i7 & i10) != 0) {
                        writer.writeUInt32(iNumberAt, unsafe.getInt(t6, jOffset));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 12:
                    if ((i7 & i10) != 0) {
                        writer.writeEnum(iNumberAt, unsafe.getInt(t6, jOffset));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 13:
                    if ((i7 & i10) != 0) {
                        writer.writeSFixed32(iNumberAt, unsafe.getInt(t6, jOffset));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 14:
                    if ((i7 & i10) != 0) {
                        writer.writeSFixed64(iNumberAt, unsafe.getLong(t6, jOffset));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 15:
                    if ((i7 & i10) != 0) {
                        writer.writeSInt32(iNumberAt, unsafe.getInt(t6, jOffset));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 16:
                    if ((i7 & i10) != 0) {
                        writer.writeSInt64(iNumberAt, unsafe.getLong(t6, jOffset));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 17:
                    if ((i7 & i10) != 0) {
                        writer.writeGroup(iNumberAt, unsafe.getObject(t6, jOffset), getMessageFieldSchema(i9));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 18:
                    SchemaUtil.writeDoubleList(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, false);
                    continue;
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 19:
                    SchemaUtil.writeFloatList(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, false);
                    continue;
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 20:
                    SchemaUtil.writeInt64List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, false);
                    continue;
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 21:
                    SchemaUtil.writeUInt64List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, false);
                    continue;
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 22:
                    SchemaUtil.writeInt32List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, false);
                    continue;
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 23:
                    SchemaUtil.writeFixed64List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, false);
                    continue;
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 24:
                    SchemaUtil.writeFixed32List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, false);
                    continue;
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 25:
                    SchemaUtil.writeBoolList(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, false);
                    continue;
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 26:
                    SchemaUtil.writeStringList(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer);
                    break;
                case 27:
                    SchemaUtil.writeMessageList(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, getMessageFieldSchema(i9));
                    break;
                case 28:
                    SchemaUtil.writeBytesList(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer);
                    break;
                case 29:
                    SchemaUtil.writeUInt32List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, false);
                    continue;
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 30:
                    SchemaUtil.writeEnumList(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, false);
                    continue;
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 31:
                    SchemaUtil.writeSFixed32List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, false);
                    continue;
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 32:
                    SchemaUtil.writeSFixed64List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, false);
                    continue;
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 33:
                    SchemaUtil.writeSInt32List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, false);
                    continue;
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 34:
                    SchemaUtil.writeSInt64List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, false);
                    continue;
                    i9 += 3;
                    length = i13;
                    entry = entry4;
                    break;
                case 35:
                    SchemaUtil.writeDoubleList(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, true);
                    break;
                case 36:
                    SchemaUtil.writeFloatList(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, true);
                    break;
                case 37:
                    SchemaUtil.writeInt64List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, true);
                    break;
                case 38:
                    SchemaUtil.writeUInt64List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, true);
                    break;
                case 39:
                    SchemaUtil.writeInt32List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, true);
                    break;
                case 40:
                    SchemaUtil.writeFixed64List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, true);
                    break;
                case 41:
                    SchemaUtil.writeFixed32List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, true);
                    break;
                case 42:
                    SchemaUtil.writeBoolList(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, true);
                    break;
                case 43:
                    SchemaUtil.writeUInt32List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, true);
                    break;
                case 44:
                    SchemaUtil.writeEnumList(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, true);
                    break;
                case 45:
                    SchemaUtil.writeSFixed32List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, true);
                    break;
                case 46:
                    SchemaUtil.writeSFixed64List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, true);
                    break;
                case 47:
                    SchemaUtil.writeSInt32List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, true);
                    break;
                case 48:
                    SchemaUtil.writeSInt64List(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, true);
                    break;
                case 49:
                    SchemaUtil.writeGroupList(numberAt(i9), (List) unsafe.getObject(t6, jOffset), writer, getMessageFieldSchema(i9));
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, unsafe.getObject(t6, jOffset), i9);
                    break;
                case 51:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(t6, jOffset));
                    }
                    break;
                case 52:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(t6, jOffset));
                    }
                    break;
                case 53:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(t6, jOffset));
                    }
                    break;
                case 54:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(t6, jOffset));
                    }
                    break;
                case 55:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(t6, jOffset));
                    }
                    break;
                case 56:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(t6, jOffset));
                    }
                    break;
                case 57:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(t6, jOffset));
                    }
                    break;
                case 58:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(t6, jOffset));
                    }
                    break;
                case 59:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writeString(iNumberAt, unsafe.getObject(t6, jOffset), writer);
                    }
                    break;
                case 60:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeMessage(iNumberAt, unsafe.getObject(t6, jOffset), getMessageFieldSchema(i9));
                    }
                    break;
                case 61:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeBytes(iNumberAt, (ByteString) unsafe.getObject(t6, jOffset));
                    }
                    break;
                case 62:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(t6, jOffset));
                    }
                    break;
                case 63:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(t6, jOffset));
                    }
                    break;
                case 64:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(t6, jOffset));
                    }
                    break;
                case 65:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(t6, jOffset));
                    }
                    break;
                case 66:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(t6, jOffset));
                    }
                    break;
                case 67:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(t6, jOffset));
                    }
                    break;
                case 68:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        writer.writeGroup(iNumberAt, unsafe.getObject(t6, jOffset), getMessageFieldSchema(i9));
                    }
                    break;
            }
            i9 += 3;
            length = i13;
            entry = entry4;
        }
        while (entry != null) {
            this.extensionSchema.serializeExtension(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        writeUnknownInMessageTo(this.unknownFieldSchema, t6, writer);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    private void writeFieldsInAscendingOrderProto3(T t6, Writer writer) throws IOException {
        Iterator it;
        Map.Entry<?, ?> entry;
        if (this.hasExtensions) {
            FieldSet<T> extensions = this.extensionSchema.getExtensions(t6);
            if (extensions.isEmpty()) {
                it = null;
                entry = null;
            } else {
                it = extensions.iterator();
                entry = (Map.Entry) it.next();
            }
        } else {
            it = null;
            entry = null;
        }
        int length = this.buffer.length;
        for (int i7 = 0; i7 < length; i7 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i7);
            int iNumberAt = numberAt(i7);
            while (entry != null && this.extensionSchema.extensionNumber(entry) <= iNumberAt) {
                this.extensionSchema.serializeExtension(writer, entry);
                entry = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeDouble(iNumberAt, doubleAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 1:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeFloat(iNumberAt, floatAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 2:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeInt64(iNumberAt, longAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 3:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeUInt64(iNumberAt, longAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 4:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeInt32(iNumberAt, intAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 5:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeFixed64(iNumberAt, longAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 6:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeFixed32(iNumberAt, intAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 7:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeBool(iNumberAt, booleanAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 8:
                    if (isFieldPresent(t6, i7)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 9:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), getMessageFieldSchema(i7));
                    }
                    break;
                case 10:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 11:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeUInt32(iNumberAt, intAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 12:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeEnum(iNumberAt, intAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 13:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeSFixed32(iNumberAt, intAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 14:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeSFixed64(iNumberAt, longAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 15:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeSInt32(iNumberAt, intAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 16:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeSInt64(iNumberAt, longAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 17:
                    if (isFieldPresent(t6, i7)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), getMessageFieldSchema(i7));
                    }
                    break;
                case 18:
                    SchemaUtil.writeDoubleList(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 19:
                    SchemaUtil.writeFloatList(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 20:
                    SchemaUtil.writeInt64List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 21:
                    SchemaUtil.writeUInt64List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 22:
                    SchemaUtil.writeInt32List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 23:
                    SchemaUtil.writeFixed64List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 24:
                    SchemaUtil.writeFixed32List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 25:
                    SchemaUtil.writeBoolList(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 26:
                    SchemaUtil.writeStringList(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 27:
                    SchemaUtil.writeMessageList(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(i7));
                    break;
                case 28:
                    SchemaUtil.writeBytesList(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 29:
                    SchemaUtil.writeUInt32List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 30:
                    SchemaUtil.writeEnumList(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 31:
                    SchemaUtil.writeSFixed32List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 32:
                    SchemaUtil.writeSFixed64List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 33:
                    SchemaUtil.writeSInt32List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 34:
                    SchemaUtil.writeSInt64List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 35:
                    SchemaUtil.writeDoubleList(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 36:
                    SchemaUtil.writeFloatList(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 37:
                    SchemaUtil.writeInt64List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 38:
                    SchemaUtil.writeUInt64List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 39:
                    SchemaUtil.writeInt32List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 40:
                    SchemaUtil.writeFixed64List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 41:
                    SchemaUtil.writeFixed32List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 42:
                    SchemaUtil.writeBoolList(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 43:
                    SchemaUtil.writeUInt32List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 44:
                    SchemaUtil.writeEnumList(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 45:
                    SchemaUtil.writeSFixed32List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 46:
                    SchemaUtil.writeSFixed64List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 47:
                    SchemaUtil.writeSInt32List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 48:
                    SchemaUtil.writeSInt64List(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 49:
                    SchemaUtil.writeGroupList(numberAt(i7), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(i7));
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), i7);
                    break;
                case 51:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 52:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 53:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 54:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 55:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 56:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 57:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 58:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 59:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 60:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), getMessageFieldSchema(i7));
                    }
                    break;
                case 61:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 62:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 63:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 64:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 65:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 66:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 67:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 68:
                    if (isOneofPresent(t6, iNumberAt, i7)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), getMessageFieldSchema(i7));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.extensionSchema.serializeExtension(writer, entry);
            entry = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        writeUnknownInMessageTo(this.unknownFieldSchema, t6, writer);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void writeFieldsInDescendingOrder(T t6, Writer writer) throws IOException {
        Iterator itDescendingIterator;
        Map.Entry<?, ?> entry;
        writeUnknownInMessageTo(this.unknownFieldSchema, t6, writer);
        if (this.hasExtensions) {
            FieldSet<T> extensions = this.extensionSchema.getExtensions(t6);
            if (extensions.isEmpty()) {
                itDescendingIterator = null;
                entry = null;
            } else {
                itDescendingIterator = extensions.descendingIterator();
                entry = (Map.Entry) itDescendingIterator.next();
            }
        } else {
            itDescendingIterator = null;
            entry = null;
        }
        for (int length = this.buffer.length - 3; length >= 0; length -= 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(length);
            int iNumberAt = numberAt(length);
            while (entry != null && this.extensionSchema.extensionNumber(entry) > iNumberAt) {
                this.extensionSchema.serializeExtension(writer, entry);
                entry = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
            }
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    if (isFieldPresent(t6, length)) {
                        writer.writeDouble(iNumberAt, doubleAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 1:
                    if (isFieldPresent(t6, length)) {
                        writer.writeFloat(iNumberAt, floatAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 2:
                    if (isFieldPresent(t6, length)) {
                        writer.writeInt64(iNumberAt, longAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 3:
                    if (isFieldPresent(t6, length)) {
                        writer.writeUInt64(iNumberAt, longAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 4:
                    if (isFieldPresent(t6, length)) {
                        writer.writeInt32(iNumberAt, intAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 5:
                    if (isFieldPresent(t6, length)) {
                        writer.writeFixed64(iNumberAt, longAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 6:
                    if (isFieldPresent(t6, length)) {
                        writer.writeFixed32(iNumberAt, intAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 7:
                    if (isFieldPresent(t6, length)) {
                        writer.writeBool(iNumberAt, booleanAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 8:
                    if (isFieldPresent(t6, length)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 9:
                    if (isFieldPresent(t6, length)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 10:
                    if (isFieldPresent(t6, length)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 11:
                    if (isFieldPresent(t6, length)) {
                        writer.writeUInt32(iNumberAt, intAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 12:
                    if (isFieldPresent(t6, length)) {
                        writer.writeEnum(iNumberAt, intAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 13:
                    if (isFieldPresent(t6, length)) {
                        writer.writeSFixed32(iNumberAt, intAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 14:
                    if (isFieldPresent(t6, length)) {
                        writer.writeSFixed64(iNumberAt, longAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 15:
                    if (isFieldPresent(t6, length)) {
                        writer.writeSInt32(iNumberAt, intAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 16:
                    if (isFieldPresent(t6, length)) {
                        writer.writeSInt64(iNumberAt, longAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 17:
                    if (isFieldPresent(t6, length)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 18:
                    SchemaUtil.writeDoubleList(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 19:
                    SchemaUtil.writeFloatList(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 20:
                    SchemaUtil.writeInt64List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 21:
                    SchemaUtil.writeUInt64List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 22:
                    SchemaUtil.writeInt32List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 23:
                    SchemaUtil.writeFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 24:
                    SchemaUtil.writeFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 25:
                    SchemaUtil.writeBoolList(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 26:
                    SchemaUtil.writeStringList(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 27:
                    SchemaUtil.writeMessageList(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(length));
                    break;
                case 28:
                    SchemaUtil.writeBytesList(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer);
                    break;
                case 29:
                    SchemaUtil.writeUInt32List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 30:
                    SchemaUtil.writeEnumList(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 31:
                    SchemaUtil.writeSFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 32:
                    SchemaUtil.writeSFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 33:
                    SchemaUtil.writeSInt32List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 34:
                    SchemaUtil.writeSInt64List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, false);
                    break;
                case 35:
                    SchemaUtil.writeDoubleList(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 36:
                    SchemaUtil.writeFloatList(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 37:
                    SchemaUtil.writeInt64List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 38:
                    SchemaUtil.writeUInt64List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 39:
                    SchemaUtil.writeInt32List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 40:
                    SchemaUtil.writeFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 41:
                    SchemaUtil.writeFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 42:
                    SchemaUtil.writeBoolList(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 43:
                    SchemaUtil.writeUInt32List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 44:
                    SchemaUtil.writeEnumList(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 45:
                    SchemaUtil.writeSFixed32List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 46:
                    SchemaUtil.writeSFixed64List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 47:
                    SchemaUtil.writeSInt32List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 48:
                    SchemaUtil.writeSInt64List(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, true);
                    break;
                case 49:
                    SchemaUtil.writeGroupList(numberAt(length), (List) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer, getMessageFieldSchema(length));
                    break;
                case 50:
                    writeMapHelper(writer, iNumberAt, UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), length);
                    break;
                case 51:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeDouble(iNumberAt, oneofDoubleAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 52:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeFloat(iNumberAt, oneofFloatAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 53:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeInt64(iNumberAt, oneofLongAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 54:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeUInt64(iNumberAt, oneofLongAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 55:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeInt32(iNumberAt, oneofIntAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 56:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeFixed64(iNumberAt, oneofLongAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 57:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeFixed32(iNumberAt, oneofIntAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 58:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeBool(iNumberAt, oneofBooleanAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 59:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writeString(iNumberAt, UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), writer);
                    }
                    break;
                case 60:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeMessage(iNumberAt, UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
                case 61:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeBytes(iNumberAt, (ByteString) UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 62:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeUInt32(iNumberAt, oneofIntAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 63:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeEnum(iNumberAt, oneofIntAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 64:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeSFixed32(iNumberAt, oneofIntAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 65:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeSFixed64(iNumberAt, oneofLongAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 66:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeSInt32(iNumberAt, oneofIntAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 67:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeSInt64(iNumberAt, oneofLongAt(t6, offset(iTypeAndOffsetAt)));
                    }
                    break;
                case 68:
                    if (isOneofPresent(t6, iNumberAt, length)) {
                        writer.writeGroup(iNumberAt, UnsafeUtil.getObject(t6, offset(iTypeAndOffsetAt)), getMessageFieldSchema(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.extensionSchema.serializeExtension(writer, entry);
            entry = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
        }
    }

    private <K, V> void writeMapHelper(Writer writer, int i7, Object obj, int i8) throws IOException {
        if (obj != null) {
            writer.writeMap(i7, this.mapFieldSchema.forMapMetadata(getMapFieldDefaultEntry(i8)), this.mapFieldSchema.forMapData(obj));
        }
    }

    private void writeString(int i7, Object obj, Writer writer) throws IOException {
        if (obj instanceof String) {
            writer.writeString(i7, (String) obj);
        } else {
            writer.writeBytes(i7, (ByteString) obj);
        }
    }

    private <UT, UB> void writeUnknownInMessageTo(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t6, Writer writer) throws IOException {
        unknownFieldSchema.writeTo(unknownFieldSchema.getFromMessage(t6), writer);
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public boolean equals(T t6, T t7) {
        int length = this.buffer.length;
        for (int i7 = 0; i7 < length; i7 += 3) {
            if (!equals(t6, t7, i7)) {
                return false;
            }
        }
        if (!this.unknownFieldSchema.getFromMessage(t6).equals(this.unknownFieldSchema.getFromMessage(t7))) {
            return false;
        }
        if (this.hasExtensions) {
            return this.extensionSchema.getExtensions(t6).equals(this.extensionSchema.getExtensions(t7));
        }
        return true;
    }

    int getSchemaSize() {
        return this.buffer.length * 3;
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public int getSerializedSize(T t6) {
        return this.proto3 ? getSerializedSizeProto3(t6) : getSerializedSizeProto2(t6);
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public int hashCode(T t6) {
        int i7;
        int iHashLong;
        int length = this.buffer.length;
        int i8 = 0;
        for (int i9 = 0; i9 < length; i9 += 3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i9);
            int iNumberAt = numberAt(i9);
            long jOffset = offset(iTypeAndOffsetAt);
            int iHashCode = 37;
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    i7 = i8 * 53;
                    iHashLong = Internal.hashLong(Double.doubleToLongBits(UnsafeUtil.getDouble(t6, jOffset)));
                    i8 = i7 + iHashLong;
                    break;
                case 1:
                    i7 = i8 * 53;
                    iHashLong = Float.floatToIntBits(UnsafeUtil.getFloat(t6, jOffset));
                    i8 = i7 + iHashLong;
                    break;
                case 2:
                    i7 = i8 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t6, jOffset));
                    i8 = i7 + iHashLong;
                    break;
                case 3:
                    i7 = i8 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t6, jOffset));
                    i8 = i7 + iHashLong;
                    break;
                case 4:
                    i7 = i8 * 53;
                    iHashLong = UnsafeUtil.getInt(t6, jOffset);
                    i8 = i7 + iHashLong;
                    break;
                case 5:
                    i7 = i8 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t6, jOffset));
                    i8 = i7 + iHashLong;
                    break;
                case 6:
                    i7 = i8 * 53;
                    iHashLong = UnsafeUtil.getInt(t6, jOffset);
                    i8 = i7 + iHashLong;
                    break;
                case 7:
                    i7 = i8 * 53;
                    iHashLong = Internal.hashBoolean(UnsafeUtil.getBoolean(t6, jOffset));
                    i8 = i7 + iHashLong;
                    break;
                case 8:
                    i7 = i8 * 53;
                    iHashLong = ((String) UnsafeUtil.getObject(t6, jOffset)).hashCode();
                    i8 = i7 + iHashLong;
                    break;
                case 9:
                    Object object = UnsafeUtil.getObject(t6, jOffset);
                    if (object != null) {
                        iHashCode = object.hashCode();
                    }
                    i8 = (i8 * 53) + iHashCode;
                    break;
                case 10:
                    i7 = i8 * 53;
                    iHashLong = UnsafeUtil.getObject(t6, jOffset).hashCode();
                    i8 = i7 + iHashLong;
                    break;
                case 11:
                    i7 = i8 * 53;
                    iHashLong = UnsafeUtil.getInt(t6, jOffset);
                    i8 = i7 + iHashLong;
                    break;
                case 12:
                    i7 = i8 * 53;
                    iHashLong = UnsafeUtil.getInt(t6, jOffset);
                    i8 = i7 + iHashLong;
                    break;
                case 13:
                    i7 = i8 * 53;
                    iHashLong = UnsafeUtil.getInt(t6, jOffset);
                    i8 = i7 + iHashLong;
                    break;
                case 14:
                    i7 = i8 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t6, jOffset));
                    i8 = i7 + iHashLong;
                    break;
                case 15:
                    i7 = i8 * 53;
                    iHashLong = UnsafeUtil.getInt(t6, jOffset);
                    i8 = i7 + iHashLong;
                    break;
                case 16:
                    i7 = i8 * 53;
                    iHashLong = Internal.hashLong(UnsafeUtil.getLong(t6, jOffset));
                    i8 = i7 + iHashLong;
                    break;
                case 17:
                    Object object2 = UnsafeUtil.getObject(t6, jOffset);
                    if (object2 != null) {
                        iHashCode = object2.hashCode();
                    }
                    i8 = (i8 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i7 = i8 * 53;
                    iHashLong = UnsafeUtil.getObject(t6, jOffset).hashCode();
                    i8 = i7 + iHashLong;
                    break;
                case 50:
                    i7 = i8 * 53;
                    iHashLong = UnsafeUtil.getObject(t6, jOffset).hashCode();
                    i8 = i7 + iHashLong;
                    break;
                case 51:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = Internal.hashLong(Double.doubleToLongBits(oneofDoubleAt(t6, jOffset)));
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 52:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = Float.floatToIntBits(oneofFloatAt(t6, jOffset));
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 53:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t6, jOffset));
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 54:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t6, jOffset));
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 55:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = oneofIntAt(t6, jOffset);
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 56:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t6, jOffset));
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 57:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = oneofIntAt(t6, jOffset);
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 58:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = Internal.hashBoolean(oneofBooleanAt(t6, jOffset));
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 59:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = ((String) UnsafeUtil.getObject(t6, jOffset)).hashCode();
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 60:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = UnsafeUtil.getObject(t6, jOffset).hashCode();
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 61:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = UnsafeUtil.getObject(t6, jOffset).hashCode();
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 62:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = oneofIntAt(t6, jOffset);
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 63:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = oneofIntAt(t6, jOffset);
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 64:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = oneofIntAt(t6, jOffset);
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 65:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t6, jOffset));
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 66:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = oneofIntAt(t6, jOffset);
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 67:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = Internal.hashLong(oneofLongAt(t6, jOffset));
                        i8 = i7 + iHashLong;
                    }
                    break;
                case 68:
                    if (isOneofPresent(t6, iNumberAt, i9)) {
                        i7 = i8 * 53;
                        iHashLong = UnsafeUtil.getObject(t6, jOffset).hashCode();
                        i8 = i7 + iHashLong;
                    }
                    break;
            }
        }
        int iHashCode2 = (i8 * 53) + this.unknownFieldSchema.getFromMessage(t6).hashCode();
        return this.hasExtensions ? (iHashCode2 * 53) + this.extensionSchema.getExtensions(t6).hashCode() : iHashCode2;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:58:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0090 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.Schema
    public final boolean isInitialized(T t6) {
        int i7;
        int i8 = -1;
        int i9 = 0;
        for (int i10 = 0; i10 < this.checkInitializedCount; i10++) {
            int i11 = this.intArray[i10];
            int iNumberAt = numberAt(i11);
            int iTypeAndOffsetAt = typeAndOffsetAt(i11);
            if (this.proto3) {
                i7 = 0;
            } else {
                int i12 = this.buffer[i11 + 2];
                int i13 = OFFSET_MASK & i12;
                i7 = 1 << (i12 >>> 20);
                if (i13 != i8) {
                    i9 = UNSAFE.getInt(t6, i13);
                    i8 = i13;
                }
            }
            if (isRequired(iTypeAndOffsetAt) && !isFieldPresent(t6, i11, i9, i7)) {
                return false;
            }
            int iType = type(iTypeAndOffsetAt);
            if (iType == 9 || iType == 17) {
                if (isFieldPresent(t6, i11, i9, i7) && !isInitialized(t6, iTypeAndOffsetAt, getMessageFieldSchema(i11))) {
                    return false;
                }
            } else if (iType == 27) {
                if (!isListInitialized(t6, iTypeAndOffsetAt, i11)) {
                    return false;
                }
            } else if (iType == 60 || iType == 68) {
                if (isOneofPresent(t6, iNumberAt, i11) && !isInitialized(t6, iTypeAndOffsetAt, getMessageFieldSchema(i11))) {
                    return false;
                }
            } else if (iType != 49) {
                if (iType == 50 && !isMapInitialized(t6, iTypeAndOffsetAt, i11)) {
                    return false;
                }
            } else if (!isListInitialized(t6, iTypeAndOffsetAt, i11)) {
                return false;
            }
        }
        return !this.hasExtensions || this.extensionSchema.getExtensions(t6).isInitialized();
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public void makeImmutable(T t6) {
        int i7;
        int i8 = this.checkInitializedCount;
        while (true) {
            i7 = this.repeatedFieldOffsetStart;
            if (i8 >= i7) {
                break;
            }
            long jOffset = offset(typeAndOffsetAt(this.intArray[i8]));
            Object object = UnsafeUtil.getObject(t6, jOffset);
            if (object != null) {
                UnsafeUtil.putObject(t6, jOffset, this.mapFieldSchema.toImmutable(object));
            }
            i8++;
        }
        int length = this.intArray.length;
        while (i7 < length) {
            this.listFieldSchema.makeImmutableListAt(t6, this.intArray[i7]);
            i7++;
        }
        this.unknownFieldSchema.makeImmutable(t6);
        if (this.hasExtensions) {
            this.extensionSchema.makeImmutable(t6);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public void mergeFrom(T t6, T t7) {
        t7.getClass();
        for (int i7 = 0; i7 < this.buffer.length; i7 += 3) {
            mergeSingleField(t6, t7, i7);
        }
        if (this.proto3) {
            return;
        }
        SchemaUtil.mergeUnknownFields(this.unknownFieldSchema, t6, t7);
        if (this.hasExtensions) {
            SchemaUtil.mergeExtensions(this.extensionSchema, t6, t7);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public T newInstance() {
        return (T) this.newInstanceSchema.newInstance(this.defaultInstance);
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0353 A[PHI: r0 r19 r25 r27
  0x0353: PHI (r0v27 int) = (r0v21 int), (r0v24 int), (r0v29 int) binds: [B:132:0x03c4, B:128:0x03a1, B:119:0x0351] A[DONT_GENERATE, DONT_INLINE]
  0x0353: PHI (r19v6 int) = (r19v4 int), (r19v4 int), (r19v7 int) binds: [B:132:0x03c4, B:128:0x03a1, B:119:0x0351] A[DONT_GENERATE, DONT_INLINE]
  0x0353: PHI (r25v2 int) = (r25v0 int), (r25v0 int), (r25v4 int) binds: [B:132:0x03c4, B:128:0x03a1, B:119:0x0351] A[DONT_GENERATE, DONT_INLINE]
  0x0353: PHI (r27v7 sun.misc.Unsafe) = (r27v5 sun.misc.Unsafe), (r27v5 sun.misc.Unsafe), (r27v8 sun.misc.Unsafe) binds: [B:132:0x03c4, B:128:0x03a1, B:119:0x0351] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:122:0x036d A[PHI: r0 r19 r25 r27
  0x036d: PHI (r0v25 int) = (r0v21 int), (r0v24 int), (r0v29 int) binds: [B:132:0x03c4, B:128:0x03a1, B:119:0x0351] A[DONT_GENERATE, DONT_INLINE]
  0x036d: PHI (r19v5 int) = (r19v4 int), (r19v4 int), (r19v7 int) binds: [B:132:0x03c4, B:128:0x03a1, B:119:0x0351] A[DONT_GENERATE, DONT_INLINE]
  0x036d: PHI (r25v1 int) = (r25v0 int), (r25v0 int), (r25v4 int) binds: [B:132:0x03c4, B:128:0x03a1, B:119:0x0351] A[DONT_GENERATE, DONT_INLINE]
  0x036d: PHI (r27v6 sun.misc.Unsafe) = (r27v5 sun.misc.Unsafe), (r27v5 sun.misc.Unsafe), (r27v8 sun.misc.Unsafe) binds: [B:132:0x03c4, B:128:0x03a1, B:119:0x0351] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x008d. Please report as an issue. */
    int parseProto2Message(T t6, byte[] bArr, int i7, int i8, int i9, ArrayDecoders.Registers registers) throws IOException {
        Unsafe unsafe;
        int i10;
        MessageSchema<T> messageSchema;
        T t7;
        int i11;
        int iDecodeVarint32;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        byte b7;
        int i21;
        int i22;
        int i23;
        int iDecodeVarint64;
        int i24;
        MessageSchema<T> messageSchema2 = this;
        t6 = t6;
        bArr = bArr;
        i8 = i8;
        i9 = i9;
        ArrayDecoders.Registers registers2 = registers;
        Unsafe unsafe2 = UNSAFE;
        int iDecodeUnknownField = i7;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        int i28 = -1;
        int i29 = -1;
        while (true) {
            if (iDecodeUnknownField < i8) {
                int i30 = iDecodeUnknownField + 1;
                byte b8 = bArr[iDecodeUnknownField];
                if (b8 < 0) {
                    iDecodeVarint32 = ArrayDecoders.decodeVarint32(b8, bArr, i30, registers2);
                    i11 = registers2.int1;
                } else {
                    i11 = b8;
                    iDecodeVarint32 = i30;
                }
                int i31 = i11 >>> 3;
                int i32 = i11 & 7;
                int iPositionForFieldNumber = i31 > i28 ? messageSchema2.positionForFieldNumber(i31, i25 / 3) : messageSchema2.positionForFieldNumber(i31);
                if (iPositionForFieldNumber == -1) {
                    i12 = i31;
                    i13 = iDecodeVarint32;
                    i14 = i11;
                    i15 = i27;
                    i16 = i29;
                    unsafe = unsafe2;
                    i17 = i9;
                    i18 = 0;
                } else {
                    int i33 = messageSchema2.buffer[iPositionForFieldNumber + 1];
                    int iType = type(i33);
                    long jOffset = offset(i33);
                    int i34 = i11;
                    if (iType <= 17) {
                        int i35 = messageSchema2.buffer[iPositionForFieldNumber + 2];
                        int i36 = 1 << (i35 >>> 20);
                        int i37 = i35 & OFFSET_MASK;
                        if (i37 != i29) {
                            b7 = -1;
                            if (i29 != -1) {
                                unsafe2.putInt(t6, i29, i27);
                            }
                            i27 = unsafe2.getInt(t6, i37);
                            i29 = i37;
                        } else {
                            b7 = -1;
                        }
                        switch (iType) {
                            case 0:
                                i21 = iPositionForFieldNumber;
                                i12 = i31;
                                bArr = bArr;
                                i22 = iDecodeVarint32;
                                i23 = i34;
                                if (i32 == 1) {
                                    UnsafeUtil.putDouble(t6, jOffset, ArrayDecoders.decodeDouble(bArr, i22));
                                    iDecodeUnknownField = i22 + 8;
                                    i27 |= i36;
                                    i25 = i21;
                                    i26 = i23;
                                    i28 = i12;
                                    i8 = i8;
                                } else {
                                    i17 = i9;
                                    i15 = i27;
                                    i16 = i29;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i13 = i22;
                                    i14 = i23;
                                }
                                break;
                            case 1:
                                i21 = iPositionForFieldNumber;
                                i12 = i31;
                                bArr = bArr;
                                i22 = iDecodeVarint32;
                                i23 = i34;
                                if (i32 == 5) {
                                    UnsafeUtil.putFloat(t6, jOffset, ArrayDecoders.decodeFloat(bArr, i22));
                                    iDecodeUnknownField = i22 + 4;
                                    i27 |= i36;
                                    i25 = i21;
                                    i26 = i23;
                                    i28 = i12;
                                    i8 = i8;
                                } else {
                                    i17 = i9;
                                    i15 = i27;
                                    i16 = i29;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i13 = i22;
                                    i14 = i23;
                                }
                                break;
                            case 2:
                            case 3:
                                i21 = iPositionForFieldNumber;
                                i12 = i31;
                                bArr = bArr;
                                i22 = iDecodeVarint32;
                                i23 = i34;
                                if (i32 == 0) {
                                    iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr, i22, registers2);
                                    unsafe2.putLong(t6, jOffset, registers2.long1);
                                    i27 |= i36;
                                    i25 = i21;
                                    iDecodeUnknownField = iDecodeVarint64;
                                    i26 = i23;
                                    i28 = i12;
                                    i8 = i8;
                                    i9 = i9;
                                } else {
                                    i17 = i9;
                                    i15 = i27;
                                    i16 = i29;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i13 = i22;
                                    i14 = i23;
                                }
                                break;
                            case 4:
                            case 11:
                                i21 = iPositionForFieldNumber;
                                i12 = i31;
                                bArr = bArr;
                                i22 = iDecodeVarint32;
                                i23 = i34;
                                if (i32 == 0) {
                                    iDecodeUnknownField = ArrayDecoders.decodeVarint32(bArr, i22, registers2);
                                    unsafe2.putInt(t6, jOffset, registers2.int1);
                                    i27 |= i36;
                                    i25 = i21;
                                    i26 = i23;
                                    i28 = i12;
                                    i8 = i8;
                                } else {
                                    i17 = i9;
                                    i15 = i27;
                                    i16 = i29;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i13 = i22;
                                    i14 = i23;
                                }
                                break;
                            case 5:
                            case 14:
                                i21 = iPositionForFieldNumber;
                                i12 = i31;
                                bArr = bArr;
                                i23 = i34;
                                if (i32 == 1) {
                                    i22 = iDecodeVarint32;
                                    unsafe2.putLong(t6, jOffset, ArrayDecoders.decodeFixed64(bArr, iDecodeVarint32));
                                    iDecodeUnknownField = i22 + 8;
                                    i27 |= i36;
                                    i25 = i21;
                                    i26 = i23;
                                    i28 = i12;
                                    i8 = i8;
                                } else {
                                    i22 = iDecodeVarint32;
                                    i17 = i9;
                                    i15 = i27;
                                    i16 = i29;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i13 = i22;
                                    i14 = i23;
                                }
                                break;
                            case 6:
                            case 13:
                                i21 = iPositionForFieldNumber;
                                i12 = i31;
                                bArr = bArr;
                                i24 = i8;
                                i23 = i34;
                                if (i32 == 5) {
                                    unsafe2.putInt(t6, jOffset, ArrayDecoders.decodeFixed32(bArr, iDecodeVarint32));
                                    iDecodeUnknownField = iDecodeVarint32 + 4;
                                    i27 |= i36;
                                    i25 = i21;
                                    i26 = i23;
                                    i28 = i12;
                                    i8 = i24;
                                    i9 = i9;
                                } else {
                                    i22 = iDecodeVarint32;
                                    i17 = i9;
                                    i15 = i27;
                                    i16 = i29;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i13 = i22;
                                    i14 = i23;
                                }
                                break;
                            case 7:
                                i21 = iPositionForFieldNumber;
                                i12 = i31;
                                bArr = bArr;
                                i24 = i8;
                                i23 = i34;
                                if (i32 == 0) {
                                    iDecodeUnknownField = ArrayDecoders.decodeVarint64(bArr, iDecodeVarint32, registers2);
                                    UnsafeUtil.putBoolean(t6, jOffset, registers2.long1 != 0);
                                    i27 |= i36;
                                    i25 = i21;
                                    i26 = i23;
                                    i28 = i12;
                                    i8 = i24;
                                    i9 = i9;
                                } else {
                                    i22 = iDecodeVarint32;
                                    i17 = i9;
                                    i15 = i27;
                                    i16 = i29;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i13 = i22;
                                    i14 = i23;
                                }
                                break;
                            case 8:
                                i21 = iPositionForFieldNumber;
                                i12 = i31;
                                bArr = bArr;
                                i24 = i8;
                                i23 = i34;
                                if (i32 == 2) {
                                    iDecodeUnknownField = (i33 & 536870912) == 0 ? ArrayDecoders.decodeString(bArr, iDecodeVarint32, registers2) : ArrayDecoders.decodeStringRequireUtf8(bArr, iDecodeVarint32, registers2);
                                    unsafe2.putObject(t6, jOffset, registers2.object1);
                                    i27 |= i36;
                                    i25 = i21;
                                    i26 = i23;
                                    i28 = i12;
                                    i8 = i24;
                                    i9 = i9;
                                } else {
                                    i22 = iDecodeVarint32;
                                    i17 = i9;
                                    i15 = i27;
                                    i16 = i29;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i13 = i22;
                                    i14 = i23;
                                }
                                break;
                            case 9:
                                i21 = iPositionForFieldNumber;
                                i23 = i34;
                                i12 = i31;
                                bArr = bArr;
                                if (i32 == 2) {
                                    i24 = i8;
                                    iDecodeUnknownField = ArrayDecoders.decodeMessageField(messageSchema2.getMessageFieldSchema(i21), bArr, iDecodeVarint32, i24, registers2);
                                    if ((i27 & i36) == 0) {
                                        unsafe2.putObject(t6, jOffset, registers2.object1);
                                    } else {
                                        unsafe2.putObject(t6, jOffset, Internal.mergeMessage(unsafe2.getObject(t6, jOffset), registers2.object1));
                                    }
                                    i27 |= i36;
                                    i25 = i21;
                                    i26 = i23;
                                    i28 = i12;
                                    i8 = i24;
                                    i9 = i9;
                                } else {
                                    i22 = iDecodeVarint32;
                                    i17 = i9;
                                    i15 = i27;
                                    i16 = i29;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i13 = i22;
                                    i14 = i23;
                                }
                                break;
                            case 10:
                                i21 = iPositionForFieldNumber;
                                i23 = i34;
                                i12 = i31;
                                bArr = bArr;
                                if (i32 == 2) {
                                    iDecodeUnknownField = ArrayDecoders.decodeBytes(bArr, iDecodeVarint32, registers2);
                                    unsafe2.putObject(t6, jOffset, registers2.object1);
                                    i27 |= i36;
                                    i25 = i21;
                                    i26 = i23;
                                    i28 = i12;
                                    i8 = i8;
                                } else {
                                    i22 = iDecodeVarint32;
                                    i17 = i9;
                                    i15 = i27;
                                    i16 = i29;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i13 = i22;
                                    i14 = i23;
                                }
                                break;
                            case 12:
                                i21 = iPositionForFieldNumber;
                                i23 = i34;
                                i12 = i31;
                                bArr = bArr;
                                if (i32 == 0) {
                                    iDecodeUnknownField = ArrayDecoders.decodeVarint32(bArr, iDecodeVarint32, registers2);
                                    int i38 = registers2.int1;
                                    Internal.EnumVerifier enumFieldVerifier = messageSchema2.getEnumFieldVerifier(i21);
                                    if (enumFieldVerifier == null || enumFieldVerifier.isInRange(i38)) {
                                        unsafe2.putInt(t6, jOffset, i38);
                                        i27 |= i36;
                                    } else {
                                        getMutableUnknownFields(t6).storeField(i23, Long.valueOf(i38));
                                    }
                                    i25 = i21;
                                    i26 = i23;
                                    i28 = i12;
                                    i8 = i8;
                                } else {
                                    i22 = iDecodeVarint32;
                                    i17 = i9;
                                    i15 = i27;
                                    i16 = i29;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i13 = i22;
                                    i14 = i23;
                                }
                                break;
                            case 15:
                                i21 = iPositionForFieldNumber;
                                i23 = i34;
                                i12 = i31;
                                bArr = bArr;
                                if (i32 == 0) {
                                    iDecodeUnknownField = ArrayDecoders.decodeVarint32(bArr, iDecodeVarint32, registers2);
                                    unsafe2.putInt(t6, jOffset, CodedInputStream.decodeZigZag32(registers2.int1));
                                    i27 |= i36;
                                    i25 = i21;
                                    i26 = i23;
                                    i28 = i12;
                                    i8 = i8;
                                } else {
                                    i22 = iDecodeVarint32;
                                    i17 = i9;
                                    i15 = i27;
                                    i16 = i29;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i13 = i22;
                                    i14 = i23;
                                }
                                break;
                            case 16:
                                i21 = iPositionForFieldNumber;
                                i23 = i34;
                                i12 = i31;
                                if (i32 == 0) {
                                    bArr = bArr;
                                    iDecodeVarint64 = ArrayDecoders.decodeVarint64(bArr, iDecodeVarint32, registers2);
                                    unsafe2.putLong(t6, jOffset, CodedInputStream.decodeZigZag64(registers2.long1));
                                    i27 |= i36;
                                    i25 = i21;
                                    iDecodeUnknownField = iDecodeVarint64;
                                    i26 = i23;
                                    i28 = i12;
                                    i8 = i8;
                                    i9 = i9;
                                } else {
                                    i22 = iDecodeVarint32;
                                    i17 = i9;
                                    i15 = i27;
                                    i16 = i29;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i13 = i22;
                                    i14 = i23;
                                }
                                break;
                            case 17:
                                if (i32 == 3) {
                                    i21 = iPositionForFieldNumber;
                                    i12 = i31;
                                    i23 = i34;
                                    iDecodeUnknownField = ArrayDecoders.decodeGroupField(messageSchema2.getMessageFieldSchema(iPositionForFieldNumber), bArr, iDecodeVarint32, i8, (i31 << 3) | 4, registers);
                                    if ((i27 & i36) == 0) {
                                        unsafe2.putObject(t6, jOffset, registers2.object1);
                                    } else {
                                        unsafe2.putObject(t6, jOffset, Internal.mergeMessage(unsafe2.getObject(t6, jOffset), registers2.object1));
                                    }
                                    i27 |= i36;
                                    bArr = bArr;
                                    i25 = i21;
                                    i26 = i23;
                                    i28 = i12;
                                    i8 = i8;
                                } else {
                                    i21 = iPositionForFieldNumber;
                                    i23 = i34;
                                    i12 = i31;
                                    i22 = iDecodeVarint32;
                                    i17 = i9;
                                    i15 = i27;
                                    i16 = i29;
                                    i18 = i21;
                                    unsafe = unsafe2;
                                    i13 = i22;
                                    i14 = i23;
                                }
                                break;
                            default:
                                i22 = iDecodeVarint32;
                                i21 = iPositionForFieldNumber;
                                i12 = i31;
                                i23 = i34;
                                i17 = i9;
                                i15 = i27;
                                i16 = i29;
                                i18 = i21;
                                unsafe = unsafe2;
                                i13 = i22;
                                i14 = i23;
                                break;
                        }
                    } else {
                        i12 = i31;
                        bArr = bArr;
                        int i39 = iDecodeVarint32;
                        if (iType != 27) {
                            i18 = iPositionForFieldNumber;
                            i15 = i27;
                            if (iType <= 49) {
                                i16 = i29;
                                unsafe = unsafe2;
                                i20 = i34;
                                iDecodeUnknownField = parseRepeatedField(t6, bArr, i39, i8, i34, i12, i32, i18, i33, iType, jOffset, registers);
                                if (iDecodeUnknownField != i39) {
                                    messageSchema2 = this;
                                    i9 = i9;
                                    registers2 = registers;
                                    i28 = i12;
                                    i29 = i16;
                                    i25 = i18;
                                    i27 = i15;
                                    i26 = i20;
                                } else {
                                    i13 = iDecodeUnknownField;
                                    i14 = i20;
                                    i17 = i9;
                                }
                                unsafe2 = unsafe;
                            } else {
                                unsafe = unsafe2;
                                i19 = i39;
                                i20 = i34;
                                i16 = i29;
                                if (iType != 50) {
                                    iDecodeUnknownField = parseOneofField(t6, bArr, i19, i8, i20, i12, i32, i33, iType, jOffset, i18, registers);
                                    if (iDecodeUnknownField != i19) {
                                        messageSchema2 = this;
                                        i9 = i9;
                                        registers2 = registers;
                                        i28 = i12;
                                        i29 = i16;
                                        i25 = i18;
                                        i27 = i15;
                                        i26 = i20;
                                    } else {
                                        i13 = iDecodeUnknownField;
                                        i14 = i20;
                                        i17 = i9;
                                    }
                                    unsafe2 = unsafe;
                                } else if (i32 == 2) {
                                    iDecodeUnknownField = parseMapField(t6, bArr, i19, i8, i18, jOffset, registers);
                                    if (iDecodeUnknownField != i19) {
                                        messageSchema2 = this;
                                        i9 = i9;
                                        registers2 = registers;
                                        i28 = i12;
                                        i29 = i16;
                                        i25 = i18;
                                        i27 = i15;
                                        i26 = i20;
                                    } else {
                                        i13 = iDecodeUnknownField;
                                        i14 = i20;
                                        i17 = i9;
                                    }
                                    unsafe2 = unsafe;
                                }
                            }
                        } else if (i32 == 2) {
                            Internal.ProtobufList protobufListMutableCopyWithCapacity2 = (Internal.ProtobufList) unsafe2.getObject(t6, jOffset);
                            if (!protobufListMutableCopyWithCapacity2.isModifiable()) {
                                int size = protobufListMutableCopyWithCapacity2.size();
                                protobufListMutableCopyWithCapacity2 = protobufListMutableCopyWithCapacity2.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(t6, jOffset, protobufListMutableCopyWithCapacity2);
                            }
                            iDecodeUnknownField = ArrayDecoders.decodeMessageList(messageSchema2.getMessageFieldSchema(iPositionForFieldNumber), i34, bArr, i39, i8, protobufListMutableCopyWithCapacity2, registers);
                            i26 = i34;
                            i28 = i12;
                            i25 = iPositionForFieldNumber;
                            i27 = i27;
                            i8 = i8;
                        } else {
                            i18 = iPositionForFieldNumber;
                            i15 = i27;
                            i16 = i29;
                            unsafe = unsafe2;
                            i19 = i39;
                            i20 = i34;
                        }
                        i17 = i9;
                        i13 = i19;
                        i14 = i20;
                    }
                }
                if (i14 != i17 || i17 == 0) {
                    int i40 = i17;
                    iDecodeUnknownField = (!this.hasExtensions || registers.extensionRegistry == ExtensionRegistryLite.getEmptyRegistry()) ? ArrayDecoders.decodeUnknownField(i14, bArr, i13, i8, getMutableUnknownFields(t6), registers) : ArrayDecoders.decodeExtensionOrUnknownField(i14, bArr, i13, i8, t6, this.defaultInstance, this.unknownFieldSchema, registers);
                    i26 = i14;
                    messageSchema2 = this;
                    registers2 = registers;
                    i28 = i12;
                    i29 = i16;
                    i25 = i18;
                    i27 = i15;
                    i9 = i40;
                    unsafe2 = unsafe;
                } else {
                    messageSchema = this;
                    i10 = i17;
                    iDecodeUnknownField = i13;
                    i26 = i14;
                    i29 = i16;
                    i27 = i15;
                }
            } else {
                unsafe = unsafe2;
                i10 = i9;
                messageSchema = messageSchema2;
            }
        }
        if (i29 != -1) {
            t7 = t6;
            unsafe.putInt(t7, i29, i27);
        } else {
            t7 = t6;
        }
        UnknownFieldSetLite unknownFieldSetLite = null;
        for (int i41 = messageSchema.checkInitializedCount; i41 < messageSchema.repeatedFieldOffsetStart; i41++) {
            unknownFieldSetLite = (UnknownFieldSetLite) messageSchema.filterMapUnknownEnumValues(t7, messageSchema.intArray[i41], unknownFieldSetLite, messageSchema.unknownFieldSchema);
        }
        if (unknownFieldSetLite != null) {
            messageSchema.unknownFieldSchema.setBuilderToMessage(t7, unknownFieldSetLite);
        }
        if (i10 == 0) {
            if (iDecodeUnknownField != i8) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } else if (iDecodeUnknownField > i8 || i26 != i10) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return iDecodeUnknownField;
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public void writeTo(T t6, Writer writer) throws IOException {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            writeFieldsInDescendingOrder(t6, writer);
        } else if (this.proto3) {
            writeFieldsInAscendingOrderProto3(t6, writer);
        } else {
            writeFieldsInAscendingOrderProto2(t6, writer);
        }
    }

    private boolean isFieldPresent(T t6, int i7) {
        if (this.proto3) {
            int iTypeAndOffsetAt = typeAndOffsetAt(i7);
            long jOffset = offset(iTypeAndOffsetAt);
            switch (type(iTypeAndOffsetAt)) {
                case 0:
                    return UnsafeUtil.getDouble(t6, jOffset) != 0.0d;
                case 1:
                    return UnsafeUtil.getFloat(t6, jOffset) != 0.0f;
                case 2:
                    return UnsafeUtil.getLong(t6, jOffset) != 0;
                case 3:
                    return UnsafeUtil.getLong(t6, jOffset) != 0;
                case 4:
                    return UnsafeUtil.getInt(t6, jOffset) != 0;
                case 5:
                    return UnsafeUtil.getLong(t6, jOffset) != 0;
                case 6:
                    return UnsafeUtil.getInt(t6, jOffset) != 0;
                case 7:
                    return UnsafeUtil.getBoolean(t6, jOffset);
                case 8:
                    Object object = UnsafeUtil.getObject(t6, jOffset);
                    if (object instanceof String) {
                        return !((String) object).isEmpty();
                    }
                    if (object instanceof ByteString) {
                        return !ByteString.EMPTY.equals(object);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    return UnsafeUtil.getObject(t6, jOffset) != null;
                case 10:
                    return !ByteString.EMPTY.equals(UnsafeUtil.getObject(t6, jOffset));
                case 11:
                    return UnsafeUtil.getInt(t6, jOffset) != 0;
                case 12:
                    return UnsafeUtil.getInt(t6, jOffset) != 0;
                case 13:
                    return UnsafeUtil.getInt(t6, jOffset) != 0;
                case 14:
                    return UnsafeUtil.getLong(t6, jOffset) != 0;
                case 15:
                    return UnsafeUtil.getInt(t6, jOffset) != 0;
                case 16:
                    return UnsafeUtil.getLong(t6, jOffset) != 0;
                case 17:
                    return UnsafeUtil.getObject(t6, jOffset) != null;
                default:
                    throw new IllegalArgumentException();
            }
        }
        int iPresenceMaskAndOffsetAt = presenceMaskAndOffsetAt(i7);
        return (UnsafeUtil.getInt(t6, (long) (iPresenceMaskAndOffsetAt & OFFSET_MASK)) & (1 << (iPresenceMaskAndOffsetAt >>> 20))) != 0;
    }

    private int positionForFieldNumber(int i7, int i8) {
        if (i7 < this.minFieldNumber || i7 > this.maxFieldNumber) {
            return -1;
        }
        return slowPositionForFieldNumber(i7, i8);
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public void mergeFrom(T t6, Reader reader, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        extensionRegistryLite.getClass();
        mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, t6, reader, extensionRegistryLite);
    }

    private boolean equals(T t6, T t7, int i7) {
        int iTypeAndOffsetAt = typeAndOffsetAt(i7);
        long jOffset = offset(iTypeAndOffsetAt);
        switch (type(iTypeAndOffsetAt)) {
            case 0:
                return arePresentForEquals(t6, t7, i7) && Double.doubleToLongBits(UnsafeUtil.getDouble(t6, jOffset)) == Double.doubleToLongBits(UnsafeUtil.getDouble(t7, jOffset));
            case 1:
                return arePresentForEquals(t6, t7, i7) && Float.floatToIntBits(UnsafeUtil.getFloat(t6, jOffset)) == Float.floatToIntBits(UnsafeUtil.getFloat(t7, jOffset));
            case 2:
                return arePresentForEquals(t6, t7, i7) && UnsafeUtil.getLong(t6, jOffset) == UnsafeUtil.getLong(t7, jOffset);
            case 3:
                return arePresentForEquals(t6, t7, i7) && UnsafeUtil.getLong(t6, jOffset) == UnsafeUtil.getLong(t7, jOffset);
            case 4:
                return arePresentForEquals(t6, t7, i7) && UnsafeUtil.getInt(t6, jOffset) == UnsafeUtil.getInt(t7, jOffset);
            case 5:
                return arePresentForEquals(t6, t7, i7) && UnsafeUtil.getLong(t6, jOffset) == UnsafeUtil.getLong(t7, jOffset);
            case 6:
                return arePresentForEquals(t6, t7, i7) && UnsafeUtil.getInt(t6, jOffset) == UnsafeUtil.getInt(t7, jOffset);
            case 7:
                return arePresentForEquals(t6, t7, i7) && UnsafeUtil.getBoolean(t6, jOffset) == UnsafeUtil.getBoolean(t7, jOffset);
            case 8:
                return arePresentForEquals(t6, t7, i7) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t6, jOffset), UnsafeUtil.getObject(t7, jOffset));
            case 9:
                return arePresentForEquals(t6, t7, i7) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t6, jOffset), UnsafeUtil.getObject(t7, jOffset));
            case 10:
                return arePresentForEquals(t6, t7, i7) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t6, jOffset), UnsafeUtil.getObject(t7, jOffset));
            case 11:
                return arePresentForEquals(t6, t7, i7) && UnsafeUtil.getInt(t6, jOffset) == UnsafeUtil.getInt(t7, jOffset);
            case 12:
                return arePresentForEquals(t6, t7, i7) && UnsafeUtil.getInt(t6, jOffset) == UnsafeUtil.getInt(t7, jOffset);
            case 13:
                return arePresentForEquals(t6, t7, i7) && UnsafeUtil.getInt(t6, jOffset) == UnsafeUtil.getInt(t7, jOffset);
            case 14:
                return arePresentForEquals(t6, t7, i7) && UnsafeUtil.getLong(t6, jOffset) == UnsafeUtil.getLong(t7, jOffset);
            case 15:
                return arePresentForEquals(t6, t7, i7) && UnsafeUtil.getInt(t6, jOffset) == UnsafeUtil.getInt(t7, jOffset);
            case 16:
                return arePresentForEquals(t6, t7, i7) && UnsafeUtil.getLong(t6, jOffset) == UnsafeUtil.getLong(t7, jOffset);
            case 17:
                return arePresentForEquals(t6, t7, i7) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t6, jOffset), UnsafeUtil.getObject(t7, jOffset));
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
                return SchemaUtil.safeEquals(UnsafeUtil.getObject(t6, jOffset), UnsafeUtil.getObject(t7, jOffset));
            case 50:
                return SchemaUtil.safeEquals(UnsafeUtil.getObject(t6, jOffset), UnsafeUtil.getObject(t7, jOffset));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return isOneofCaseEqual(t6, t7, i7) && SchemaUtil.safeEquals(UnsafeUtil.getObject(t6, jOffset), UnsafeUtil.getObject(t7, jOffset));
            default:
                return true;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Schema
    public void mergeFrom(T t6, byte[] bArr, int i7, int i8, ArrayDecoders.Registers registers) throws IOException {
        if (this.proto3) {
            parseProto3Message(t6, bArr, i7, i8, registers);
        } else {
            parseProto2Message(t6, bArr, i7, i8, 0, registers);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isInitialized(Object obj, int i7, Schema schema) {
        return schema.isInitialized(UnsafeUtil.getObject(obj, offset(i7)));
    }
}
