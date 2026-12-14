package com.google.api.client.json;

import com.google.api.client.util.Beta;
import com.google.api.client.util.ClassInfo;
import com.google.api.client.util.Data;
import com.google.api.client.util.FieldInfo;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Sets;
import com.google.api.client.util.Types;
import com.mapbox.search.result.SearchAddress;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes5.dex */
public abstract class JsonParser {
    private static WeakHashMap<Class<?>, Field> cachedTypemapFields = new WeakHashMap<>();
    private static final Lock lock = new ReentrantLock();

    /* JADX INFO: renamed from: com.google.api.client.json.JsonParser$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$api$client$json$JsonToken;

        static {
            int[] iArr = new int[JsonToken.values().length];
            $SwitchMap$com$google$api$client$json$JsonToken = iArr;
            try {
                iArr[JsonToken.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.START_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.END_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.FIELD_NAME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.END_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_TRUE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_FALSE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_NUMBER_INT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_STRING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$google$api$client$json$JsonToken[JsonToken.VALUE_NULL.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    private static Field getCachedTypemapFieldFor(Class<?> cls) {
        Field field = null;
        if (cls == null) {
            return null;
        }
        Lock lock2 = lock;
        lock2.lock();
        try {
            if (cachedTypemapFields.containsKey(cls)) {
                Field field2 = cachedTypemapFields.get(cls);
                lock2.unlock();
                return field2;
            }
            Iterator<FieldInfo> it = ClassInfo.of(cls).getFieldInfos().iterator();
            while (it.hasNext()) {
                Field field3 = it.next().getField();
                JsonPolymorphicTypeMap jsonPolymorphicTypeMap = (JsonPolymorphicTypeMap) field3.getAnnotation(JsonPolymorphicTypeMap.class);
                if (jsonPolymorphicTypeMap != null) {
                    Preconditions.checkArgument(field == null, "Class contains more than one field with @JsonPolymorphicTypeMap annotation: %s", cls);
                    Preconditions.checkArgument(Data.isPrimitive(field3.getType()), "Field which has the @JsonPolymorphicTypeMap, %s, is not a supported type: %s", cls, field3.getType());
                    JsonPolymorphicTypeMap.TypeDef[] typeDefArrTypeDefinitions = jsonPolymorphicTypeMap.typeDefinitions();
                    HashSet hashSetNewHashSet = Sets.newHashSet();
                    Preconditions.checkArgument(typeDefArrTypeDefinitions.length > 0, "@JsonPolymorphicTypeMap must have at least one @TypeDef");
                    for (JsonPolymorphicTypeMap.TypeDef typeDef : typeDefArrTypeDefinitions) {
                        Preconditions.checkArgument(hashSetNewHashSet.add(typeDef.key()), "Class contains two @TypeDef annotations with identical key: %s", typeDef.key());
                    }
                    field = field3;
                }
            }
            cachedTypemapFields.put(cls, field);
            lock.unlock();
            return field;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    private void parseMap(Field field, Map<String, Object> map, Type type, ArrayList<Type> arrayList, CustomizeJsonParser customizeJsonParser) throws IOException {
        JsonToken jsonTokenStartParsingObjectOrArray = startParsingObjectOrArray();
        while (jsonTokenStartParsingObjectOrArray == JsonToken.FIELD_NAME) {
            String text = getText();
            nextToken();
            if (customizeJsonParser != null && customizeJsonParser.stopAt(map, text)) {
                return;
            }
            map.put(text, parseValue(field, type, arrayList, map, customizeJsonParser, true));
            jsonTokenStartParsingObjectOrArray = nextToken();
        }
    }

    /* JADX WARN: Code duplicated, block: B:200:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:201:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:204:0x02c9 A[Catch: IllegalArgumentException -> 0x005d, TryCatch #0 {IllegalArgumentException -> 0x005d, blocks: (B:14:0x0025, B:17:0x003c, B:18:0x005c, B:22:0x0062, B:26:0x006a, B:28:0x0071, B:30:0x0079, B:32:0x007f, B:34:0x008c, B:36:0x0092, B:38:0x009f, B:41:0x00aa, B:44:0x00b4, B:48:0x00bc, B:51:0x00cc, B:55:0x00d4, B:57:0x00db, B:62:0x00e9, B:66:0x00f2, B:71:0x00fc, B:76:0x0105, B:81:0x010e, B:86:0x0117, B:91:0x0120, B:94:0x0125, B:95:0x0145, B:96:0x0146, B:98:0x014f, B:100:0x0158, B:102:0x0161, B:104:0x016a, B:106:0x0173, B:108:0x017c, B:111:0x0183, B:114:0x0189, B:118:0x0193, B:120:0x01a0, B:121:0x01a3, B:123:0x01a6, B:127:0x01b0, B:131:0x01b8, B:134:0x01c5, B:137:0x01cd, B:139:0x01d3, B:144:0x01e6, B:146:0x01f5, B:141:0x01da, B:143:0x01e2, B:149:0x01ff, B:151:0x020f, B:155:0x0219, B:158:0x0221, B:163:0x022c, B:170:0x0242, B:172:0x0248, B:174:0x024d, B:176:0x0255, B:178:0x025b, B:181:0x0264, B:183:0x0270, B:185:0x0275, B:188:0x027b, B:192:0x028b, B:194:0x02a4, B:196:0x02b0, B:198:0x02b6, B:202:0x02bd, B:204:0x02c9, B:206:0x02d3, B:205:0x02ce, B:168:0x0239, B:169:0x023e), top: B:217:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x02ce A[Catch: IllegalArgumentException -> 0x005d, TryCatch #0 {IllegalArgumentException -> 0x005d, blocks: (B:14:0x0025, B:17:0x003c, B:18:0x005c, B:22:0x0062, B:26:0x006a, B:28:0x0071, B:30:0x0079, B:32:0x007f, B:34:0x008c, B:36:0x0092, B:38:0x009f, B:41:0x00aa, B:44:0x00b4, B:48:0x00bc, B:51:0x00cc, B:55:0x00d4, B:57:0x00db, B:62:0x00e9, B:66:0x00f2, B:71:0x00fc, B:76:0x0105, B:81:0x010e, B:86:0x0117, B:91:0x0120, B:94:0x0125, B:95:0x0145, B:96:0x0146, B:98:0x014f, B:100:0x0158, B:102:0x0161, B:104:0x016a, B:106:0x0173, B:108:0x017c, B:111:0x0183, B:114:0x0189, B:118:0x0193, B:120:0x01a0, B:121:0x01a3, B:123:0x01a6, B:127:0x01b0, B:131:0x01b8, B:134:0x01c5, B:137:0x01cd, B:139:0x01d3, B:144:0x01e6, B:146:0x01f5, B:141:0x01da, B:143:0x01e2, B:149:0x01ff, B:151:0x020f, B:155:0x0219, B:158:0x0221, B:163:0x022c, B:170:0x0242, B:172:0x0248, B:174:0x024d, B:176:0x0255, B:178:0x025b, B:181:0x0264, B:183:0x0270, B:185:0x0275, B:188:0x027b, B:192:0x028b, B:194:0x02a4, B:196:0x02b0, B:198:0x02b6, B:202:0x02bd, B:204:0x02c9, B:206:0x02d3, B:205:0x02ce, B:168:0x0239, B:169:0x023e), top: B:217:0x0025 }] */
    private final Object parseValue(Field field, Type type, ArrayList<Type> arrayList, Object obj, CustomizeJsonParser customizeJsonParser, boolean z6) throws IOException {
        Type type2;
        String strValueOf;
        String str;
        Type typeResolveWildcardTypeOrTypeVariable = Data.resolveWildcardTypeOrTypeVariable(arrayList, type);
        Type typeRef = null;
        Class<?> rawClass = typeResolveWildcardTypeOrTypeVariable instanceof Class ? (Class) typeResolveWildcardTypeOrTypeVariable : null;
        if (typeResolveWildcardTypeOrTypeVariable instanceof ParameterizedType) {
            rawClass = Types.getRawClass((ParameterizedType) typeResolveWildcardTypeOrTypeVariable);
        }
        if (rawClass == Void.class) {
            skipChildren();
            return null;
        }
        JsonToken currentToken = getCurrentToken();
        try {
            boolean z7 = true;
            switch (AnonymousClass1.$SwitchMap$com$google$api$client$json$JsonToken[getCurrentToken().ordinal()]) {
                case 1:
                case 4:
                case 5:
                    Preconditions.checkArgument(!Types.isArray(typeResolveWildcardTypeOrTypeVariable), "expected object or map type but got %s", typeResolveWildcardTypeOrTypeVariable);
                    Field cachedTypemapFieldFor = z6 ? getCachedTypemapFieldFor(rawClass) : null;
                    Object objNewInstanceForObject = (rawClass == null || customizeJsonParser == null) ? null : customizeJsonParser.newInstanceForObject(obj, rawClass);
                    boolean z8 = rawClass != null && Types.isAssignableToOrFrom(rawClass, Map.class);
                    if (cachedTypemapFieldFor != null) {
                        objNewInstanceForObject = new GenericJson();
                    } else if (objNewInstanceForObject == null) {
                        objNewInstanceForObject = (z8 || rawClass == null) ? Data.newMapInstance(rawClass) : Types.newInstance(rawClass);
                    }
                    int size = arrayList.size();
                    if (typeResolveWildcardTypeOrTypeVariable != null) {
                        arrayList.add(typeResolveWildcardTypeOrTypeVariable);
                    }
                    if (z8 && !GenericData.class.isAssignableFrom(rawClass)) {
                        Type mapValueParameter = Map.class.isAssignableFrom(rawClass) ? Types.getMapValueParameter(typeResolveWildcardTypeOrTypeVariable) : null;
                        if (mapValueParameter != null) {
                            parseMap(field, (Map) objNewInstanceForObject, mapValueParameter, arrayList, customizeJsonParser);
                            return objNewInstanceForObject;
                        }
                    }
                    parse(arrayList, objNewInstanceForObject, customizeJsonParser);
                    if (typeResolveWildcardTypeOrTypeVariable != null) {
                        arrayList.remove(size);
                    }
                    if (cachedTypemapFieldFor == null) {
                        return objNewInstanceForObject;
                    }
                    Object obj2 = ((GenericJson) objNewInstanceForObject).get(cachedTypemapFieldFor.getName());
                    Preconditions.checkArgument(obj2 != null, "No value specified for @JsonPolymorphicTypeMap field");
                    String string = obj2.toString();
                    for (JsonPolymorphicTypeMap.TypeDef typeDef : ((JsonPolymorphicTypeMap) cachedTypemapFieldFor.getAnnotation(JsonPolymorphicTypeMap.class)).typeDefinitions()) {
                        if (typeDef.key().equals(string)) {
                            typeRef = typeDef.ref();
                            type2 = typeRef;
                            if (type2 != null) {
                                z7 = false;
                            }
                            strValueOf = String.valueOf(string);
                            if (strValueOf.length() != 0) {
                                str = "No TypeDef annotation found with key: ".concat(strValueOf);
                            } else {
                                str = new String("No TypeDef annotation found with key: ");
                            }
                            Preconditions.checkArgument(z7, str);
                            JsonFactory factory = getFactory();
                            JsonParser jsonParserCreateJsonParser = factory.createJsonParser(factory.toString(objNewInstanceForObject));
                            jsonParserCreateJsonParser.startParsing();
                            return jsonParserCreateJsonParser.parseValue(field, type2, arrayList, null, null, false);
                        }
                    }
                    type2 = typeRef;
                    if (type2 != null) {
                        z7 = false;
                    }
                    strValueOf = String.valueOf(string);
                    if (strValueOf.length() != 0) {
                        str = "No TypeDef annotation found with key: ".concat(strValueOf);
                    } else {
                        str = new String("No TypeDef annotation found with key: ");
                    }
                    Preconditions.checkArgument(z7, str);
                    JsonFactory factory2 = getFactory();
                    JsonParser jsonParserCreateJsonParser2 = factory2.createJsonParser(factory2.toString(objNewInstanceForObject));
                    jsonParserCreateJsonParser2.startParsing();
                    return jsonParserCreateJsonParser2.parseValue(field, type2, arrayList, null, null, false);
                case 2:
                case 3:
                    boolean zIsArray = Types.isArray(typeResolveWildcardTypeOrTypeVariable);
                    if (typeResolveWildcardTypeOrTypeVariable != null && !zIsArray && (rawClass == null || !Types.isAssignableToOrFrom(rawClass, Collection.class))) {
                        z7 = false;
                    }
                    Preconditions.checkArgument(z7, "expected collection or array type but got %s", typeResolveWildcardTypeOrTypeVariable);
                    Collection<Object> collectionNewInstanceForArray = (customizeJsonParser == null || field == null) ? null : customizeJsonParser.newInstanceForArray(obj, field);
                    if (collectionNewInstanceForArray == null) {
                        collectionNewInstanceForArray = Data.newCollectionInstance(typeResolveWildcardTypeOrTypeVariable);
                    }
                    if (zIsArray) {
                        typeRef = Types.getArrayComponentType(typeResolveWildcardTypeOrTypeVariable);
                    } else if (rawClass != null && Iterable.class.isAssignableFrom(rawClass)) {
                        typeRef = Types.getIterableParameter(typeResolveWildcardTypeOrTypeVariable);
                    }
                    Type typeResolveWildcardTypeOrTypeVariable2 = Data.resolveWildcardTypeOrTypeVariable(arrayList, typeRef);
                    parseArray(field, collectionNewInstanceForArray, typeResolveWildcardTypeOrTypeVariable2, arrayList, customizeJsonParser);
                    return zIsArray ? Types.toArray(collectionNewInstanceForArray, Types.getRawArrayComponentType(arrayList, typeResolveWildcardTypeOrTypeVariable2)) : collectionNewInstanceForArray;
                case 6:
                case 7:
                    if (typeResolveWildcardTypeOrTypeVariable != null && rawClass != Boolean.TYPE && (rawClass == null || !rawClass.isAssignableFrom(Boolean.class))) {
                        z7 = false;
                    }
                    Preconditions.checkArgument(z7, "expected type Boolean or boolean but got %s", typeResolveWildcardTypeOrTypeVariable);
                    return currentToken == JsonToken.VALUE_TRUE ? Boolean.TRUE : Boolean.FALSE;
                case 8:
                case 9:
                    if (field != null && field.getAnnotation(JsonString.class) != null) {
                        z7 = false;
                    }
                    Preconditions.checkArgument(z7, "number type formatted as a JSON number cannot use @JsonString annotation");
                    if (rawClass != null && !rawClass.isAssignableFrom(BigDecimal.class)) {
                        if (rawClass == BigInteger.class) {
                            return getBigIntegerValue();
                        }
                        if (rawClass != Double.class && rawClass != Double.TYPE) {
                            if (rawClass != Long.class && rawClass != Long.TYPE) {
                                if (rawClass != Float.class && rawClass != Float.TYPE) {
                                    if (rawClass != Integer.class && rawClass != Integer.TYPE) {
                                        if (rawClass != Short.class && rawClass != Short.TYPE) {
                                            if (rawClass != Byte.class && rawClass != Byte.TYPE) {
                                                String strValueOf2 = String.valueOf(typeResolveWildcardTypeOrTypeVariable);
                                                StringBuilder sb = new StringBuilder(strValueOf2.length() + 30);
                                                sb.append("expected numeric type but got ");
                                                sb.append(strValueOf2);
                                                throw new IllegalArgumentException(sb.toString());
                                            }
                                            return Byte.valueOf(getByteValue());
                                        }
                                        return Short.valueOf(getShortValue());
                                    }
                                    return Integer.valueOf(getIntValue());
                                }
                                return Float.valueOf(getFloatValue());
                            }
                            return Long.valueOf(getLongValue());
                        }
                        return Double.valueOf(getDoubleValue());
                    }
                    return getDecimalValue();
                case 10:
                    if (rawClass != null && Number.class.isAssignableFrom(rawClass) && (field == null || field.getAnnotation(JsonString.class) == null)) {
                        z7 = false;
                    }
                    Preconditions.checkArgument(z7, "number field formatted as a JSON string must use the @JsonString annotation");
                    return Data.parsePrimitiveValue(typeResolveWildcardTypeOrTypeVariable, getText());
                case 11:
                    if (rawClass != null && rawClass.isPrimitive()) {
                        z7 = false;
                    }
                    Preconditions.checkArgument(z7, "primitive number field but found a JSON null");
                    if (rawClass != null && (rawClass.getModifiers() & 1536) != 0) {
                        if (Types.isAssignableToOrFrom(rawClass, Collection.class)) {
                            return Data.nullOf(Data.newCollectionInstance(typeResolveWildcardTypeOrTypeVariable).getClass());
                        }
                        if (Types.isAssignableToOrFrom(rawClass, Map.class)) {
                            return Data.nullOf(Data.newMapInstance(rawClass).getClass());
                        }
                    }
                    return Data.nullOf(Types.getRawArrayComponentType(arrayList, typeResolveWildcardTypeOrTypeVariable));
                default:
                    String strValueOf3 = String.valueOf(currentToken);
                    StringBuilder sb2 = new StringBuilder(strValueOf3.length() + 27);
                    sb2.append("unexpected JSON node type: ");
                    sb2.append(strValueOf3);
                    throw new IllegalArgumentException(sb2.toString());
            }
        } catch (IllegalArgumentException e7) {
            StringBuilder sb3 = new StringBuilder();
            String currentName = getCurrentName();
            if (currentName != null) {
                sb3.append("key ");
                sb3.append(currentName);
            }
            if (field != null) {
                if (currentName != null) {
                    sb3.append(SearchAddress.SEPARATOR);
                }
                sb3.append("field ");
                sb3.append(field);
            }
            throw new IllegalArgumentException(sb3.toString(), e7);
        }
    }

