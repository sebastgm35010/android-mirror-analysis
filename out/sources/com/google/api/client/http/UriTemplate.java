package com.google.api.client.http;

import com.google.api.client.util.Data;
import com.google.api.client.util.FieldInfo;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Types;
import com.google.api.client.util.escape.CharEscapers;
import com.huawei.hms.framework.common.ContainerUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import net.easyconn.carman.utils.FileUtils;

/* JADX INFO: loaded from: classes5.dex */
public class UriTemplate {
    private static final String COMPOSITE_NON_EXPLODE_JOINER = ",";
    static final Map<Character, CompositeOutput> COMPOSITE_PREFIXES = new HashMap();

    private enum CompositeOutput {
        PLUS('+', "", UriTemplate.COMPOSITE_NON_EXPLODE_JOINER, false, true),
        HASH('#', "#", UriTemplate.COMPOSITE_NON_EXPLODE_JOINER, false, true),
        DOT('.', FileUtils.FILE_EXTENSION_SEPARATOR, FileUtils.FILE_EXTENSION_SEPARATOR, false, false),
        FORWARD_SLASH('/', "/", "/", false, false),
        SEMI_COLON(';', ";", ";", true, false),
        QUERY('?', "?", ContainerUtils.FIELD_DELIMITER, true, false),
        AMP('&', ContainerUtils.FIELD_DELIMITER, ContainerUtils.FIELD_DELIMITER, true, false),
        SIMPLE(null, "", UriTemplate.COMPOSITE_NON_EXPLODE_JOINER, false, false);

        private final String explodeJoiner;
        private final String outputPrefix;
        private final Character propertyPrefix;
        private final boolean requiresVarAssignment;
        private final boolean reservedExpansion;

        CompositeOutput(Character ch, String str, String str2, boolean z6, boolean z7) {
            this.propertyPrefix = ch;
            this.outputPrefix = (String) Preconditions.checkNotNull(str);
            this.explodeJoiner = (String) Preconditions.checkNotNull(str2);
            this.requiresVarAssignment = z6;
            this.reservedExpansion = z7;
            if (ch != null) {
                UriTemplate.COMPOSITE_PREFIXES.put(ch, this);
            }
        }

        String getEncodedValue(String str) {
            return this.reservedExpansion ? CharEscapers.escapeUriPath(str) : CharEscapers.escapeUri(str);
        }

        String getExplodeJoiner() {
            return this.explodeJoiner;
        }

        String getOutputPrefix() {
            return this.outputPrefix;
        }

        boolean getReservedExpansion() {
            return this.reservedExpansion;
        }

        int getVarNameStartIndex() {
            return this.propertyPrefix == null ? 0 : 1;
        }

        boolean requiresVarAssignment() {
            return this.requiresVarAssignment;
        }
    }

    static {
        CompositeOutput.values();
    }

    public static String expand(String str, String str2, Object obj, boolean z6) {
        String strConcat;
        if (str2.startsWith("/")) {
            GenericUrl genericUrl = new GenericUrl(str);
            genericUrl.setRawPath(null);
            String strValueOf = String.valueOf(genericUrl.build());
            if (str2.length() != 0) {
                strConcat = strValueOf.concat(str2);
                str2 = strConcat;
            } else {
                str2 = new String(strValueOf);
            }
        } else if (!str2.startsWith("http://") && !str2.startsWith("https://")) {
            String strValueOf2 = String.valueOf(str);
            if (str2.length() != 0) {
                strConcat = strValueOf2.concat(str2);
                str2 = strConcat;
            } else {
                str2 = new String(strValueOf2);
            }
        }
        return expand(str2, obj, z6);
    }

    static CompositeOutput getCompositeOutput(String str) {
        CompositeOutput compositeOutput = COMPOSITE_PREFIXES.get(Character.valueOf(str.charAt(0)));
        return compositeOutput == null ? CompositeOutput.SIMPLE : compositeOutput;
    }

