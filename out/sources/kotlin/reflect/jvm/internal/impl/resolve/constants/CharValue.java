package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

/* JADX INFO: loaded from: classes7.dex */
public final class CharValue extends IntegerValueConstant<Character> {
    public CharValue(char c7) {
        super(Character.valueOf(c7));
    }

    private final String c(char c7) {
        if (c7 == '\b') {
            return "\\b";
        }
        if (c7 == '\t') {
            return "\\t";
        }
        if (c7 == '\n') {
            return "\\n";
        }
        if (c7 == '\f') {
            return "\\f";
        }
        if (c7 == '\r') {
            return "\\r";
        }
        return e(c7) ? String.valueOf(c7) : "?";
    }

    private final boolean e(char c7) {
        byte type = (byte) Character.getType(c7);
        return (type == 0 || type == 13 || type == 14 || type == 15 || type == 16 || type == 18 || type == 19) ? false : true;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public SimpleType a(ModuleDescriptor module) {
        Intrinsics.j(module, "module");
        SimpleType simpleTypeU = module.m().u();
        Intrinsics.i(simpleTypeU, "getCharType(...)");
        return simpleTypeU;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    public String toString() {
        String str = String.format("\\u%04X ('%s')", Arrays.copyOf(new Object[]{Integer.valueOf(((Character) b()).charValue()), c(((Character) b()).charValue())}, 2));
        Intrinsics.i(str, "format(...)");
        return str;
    }
}