    private JsonToken startParsing() throws IOException {
        JsonToken currentToken = getCurrentToken();
        if (currentToken == null) {
            currentToken = nextToken();
        }
        Preconditions.checkArgument(currentToken != null, "no JSON input found");
        return currentToken;
    }

    private JsonToken startParsingObjectOrArray() throws IOException {
        JsonToken jsonTokenStartParsing = startParsing();
        int i7 = AnonymousClass1.$SwitchMap$com$google$api$client$json$JsonToken[jsonTokenStartParsing.ordinal()];
        boolean z6 = true;
        if (i7 != 1) {
            return i7 != 2 ? jsonTokenStartParsing : nextToken();
        }
        JsonToken jsonTokenNextToken = nextToken();
        if (jsonTokenNextToken != JsonToken.FIELD_NAME && jsonTokenNextToken != JsonToken.END_OBJECT) {
            z6 = false;
        }
        Preconditions.checkArgument(z6, jsonTokenNextToken);
        return jsonTokenNextToken;
    }

    public abstract void close() throws IOException;

    public abstract BigInteger getBigIntegerValue() throws IOException;

    public abstract byte getByteValue() throws IOException;

    public abstract String getCurrentName() throws IOException;

    public abstract JsonToken getCurrentToken();

    public abstract BigDecimal getDecimalValue() throws IOException;