    private static String getListPropertyValue(String str, Iterator<?> it, boolean z6, CompositeOutput compositeOutput) {
        String explodeJoiner;
        if (!it.hasNext()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(compositeOutput.getOutputPrefix());
        if (z6) {
            explodeJoiner = compositeOutput.getExplodeJoiner();
        } else {
            if (compositeOutput.requiresVarAssignment()) {
                sb.append(CharEscapers.escapeUriPath(str));
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            }
            explodeJoiner = COMPOSITE_NON_EXPLODE_JOINER;
        }
        while (it.hasNext()) {
            if (z6 && compositeOutput.requiresVarAssignment()) {
                sb.append(CharEscapers.escapeUriPath(str));
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            }
            sb.append(compositeOutput.getEncodedValue(it.next().toString()));
            if (it.hasNext()) {
                sb.append(explodeJoiner);
            }
        }
        return sb.toString();
    }

    private static Map<String, Object> getMap(Object obj) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : Data.mapOf(obj).entrySet()) {
            Object value = entry.getValue();
            if (value != null && !Data.isNull(value)) {
                linkedHashMap.put(entry.getKey(), value);
            }
        }
        return linkedHashMap;
    }

    private static String getMapPropertyValue(String str, Map<String, Object> map, boolean z6, CompositeOutput compositeOutput) {
        String explodeJoiner;
        if (map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(compositeOutput.getOutputPrefix());
        String str2 = ContainerUtils.KEY_VALUE_DELIMITER;
        if (z6) {
            explodeJoiner = compositeOutput.getExplodeJoiner();
        } else {
            if (compositeOutput.requiresVarAssignment()) {
                sb.append(CharEscapers.escapeUriPath(str));
                sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
            }
            str2 = COMPOSITE_NON_EXPLODE_JOINER;
            explodeJoiner = COMPOSITE_NON_EXPLODE_JOINER;
        }
        Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Object> next = it.next();
            String encodedValue = compositeOutput.getEncodedValue(next.getKey());
            String encodedValue2 = compositeOutput.getEncodedValue(next.getValue().toString());
            sb.append(encodedValue);
            sb.append(str2);
            sb.append(encodedValue2);
            if (it.hasNext()) {
                sb.append(explodeJoiner);
            }
        }
        return sb.toString();
    }

    public static String expand(String str, Object obj, boolean z6) {
        Object listPropertyValue;
        Map<String, Object> map = getMap(obj);
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        int i7 = 0;
        while (i7 < length) {
            int iIndexOf = str.indexOf(123, i7);
            if (iIndexOf == -1) {
                if (i7 == 0 && !z6) {
                    return str;
                }
                sb.append(str.substring(i7));
                break;
            }
            sb.append(str.substring(i7, iIndexOf));
            int iIndexOf2 = str.indexOf(125, iIndexOf + 2);
            String strSubstring = str.substring(iIndexOf + 1, iIndexOf2);
            i7 = iIndexOf2 + 1;
            boolean zEndsWith = strSubstring.endsWith("*");
            CompositeOutput compositeOutput = getCompositeOutput(strSubstring);
            int varNameStartIndex = compositeOutput.getVarNameStartIndex();
            int length2 = strSubstring.length();
            if (zEndsWith) {
                length2--;
            }
            String strSubstring2 = strSubstring.substring(varNameStartIndex, length2);
            Object objRemove = map.remove(strSubstring2);
            if (objRemove != null) {
                if (objRemove instanceof Iterator) {
                    listPropertyValue = getListPropertyValue(strSubstring2, (Iterator) objRemove, zEndsWith, compositeOutput);
                } else if (!(objRemove instanceof Iterable) && !objRemove.getClass().isArray()) {
                    if (objRemove.getClass().isEnum()) {
                        String name = FieldInfo.of((Enum<?>) objRemove).getName();
                        if (name != null) {
                            objRemove = CharEscapers.escapeUriPath(name);
                        }
                        listPropertyValue = objRemove;
                    } else if (!Data.isValueOfPrimitiveType(objRemove)) {
                        listPropertyValue = getMapPropertyValue(strSubstring2, getMap(objRemove), zEndsWith, compositeOutput);
                    } else if (compositeOutput.getReservedExpansion()) {
                        listPropertyValue = CharEscapers.escapeUriPathWithoutReserved(objRemove.toString());
                    } else {
                        listPropertyValue = CharEscapers.escapeUriPath(objRemove.toString());
                    }
                } else {
                    listPropertyValue = getListPropertyValue(strSubstring2, Types.iterableOf(objRemove).iterator(), zEndsWith, compositeOutput);
                }
                sb.append(listPropertyValue);
            }
        }
        if (z6) {
            GenericUrl.addQueryParams(map.entrySet(), sb);
        }
        return sb.toString();
    }
}
