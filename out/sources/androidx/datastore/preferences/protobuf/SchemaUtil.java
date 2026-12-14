package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class SchemaUtil {
    private static final int DEFAULT_LOOK_UP_START_NUMBER = 40;
    private static final Class<?> GENERATED_MESSAGE_CLASS = getGeneratedMessageClass();
    private static final UnknownFieldSchema<?, ?> PROTO2_UNKNOWN_FIELD_SET_SCHEMA = getUnknownFieldSetSchema(false);
    private static final UnknownFieldSchema<?, ?> PROTO3_UNKNOWN_FIELD_SET_SCHEMA = getUnknownFieldSetSchema(true);
    private static final UnknownFieldSchema<?, ?> UNKNOWN_FIELD_SET_LITE_SCHEMA = new UnknownFieldSetLiteSchema();

    private SchemaUtil() {
    }

    static int computeSizeBoolList(int i7, List<?> list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z6 ? CodedOutputStream.computeTagSize(i7) + CodedOutputStream.computeLengthDelimitedFieldSize(size) : size * CodedOutputStream.computeBoolSize(i7, true);
    }

    static int computeSizeBoolListNoTag(List<?> list) {
        return list.size();
    }

    static int computeSizeByteStringList(int i7, List<ByteString> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeTagSize = size * CodedOutputStream.computeTagSize(i7);
        for (int i8 = 0; i8 < list.size(); i8++) {
            iComputeTagSize += CodedOutputStream.computeBytesSizeNoTag(list.get(i8));
        }
        return iComputeTagSize;
    }

    static int computeSizeEnumList(int i7, List<Integer> list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeSizeEnumListNoTag = computeSizeEnumListNoTag(list);
        return z6 ? CodedOutputStream.computeTagSize(i7) + CodedOutputStream.computeLengthDelimitedFieldSize(iComputeSizeEnumListNoTag) : iComputeSizeEnumListNoTag + (size * CodedOutputStream.computeTagSize(i7));
    }

    static int computeSizeEnumListNoTag(List<Integer> list) {
        int iComputeEnumSizeNoTag;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iComputeEnumSizeNoTag = 0;
            while (i7 < size) {
                iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(intArrayList.getInt(i7));
                i7++;
            }
        } else {
            iComputeEnumSizeNoTag = 0;
            while (i7 < size) {
                iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(list.get(i7).intValue());
                i7++;
            }
        }
        return iComputeEnumSizeNoTag;
    }

    static int computeSizeFixed32List(int i7, List<?> list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z6 ? CodedOutputStream.computeTagSize(i7) + CodedOutputStream.computeLengthDelimitedFieldSize(size * 4) : size * CodedOutputStream.computeFixed32Size(i7, 0);
    }

    static int computeSizeFixed32ListNoTag(List<?> list) {
        return list.size() * 4;
    }

    static int computeSizeFixed64List(int i7, List<?> list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z6 ? CodedOutputStream.computeTagSize(i7) + CodedOutputStream.computeLengthDelimitedFieldSize(size * 8) : size * CodedOutputStream.computeFixed64Size(i7, 0L);
    }

    static int computeSizeFixed64ListNoTag(List<?> list) {
        return list.size() * 8;
    }

    static int computeSizeGroupList(int i7, List<MessageLite> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeGroupSize = 0;
        for (int i8 = 0; i8 < size; i8++) {
            iComputeGroupSize += CodedOutputStream.computeGroupSize(i7, list.get(i8));
        }
        return iComputeGroupSize;
    }

    static int computeSizeInt32List(int i7, List<Integer> list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeSizeInt32ListNoTag = computeSizeInt32ListNoTag(list);
        return z6 ? CodedOutputStream.computeTagSize(i7) + CodedOutputStream.computeLengthDelimitedFieldSize(iComputeSizeInt32ListNoTag) : iComputeSizeInt32ListNoTag + (size * CodedOutputStream.computeTagSize(i7));
    }

    static int computeSizeInt32ListNoTag(List<Integer> list) {
        int iComputeInt32SizeNoTag;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iComputeInt32SizeNoTag = 0;
            while (i7 < size) {
                iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(intArrayList.getInt(i7));
                i7++;
            }
        } else {
            iComputeInt32SizeNoTag = 0;
            while (i7 < size) {
                iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(list.get(i7).intValue());
                i7++;
            }
        }
        return iComputeInt32SizeNoTag;
    }

    static int computeSizeInt64List(int i7, List<Long> list, boolean z6) {
        if (list.size() == 0) {
            return 0;
        }
        int iComputeSizeInt64ListNoTag = computeSizeInt64ListNoTag(list);
        return z6 ? CodedOutputStream.computeTagSize(i7) + CodedOutputStream.computeLengthDelimitedFieldSize(iComputeSizeInt64ListNoTag) : iComputeSizeInt64ListNoTag + (list.size() * CodedOutputStream.computeTagSize(i7));
    }

    static int computeSizeInt64ListNoTag(List<Long> list) {
        int iComputeInt64SizeNoTag;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            iComputeInt64SizeNoTag = 0;
            while (i7 < size) {
                iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(longArrayList.getLong(i7));
                i7++;
            }
        } else {
            iComputeInt64SizeNoTag = 0;
            while (i7 < size) {
                iComputeInt64SizeNoTag += CodedOutputStream.computeInt64SizeNoTag(list.get(i7).longValue());
                i7++;
            }
        }
        return iComputeInt64SizeNoTag;
    }

    static int computeSizeMessage(int i7, Object obj, Schema schema) {
        return obj instanceof LazyFieldLite ? CodedOutputStream.computeLazyFieldSize(i7, (LazyFieldLite) obj) : CodedOutputStream.computeMessageSize(i7, (MessageLite) obj, schema);
    }

    static int computeSizeMessageList(int i7, List<?> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeTagSize = CodedOutputStream.computeTagSize(i7) * size;
        for (int i8 = 0; i8 < size; i8++) {
            Object obj = list.get(i8);
            iComputeTagSize += obj instanceof LazyFieldLite ? CodedOutputStream.computeLazyFieldSizeNoTag((LazyFieldLite) obj) : CodedOutputStream.computeMessageSizeNoTag((MessageLite) obj);
        }
        return iComputeTagSize;
    }

    static int computeSizeSInt32List(int i7, List<Integer> list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeSizeSInt32ListNoTag = computeSizeSInt32ListNoTag(list);
        return z6 ? CodedOutputStream.computeTagSize(i7) + CodedOutputStream.computeLengthDelimitedFieldSize(iComputeSizeSInt32ListNoTag) : iComputeSizeSInt32ListNoTag + (size * CodedOutputStream.computeTagSize(i7));
    }

    static int computeSizeSInt32ListNoTag(List<Integer> list) {
        int iComputeSInt32SizeNoTag;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iComputeSInt32SizeNoTag = 0;
            while (i7 < size) {
                iComputeSInt32SizeNoTag += CodedOutputStream.computeSInt32SizeNoTag(intArrayList.getInt(i7));
                i7++;
            }
        } else {
            iComputeSInt32SizeNoTag = 0;
            while (i7 < size) {
                iComputeSInt32SizeNoTag += CodedOutputStream.computeSInt32SizeNoTag(list.get(i7).intValue());
                i7++;
            }
        }
        return iComputeSInt32SizeNoTag;
    }

    static int computeSizeSInt64List(int i7, List<Long> list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeSizeSInt64ListNoTag = computeSizeSInt64ListNoTag(list);
        return z6 ? CodedOutputStream.computeTagSize(i7) + CodedOutputStream.computeLengthDelimitedFieldSize(iComputeSizeSInt64ListNoTag) : iComputeSizeSInt64ListNoTag + (size * CodedOutputStream.computeTagSize(i7));
    }

    static int computeSizeSInt64ListNoTag(List<Long> list) {
        int iComputeSInt64SizeNoTag;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            iComputeSInt64SizeNoTag = 0;
            while (i7 < size) {
                iComputeSInt64SizeNoTag += CodedOutputStream.computeSInt64SizeNoTag(longArrayList.getLong(i7));
                i7++;
            }
        } else {
            iComputeSInt64SizeNoTag = 0;
            while (i7 < size) {
                iComputeSInt64SizeNoTag += CodedOutputStream.computeSInt64SizeNoTag(list.get(i7).longValue());
                i7++;
            }
        }
        return iComputeSInt64SizeNoTag;
    }

    static int computeSizeStringList(int i7, List<?> list) {
        int size = list.size();
        int i8 = 0;
        if (size == 0) {
            return 0;
        }
        int iComputeTagSize = CodedOutputStream.computeTagSize(i7) * size;
        if (list instanceof LazyStringList) {
            LazyStringList lazyStringList = (LazyStringList) list;
            while (i8 < size) {
                Object raw = lazyStringList.getRaw(i8);
                iComputeTagSize += raw instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) raw) : CodedOutputStream.computeStringSizeNoTag((String) raw);
                i8++;
            }
        } else {
            while (i8 < size) {
                Object obj = list.get(i8);
                iComputeTagSize += obj instanceof ByteString ? CodedOutputStream.computeBytesSizeNoTag((ByteString) obj) : CodedOutputStream.computeStringSizeNoTag((String) obj);
                i8++;
            }
        }
        return iComputeTagSize;
    }

    static int computeSizeUInt32List(int i7, List<Integer> list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeSizeUInt32ListNoTag = computeSizeUInt32ListNoTag(list);
        return z6 ? CodedOutputStream.computeTagSize(i7) + CodedOutputStream.computeLengthDelimitedFieldSize(iComputeSizeUInt32ListNoTag) : iComputeSizeUInt32ListNoTag + (size * CodedOutputStream.computeTagSize(i7));
    }

    static int computeSizeUInt32ListNoTag(List<Integer> list) {
        int iComputeUInt32SizeNoTag;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof IntArrayList) {
            IntArrayList intArrayList = (IntArrayList) list;
            iComputeUInt32SizeNoTag = 0;
            while (i7 < size) {
                iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(intArrayList.getInt(i7));
                i7++;
            }
        } else {
            iComputeUInt32SizeNoTag = 0;
            while (i7 < size) {
                iComputeUInt32SizeNoTag += CodedOutputStream.computeUInt32SizeNoTag(list.get(i7).intValue());
                i7++;
            }
        }
        return iComputeUInt32SizeNoTag;
    }

    static int computeSizeUInt64List(int i7, List<Long> list, boolean z6) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeSizeUInt64ListNoTag = computeSizeUInt64ListNoTag(list);
        return z6 ? CodedOutputStream.computeTagSize(i7) + CodedOutputStream.computeLengthDelimitedFieldSize(iComputeSizeUInt64ListNoTag) : iComputeSizeUInt64ListNoTag + (size * CodedOutputStream.computeTagSize(i7));
    }

    static int computeSizeUInt64ListNoTag(List<Long> list) {
        int iComputeUInt64SizeNoTag;
        int size = list.size();
        int i7 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof LongArrayList) {
            LongArrayList longArrayList = (LongArrayList) list;
            iComputeUInt64SizeNoTag = 0;
            while (i7 < size) {
                iComputeUInt64SizeNoTag += CodedOutputStream.computeUInt64SizeNoTag(longArrayList.getLong(i7));
                i7++;
            }
        } else {
            iComputeUInt64SizeNoTag = 0;
            while (i7 < size) {
                iComputeUInt64SizeNoTag += CodedOutputStream.computeUInt64SizeNoTag(list.get(i7).longValue());
                i7++;
            }
        }
        return iComputeUInt64SizeNoTag;
    }

    static <UT, UB> UB filterUnknownEnumList(int i7, List<Integer> list, Internal.EnumLiteMap<?> enumLiteMap, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        if (enumLiteMap == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i8 = 0;
            for (int i9 = 0; i9 < size; i9++) {
                Integer num = list.get(i9);
                int iIntValue = num.intValue();
                if (enumLiteMap.findValueByNumber(iIntValue) != null) {
                    if (i9 != i8) {
                        list.set(i8, num);
                    }
                    i8++;
                } else {
                    ub = (UB) storeUnknownEnum(i7, iIntValue, ub, unknownFieldSchema);
                }
            }
            if (i8 != size) {
                list.subList(i8, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (enumLiteMap.findValueByNumber(iIntValue2) == null) {
                    ub = (UB) storeUnknownEnum(i7, iIntValue2, ub, unknownFieldSchema);
                    it.remove();
                }
            }
        }
        return ub;
    }

    private static Class<?> getGeneratedMessageClass() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            return null;
        }
    }

    static Object getMapDefaultEntry(Class<?> cls, String str) {
        try {
            java.lang.reflect.Field[] declaredFields = Class.forName(cls.getName() + "$" + toCamelCase(str, true) + "DefaultEntryHolder").getDeclaredFields();
            if (declaredFields.length == 1) {
                return UnsafeUtil.getStaticObject(declaredFields[0]);
            }
            throw new IllegalStateException("Unable to look up map field default entry holder class for " + str + " in " + cls.getName());
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private static UnknownFieldSchema<?, ?> getUnknownFieldSetSchema(boolean z6) {
        try {
            Class<?> unknownFieldSetSchemaClass = getUnknownFieldSetSchemaClass();
            if (unknownFieldSetSchemaClass == null) {
                return null;
            }
            return (UnknownFieldSchema) unknownFieldSetSchemaClass.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z6));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> getUnknownFieldSetSchemaClass() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static <T, FT extends FieldSet.FieldDescriptorLite<FT>> void mergeExtensions(ExtensionSchema<FT> extensionSchema, T t6, T t7) {
        FieldSet<T> extensions = extensionSchema.getExtensions(t7);
        if (extensions.isEmpty()) {
            return;
        }
        extensionSchema.getMutableExtensions(t6).mergeFrom(extensions);
    }

    static <T> void mergeMap(MapFieldSchema mapFieldSchema, T t6, T t7, long j7) {
        UnsafeUtil.putObject(t6, j7, mapFieldSchema.mergeFrom(UnsafeUtil.getObject(t6, j7), UnsafeUtil.getObject(t7, j7)));
    }

    static <T, UT, UB> void mergeUnknownFields(UnknownFieldSchema<UT, UB> unknownFieldSchema, T t6, T t7) {
        unknownFieldSchema.setToMessage(t6, unknownFieldSchema.merge(unknownFieldSchema.getFromMessage(t6), unknownFieldSchema.getFromMessage(t7)));
    }

    public static UnknownFieldSchema<?, ?> proto2UnknownFieldSetSchema() {
        return PROTO2_UNKNOWN_FIELD_SET_SCHEMA;
    }

    public static UnknownFieldSchema<?, ?> proto3UnknownFieldSetSchema() {
        return PROTO3_UNKNOWN_FIELD_SET_SCHEMA;
    }

    public static void requireGeneratedMessage(Class<?> cls) {
        Class<?> cls2;
        if (!GeneratedMessageLite.class.isAssignableFrom(cls) && (cls2 = GENERATED_MESSAGE_CLASS) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean safeEquals(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static boolean shouldUseTableSwitch(int i7, int i8, int i9) {
        if (i8 < 40) {
            return true;
        }
        long j7 = ((long) i8) - ((long) i7);
        long j8 = i9;
        return j7 + 10 <= ((2 * j8) + 3) + ((j8 + 3) * 3);
    }

    static <UT, UB> UB storeUnknownEnum(int i7, int i8, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        if (ub == null) {
            ub = unknownFieldSchema.newBuilder();
        }
        unknownFieldSchema.addVarint(ub, i7, i8);
        return ub;
    }

    static String toCamelCase(String str, boolean z6) {
        StringBuilder sb = new StringBuilder();
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if ('a' > cCharAt || cCharAt > 'z') {
                if ('A' > cCharAt || cCharAt > 'Z') {
                    if ('0' <= cCharAt && cCharAt <= '9') {
                        sb.append(cCharAt);
                    }
                    z6 = true;
                } else if (i7 != 0 || z6) {
                    sb.append(cCharAt);
                } else {
                    sb.append((char) (cCharAt + ' '));
                }
            } else if (z6) {
                sb.append((char) (cCharAt - ' '));
            } else {
                sb.append(cCharAt);
            }
            z6 = false;
        }
        return sb.toString();
    }

    public static UnknownFieldSchema<?, ?> unknownFieldSetLiteSchema() {
        return UNKNOWN_FIELD_SET_LITE_SCHEMA;
    }

    public static void writeBool(int i7, boolean z6, Writer writer) throws IOException {
        if (z6) {
            writer.writeBool(i7, true);
        }
    }

    public static void writeBoolList(int i7, List<Boolean> list, Writer writer, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeBoolList(i7, list, z6);
    }

    public static void writeBytes(int i7, ByteString byteString, Writer writer) throws IOException {
        if (byteString == null || byteString.isEmpty()) {
            return;
        }
        writer.writeBytes(i7, byteString);
    }

    public static void writeBytesList(int i7, List<ByteString> list, Writer writer) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeBytesList(i7, list);
    }

    public static void writeDouble(int i7, double d7, Writer writer) throws IOException {
        if (Double.compare(d7, 0.0d) != 0) {
            writer.writeDouble(i7, d7);
        }
    }

    public static void writeDoubleList(int i7, List<Double> list, Writer writer, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeDoubleList(i7, list, z6);
    }

    public static void writeEnum(int i7, int i8, Writer writer) throws IOException {
        if (i8 != 0) {
            writer.writeEnum(i7, i8);
        }
    }

    public static void writeEnumList(int i7, List<Integer> list, Writer writer, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeEnumList(i7, list, z6);
    }

    public static void writeFixed32(int i7, int i8, Writer writer) throws IOException {
        if (i8 != 0) {
            writer.writeFixed32(i7, i8);
        }
    }

    public static void writeFixed32List(int i7, List<Integer> list, Writer writer, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeFixed32List(i7, list, z6);
    }

    public static void writeFixed64(int i7, long j7, Writer writer) throws IOException {
        if (j7 != 0) {
            writer.writeFixed64(i7, j7);
        }
    }

    public static void writeFixed64List(int i7, List<Long> list, Writer writer, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeFixed64List(i7, list, z6);
    }

    public static void writeFloat(int i7, float f7, Writer writer) throws IOException {
        if (Float.compare(f7, 0.0f) != 0) {
            writer.writeFloat(i7, f7);
        }
    }

    public static void writeFloatList(int i7, List<Float> list, Writer writer, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeFloatList(i7, list, z6);
    }

    public static void writeGroupList(int i7, List<?> list, Writer writer) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeGroupList(i7, list);
    }

    public static void writeInt32(int i7, int i8, Writer writer) throws IOException {
        if (i8 != 0) {
            writer.writeInt32(i7, i8);
        }
    }

    public static void writeInt32List(int i7, List<Integer> list, Writer writer, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeInt32List(i7, list, z6);
    }

    public static void writeInt64(int i7, long j7, Writer writer) throws IOException {
        if (j7 != 0) {
            writer.writeInt64(i7, j7);
        }
    }

    public static void writeInt64List(int i7, List<Long> list, Writer writer, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeInt64List(i7, list, z6);
    }

    public static void writeLazyFieldList(int i7, List<?> list, Writer writer) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            ((LazyFieldLite) it.next()).writeTo(writer, i7);
        }
    }

    public static void writeMessage(int i7, Object obj, Writer writer) throws IOException {
        if (obj != null) {
            writer.writeMessage(i7, obj);
        }
    }

    public static void writeMessageList(int i7, List<?> list, Writer writer) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeMessageList(i7, list);
    }

    public static void writeSFixed32(int i7, int i8, Writer writer) throws IOException {
        if (i8 != 0) {
            writer.writeSFixed32(i7, i8);
        }
    }

    public static void writeSFixed32List(int i7, List<Integer> list, Writer writer, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeSFixed32List(i7, list, z6);
    }

    public static void writeSFixed64(int i7, long j7, Writer writer) throws IOException {
        if (j7 != 0) {
            writer.writeSFixed64(i7, j7);
        }
    }

    public static void writeSFixed64List(int i7, List<Long> list, Writer writer, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeSFixed64List(i7, list, z6);
    }

    public static void writeSInt32(int i7, int i8, Writer writer) throws IOException {
        if (i8 != 0) {
            writer.writeSInt32(i7, i8);
        }
    }

    public static void writeSInt32List(int i7, List<Integer> list, Writer writer, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeSInt32List(i7, list, z6);
    }

    public static void writeSInt64(int i7, long j7, Writer writer) throws IOException {
        if (j7 != 0) {
            writer.writeSInt64(i7, j7);
        }
    }

    public static void writeSInt64List(int i7, List<Long> list, Writer writer, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeSInt64List(i7, list, z6);
    }

    public static void writeString(int i7, Object obj, Writer writer) throws IOException {
        if (obj instanceof String) {
            writeStringInternal(i7, (String) obj, writer);
        } else {
            writeBytes(i7, (ByteString) obj, writer);
        }
    }

    private static void writeStringInternal(int i7, String str, Writer writer) throws IOException {
        if (str == null || str.isEmpty()) {
            return;
        }
        writer.writeString(i7, str);
    }

    public static void writeStringList(int i7, List<String> list, Writer writer) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeStringList(i7, list);
    }

    public static void writeUInt32(int i7, int i8, Writer writer) throws IOException {
        if (i8 != 0) {
            writer.writeUInt32(i7, i8);
        }
    }

    public static void writeUInt32List(int i7, List<Integer> list, Writer writer, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeUInt32List(i7, list, z6);
    }

    public static void writeUInt64(int i7, long j7, Writer writer) throws IOException {
        if (j7 != 0) {
            writer.writeUInt64(i7, j7);
        }
    }

    public static void writeUInt64List(int i7, List<Long> list, Writer writer, boolean z6) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeUInt64List(i7, list, z6);
    }

    public static boolean shouldUseTableSwitch(FieldInfo[] fieldInfoArr) {
        if (fieldInfoArr.length == 0) {
            return false;
        }
        return shouldUseTableSwitch(fieldInfoArr[0].getFieldNumber(), fieldInfoArr[fieldInfoArr.length - 1].getFieldNumber(), fieldInfoArr.length);
    }

    static int computeSizeGroupList(int i7, List<MessageLite> list, Schema schema) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeGroupSize = 0;
        for (int i8 = 0; i8 < size; i8++) {
            iComputeGroupSize += CodedOutputStream.computeGroupSize(i7, list.get(i8), schema);
        }
        return iComputeGroupSize;
    }

    public static void writeGroupList(int i7, List<?> list, Writer writer, Schema schema) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeGroupList(i7, list, schema);
    }

    public static void writeMessageList(int i7, List<?> list, Writer writer, Schema schema) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        writer.writeMessageList(i7, list, schema);
    }

    static int computeSizeMessageList(int i7, List<?> list, Schema schema) {
        int iComputeMessageSizeNoTag;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iComputeTagSize = CodedOutputStream.computeTagSize(i7) * size;
        for (int i8 = 0; i8 < size; i8++) {
            Object obj = list.get(i8);
            if (obj instanceof LazyFieldLite) {
                iComputeMessageSizeNoTag = CodedOutputStream.computeLazyFieldSizeNoTag((LazyFieldLite) obj);
            } else {
                iComputeMessageSizeNoTag = CodedOutputStream.computeMessageSizeNoTag((MessageLite) obj, schema);
            }
            iComputeTagSize += iComputeMessageSizeNoTag;
        }
        return iComputeTagSize;
    }

    static <UT, UB> UB filterUnknownEnumList(int i7, List<Integer> list, Internal.EnumVerifier enumVerifier, UB ub, UnknownFieldSchema<UT, UB> unknownFieldSchema) {
        if (enumVerifier == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i8 = 0;
            for (int i9 = 0; i9 < size; i9++) {
                Integer num = list.get(i9);
                int iIntValue = num.intValue();
                if (enumVerifier.isInRange(iIntValue)) {
                    if (i9 != i8) {
                        list.set(i8, num);
                    }
                    i8++;
                } else {
                    ub = (UB) storeUnknownEnum(i7, iIntValue, ub, unknownFieldSchema);
                }
            }
            if (i8 != size) {
                list.subList(i8, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!enumVerifier.isInRange(iIntValue2)) {
                    ub = (UB) storeUnknownEnum(i7, iIntValue2, ub, unknownFieldSchema);
                    it.remove();
                }
            }
        }
        return ub;
    }
}