    public abstract double getDoubleValue() throws IOException;

    public abstract JsonFactory getFactory();

    public abstract float getFloatValue() throws IOException;

    public abstract int getIntValue() throws IOException;

    public abstract long getLongValue() throws IOException;

    public abstract short getShortValue() throws IOException;

    public abstract String getText() throws IOException;

    public abstract JsonToken nextToken() throws IOException;

    public final <T> T parse(Class<T> cls) throws IOException {
        return (T) parse((Class) cls, (CustomizeJsonParser) null);
    }

    public final <T> T parseAndClose(Class<T> cls) throws IOException {
        return (T) parseAndClose((Class) cls, (CustomizeJsonParser) null);
    }

    public final <T> Collection<T> parseArray(Class<?> cls, Class<T> cls2) throws IOException {
        return parseArray(cls, cls2, (CustomizeJsonParser) null);
    }

    public final <T> Collection<T> parseArrayAndClose(Class<?> cls, Class<T> cls2) throws IOException {
        return parseArrayAndClose(cls, cls2, (CustomizeJsonParser) null);
    }

    public abstract JsonParser skipChildren() throws IOException;

    public final void skipToKey(String str) throws IOException {
        skipToKey(Collections.singleton(str));
    }

    @Beta
    public final <T> T parse(Class<T> cls, CustomizeJsonParser customizeJsonParser) throws IOException {
        return (T) parse((Type) cls, false, customizeJsonParser);
    }

