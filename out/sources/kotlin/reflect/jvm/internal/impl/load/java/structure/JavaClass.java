package kotlin.reflect.jvm.internal.impl.load.java.structure;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes7.dex */
public interface JavaClass extends JavaClassifier, JavaModifierListOwner, JavaTypeParameterListOwner {
    Collection A();

    boolean B();

    boolean C();

    boolean F();

    boolean G();

    boolean J();

    FqName d();

    Collection e();

    Collection getFields();

    JavaClass h();

    boolean k();

    Collection l();

    Collection q();

    Collection r();

    Sequence s();

    LightClassOriginKind x();
}
