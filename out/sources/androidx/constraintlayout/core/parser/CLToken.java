package androidx.constraintlayout.core.parser;

import com.google.maps.android.BuildConfig;
import com.mapbox.api.directions.v5.DirectionsCriteria;

/* JADX INFO: loaded from: classes.dex */
public class CLToken extends CLElement {
    int index;
    char[] tokenFalse;
    char[] tokenNull;
    char[] tokenTrue;
    Type type;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.parser.CLToken$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type;

        static {
            int[] iArr = new int[Type.values().length];
            $SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type = iArr;
            try {
                iArr[Type.TRUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type[Type.FALSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type[Type.NULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type[Type.UNKNOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    enum Type {
        UNKNOWN,
        TRUE,
        FALSE,
        NULL
    }

    public CLToken(char[] cArr) {
        super(cArr);
        this.index = 0;
        this.type = Type.UNKNOWN;
        this.tokenTrue = "true".toCharArray();
        this.tokenFalse = DirectionsCriteria.OVERVIEW_FALSE.toCharArray();
        this.tokenNull = BuildConfig.TRAVIS.toCharArray();
    }

    public static CLElement allocate(char[] cArr) {
        return new CLToken(cArr);
    }

    public boolean getBoolean() throws CLParsingException {
        Type type = this.type;
        if (type == Type.TRUE) {
            return true;
        }
        if (type == Type.FALSE) {
            return false;
        }
        throw new CLParsingException("this token is not a boolean: <" + content() + ">", this);
    }

    public Type getType() {
        return this.type;
    }

    public boolean isNull() throws CLParsingException {
        if (this.type == Type.NULL) {
            return true;
        }
        throw new CLParsingException("this token is not a null: <" + content() + ">", this);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    protected String toFormattedJSON(int i7, int i8) {
        StringBuilder sb = new StringBuilder();
        addIndent(sb, i7);
        sb.append(content());
        return sb.toString();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    protected String toJSON() {
        if (!CLParser.DEBUG) {
            return content();
        }
        return "<" + content() + ">";
    }

    public boolean validate(char c7, long j7) {
        int i7 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$parser$CLToken$Type[this.type.ordinal()];
        boolean z6 = false;
        if (i7 == 1) {
            char[] cArr = this.tokenTrue;
            int i8 = this.index;
            z6 = cArr[i8] == c7;
            if (z6 && i8 + 1 == cArr.length) {
                setEnd(j7);
            }
        } else if (i7 == 2) {
            char[] cArr2 = this.tokenFalse;
            int i9 = this.index;
            z6 = cArr2[i9] == c7;
            if (z6 && i9 + 1 == cArr2.length) {
                setEnd(j7);
            }
        } else if (i7 == 3) {
            char[] cArr3 = this.tokenNull;
            int i10 = this.index;
            z6 = cArr3[i10] == c7;
            if (z6 && i10 + 1 == cArr3.length) {
                setEnd(j7);
            }
        } else if (i7 == 4) {
            char[] cArr4 = this.tokenTrue;
            int i11 = this.index;
            if (cArr4[i11] == c7) {
                this.type = Type.TRUE;
            } else if (this.tokenFalse[i11] == c7) {
                this.type = Type.FALSE;
            } else if (this.tokenNull[i11] == c7) {
                this.type = Type.NULL;
            }
            z6 = true;
        }
        this.index++;
        return z6;
    }
}