    @Beta
    public final <T> T parseAndClose(Class<T> cls, CustomizeJsonParser customizeJsonParser) throws IOException {
        try {
            return (T) parse((Class) cls, customizeJsonParser);
        } finally {
            close();
        }
    }

    @Beta
    public final <T> Collection<T> parseArray(Class<?> cls, Class<T> cls2, CustomizeJsonParser customizeJsonParser) throws IOException {
        Collection<T> collection = (Collection<T>) Data.newCollectionInstance(cls);
        parseArray(collection, cls2, customizeJsonParser);
        return collection;
    }

    @Beta
    public final <T> Collection<T> parseArrayAndClose(Class<?> cls, Class<T> cls2, CustomizeJsonParser customizeJsonParser) throws IOException {
        try {
            return parseArray(cls, cls2, customizeJsonParser);
        } finally {
            close();
        }
    }

    public final String skipToKey(Set<String> set) throws IOException {
        JsonToken jsonTokenStartParsingObjectOrArray = startParsingObjectOrArray();
        while (jsonTokenStartParsingObjectOrArray == JsonToken.FIELD_NAME) {
            String text = getText();
            nextToken();
            if (set.contains(text)) {
                return text;
            }
            skipChildren();
            jsonTokenStartParsingObjectOrArray = nextToken();
        }
        return null;
    }

