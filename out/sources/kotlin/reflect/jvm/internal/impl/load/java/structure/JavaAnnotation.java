package kotlin.reflect.jvm.internal.impl.load.java.structure;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

/* JADX INFO: loaded from: classes7.dex */
public interface JavaAnnotation extends JavaElement {
    JavaClass E();

    ClassId b();

    boolean c();

    Collection getArguments();

    boolean v();
}