    public Object parse(Type type, boolean z6) throws IOException {
        return parse(type, z6, (CustomizeJsonParser) null);
    }

    @Beta
    public Object parse(Type type, boolean z6, CustomizeJsonParser customizeJsonParser) throws IOException {
        try {
            if (!Void.class.equals(type)) {
                startParsing();
            }
            return parseValue(null, type, new ArrayList<>(), null, customizeJsonParser, true);
        } finally {
            if (z6) {
                close();
            }
        }
    }

    public final void parseAndClose(Object obj) throws IOException {
        parseAndClose(obj, (CustomizeJsonParser) null);
    }

    public final <T> void parseArray(Collection<? super T> collection, Class<T> cls) throws IOException {
        parseArray(collection, cls, (CustomizeJsonParser) null);
    }

    public final <T> void parseArrayAndClose(Collection<? super T> collection, Class<T> cls) throws IOException {
        parseArrayAndClose(collection, cls, (CustomizeJsonParser) null);
    }

    @Beta
    public final void parseAndClose(Object obj, CustomizeJsonParser customizeJsonParser) throws IOException {
        try {
            parse(obj, customizeJsonParser);
        } finally {
            close();
        }
    }

    @Beta
    public final <T> void parseArray(Collection<? super T> collection, Class<T> cls, CustomizeJsonParser customizeJsonParser) throws IOException {
        parseArray(null, collection, cls, new ArrayList<>(), customizeJsonParser);
    }

    @Beta
    public final <T> void parseArrayAndClose(Collection<? super T> collection, Class<T> cls, CustomizeJsonParser customizeJsonParser) throws IOException {
        try {
            parseArray(collection, cls, customizeJsonParser);
        } finally {
            close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> void parseArray(Field field, Collection<T> collection, Type type, ArrayList<Type> arrayList, CustomizeJsonParser customizeJsonParser) throws IOException {
        JsonToken jsonTokenStartParsingObjectOrArray = startParsingObjectOrArray();
        while (jsonTokenStartParsingObjectOrArray != JsonToken.END_ARRAY) {
            collection.add(parseValue(field, type, arrayList, collection, customizeJsonParser, true));
            jsonTokenStartParsingObjectOrArray = nextToken();
        }
    }

    public final void parse(Object obj) throws IOException {
        parse(obj, (CustomizeJsonParser) null);
    }

    @Beta
    public final void parse(Object obj, CustomizeJsonParser customizeJsonParser) throws IOException {
        ArrayList<Type> arrayList = new ArrayList<>();
        arrayList.add(obj.getClass());
        parse(arrayList, obj, customizeJsonParser);
    }

    private void parse(ArrayList<Type> arrayList, Object obj, CustomizeJsonParser customizeJsonParser) throws IOException {
        if (obj instanceof GenericJson) {
            ((GenericJson) obj).setFactory(getFactory());
        }
        JsonToken jsonTokenStartParsingObjectOrArray = startParsingObjectOrArray();
        Class<?> cls = obj.getClass();
        ClassInfo classInfoOf = ClassInfo.of(cls);
        boolean zIsAssignableFrom = GenericData.class.isAssignableFrom(cls);
        if (!zIsAssignableFrom && Map.class.isAssignableFrom(cls)) {
            parseMap(null, (Map) obj, Types.getMapValueParameter(cls), arrayList, customizeJsonParser);
            return;
        }
        while (jsonTokenStartParsingObjectOrArray == JsonToken.FIELD_NAME) {
            String text = getText();
            nextToken();
            if (customizeJsonParser != null && customizeJsonParser.stopAt(obj, text)) {
                return;
            }
            FieldInfo fieldInfo = classInfoOf.getFieldInfo(text);
            if (fieldInfo != null) {
                if (fieldInfo.isFinal() && !fieldInfo.isPrimitive()) {
                    throw new IllegalArgumentException("final array/object fields are not supported");
                }
                Field field = fieldInfo.getField();
                int size = arrayList.size();
                arrayList.add(field.getGenericType());
                Object value = parseValue(field, fieldInfo.getGenericType(), arrayList, obj, customizeJsonParser, true);
                arrayList.remove(size);
                fieldInfo.setValue(obj, value);
            } else if (zIsAssignableFrom) {
                ((GenericData) obj).set(text, parseValue(null, null, arrayList, obj, customizeJsonParser, true));
            } else {
                if (customizeJsonParser != null) {
                    customizeJsonParser.handleUnrecognizedKey(obj, text);
                }
                skipChildren();
            }
            jsonTokenStartParsingObjectOrArray = nextToken();
        }
    }
}
