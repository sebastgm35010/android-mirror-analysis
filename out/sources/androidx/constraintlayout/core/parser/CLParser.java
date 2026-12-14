package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class CLParser {
    static boolean DEBUG = false;
    private boolean hasComment = false;
    private int lineNumber;
    private String mContent;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.parser.CLParser$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE;

        static {
            int[] iArr = new int[TYPE.values().length];
            $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE = iArr;
            try {
                iArr[TYPE.OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[TYPE.ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[TYPE.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[TYPE.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[TYPE.KEY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[TYPE.TOKEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    enum TYPE {
        UNKNOWN,
        OBJECT,
        ARRAY,
        NUMBER,
        STRING,
        KEY,
        TOKEN
    }

    public CLParser(String str) {
        this.mContent = str;
    }

    private CLElement createElement(CLElement cLElement, int i7, TYPE type, boolean z6, char[] cArr) {
        CLElement cLElementAllocate;
        if (DEBUG) {
            System.out.println("CREATE " + type + " at " + cArr[i7]);
        }
        switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$core$parser$CLParser$TYPE[type.ordinal()]) {
            case 1:
                cLElementAllocate = CLObject.allocate(cArr);
                i7++;
                break;
            case 2:
                cLElementAllocate = CLArray.allocate(cArr);
                i7++;
                break;
            case 3:
                cLElementAllocate = CLString.allocate(cArr);
                break;
            case 4:
                cLElementAllocate = CLNumber.allocate(cArr);
                break;
            case 5:
                cLElementAllocate = CLKey.allocate(cArr);
                break;
            case 6:
                cLElementAllocate = CLToken.allocate(cArr);
                break;
            default:
                cLElementAllocate = null;
                break;
        }
        if (cLElementAllocate == null) {
            return null;
        }
        cLElementAllocate.setLine(this.lineNumber);
        if (z6) {
            cLElementAllocate.setStart(i7);
        }
        if (cLElement instanceof CLContainer) {
            cLElementAllocate.setContainer((CLContainer) cLElement);
        }
        return cLElementAllocate;
    }

    private CLElement getNextJsonElement(int i7, char c7, CLElement cLElement, char[] cArr) throws CLParsingException {
        if (c7 == '\t' || c7 == '\n' || c7 == '\r' || c7 == ' ') {
            return cLElement;
        }
        if (c7 == '\"' || c7 == '\'') {
            return cLElement instanceof CLObject ? createElement(cLElement, i7, TYPE.KEY, true, cArr) : createElement(cLElement, i7, TYPE.STRING, true, cArr);
        }
        if (c7 == '[') {
            return createElement(cLElement, i7, TYPE.ARRAY, true, cArr);
        }
        if (c7 != ']') {
            if (c7 == '{') {
                return createElement(cLElement, i7, TYPE.OBJECT, true, cArr);
            }
            if (c7 != '}') {
                switch (c7) {
                    case '+':
                    case '-':
                    case '.':
                    case '0':
                    case '1':
                    case '2':
                    case '3':
                    case '4':
                    case '5':
                    case '6':
                    case '7':
                    case '8':
                    case '9':
                        return createElement(cLElement, i7, TYPE.NUMBER, true, cArr);
                    case ',':
                    case ':':
                        return cLElement;
                    case '/':
                        int i8 = i7 + 1;
                        if (i8 >= cArr.length || cArr[i8] != '/') {
                            return cLElement;
                        }
                        this.hasComment = true;
                        return cLElement;
                    default:
                        if (!(cLElement instanceof CLContainer) || (cLElement instanceof CLObject)) {
                            return createElement(cLElement, i7, TYPE.KEY, true, cArr);
                        }
                        CLElement cLElementCreateElement = createElement(cLElement, i7, TYPE.TOKEN, true, cArr);
                        CLToken cLToken = (CLToken) cLElementCreateElement;
                        if (cLToken.validate(c7, i7)) {
                            return cLElementCreateElement;
                        }
                        throw new CLParsingException("incorrect token <" + c7 + "> at line " + this.lineNumber, cLToken);
                }
            }
        }
        cLElement.setEnd(i7 - 1);
        CLElement container = cLElement.getContainer();
        container.setEnd(i7);
        return container;
    }

    public static CLObject parse(String str) throws CLParsingException {
        return new CLParser(str).parse();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x014c A[EDGE_INSN: B:106:0x014c->B:116:? BREAK  A[LOOP:1: B:14:0x0036->B:86:0x0146], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:36:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0092  */
    /* JADX WARN: Code duplicated, block: B:42:0x009e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x011b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0126  */
    public CLObject parse() throws CLParsingException {
        boolean z6;
        long j7;
        char c7;
        long j8;
        CLToken cLToken;
        long j9;
        char[] charArray = this.mContent.toCharArray();
        int length = charArray.length;
        int i7 = 1;
        this.lineNumber = 1;
        boolean z7 = false;
        int i8 = 0;
        while (true) {
            if (i8 >= length) {
                i8 = -1;
                break;
            }
            char c8 = charArray[i8];
            if (c8 == '{') {
                break;
            }
            if (c8 == '\n') {
                this.lineNumber++;
            }
            i8++;
        }
        if (i8 == -1) {
            throw new CLParsingException("invalid json content", null);
        }
        CLObject cLObjectAllocate = CLObject.allocate(charArray);
        cLObjectAllocate.setLine(this.lineNumber);
        cLObjectAllocate.setStart(i8);
        int i9 = i8 + 1;
        CLElement container = cLObjectAllocate;
        while (i9 < length) {
            char c9 = charArray[i9];
            if (c9 == '\n') {
                this.lineNumber += i7;
            }
            if (this.hasComment) {
                if (c9 == '\n') {
                    this.hasComment = z7;
                    if (container == null) {
                        break;
                        break;
                    }
                    if (container.isDone()) {
                        container = getNextJsonElement(i9, c9, container, charArray);
                    } else if (container instanceof CLObject) {
                        if (c9 == '}') {
                            container.setEnd(i9 - 1);
                        } else {
                            container = getNextJsonElement(i9, c9, container, charArray);
                        }
                    } else if (container instanceof CLArray) {
                        z6 = container instanceof CLString;
                        if (z6) {
                            j9 = container.start;
                            if (charArray[(int) j9] == c9) {
                                container.setStart(j9 + 1);
                                container.setEnd(i9 - 1);
                            }
                        } else {
                            if (container instanceof CLToken) {
                                cLToken = (CLToken) container;
                                if (!cLToken.validate(c9, i9)) {
                                    throw new CLParsingException("parsing incorrect token " + cLToken.content() + " at line " + this.lineNumber, cLToken);
                                }
                            }
                            if (container instanceof CLKey) {
                                j7 = container.start;
                                c7 = charArray[(int) j7];
                                if (c7 != '\'') {
                                    container.setStart(j7 + 1);
                                    container.setEnd(i9 - 1);
                                } else {
                                    container.setStart(j7 + 1);
                                    container.setEnd(i9 - 1);
                                }
                            } else {
                                j7 = container.start;
                                c7 = charArray[(int) j7];
                                if (c7 != '\'') {
                                    container.setStart(j7 + 1);
                                    container.setEnd(i9 - 1);
                                } else {
                                    container.setStart(j7 + 1);
                                    container.setEnd(i9 - 1);
                                }
                            }
                            if (!container.isDone()) {
                                j8 = i9 - 1;
                                container.setEnd(j8);
                                if (c9 != '}') {
                                    container = container.getContainer();
                                    container.setEnd(j8);
                                    if (container instanceof CLKey) {
                                        container = container.getContainer();
                                        container.setEnd(j8);
                                    }
                                } else {
                                    container = container.getContainer();
                                    container.setEnd(j8);
                                    if (container instanceof CLKey) {
                                        container = container.getContainer();
                                        container.setEnd(j8);
                                    }
                                }
                            }
                        }
                    } else if (c9 == ']') {
                        container.setEnd(i9 - 1);
                    } else {
                        container = getNextJsonElement(i9, c9, container, charArray);
                    }
                    if (!container.isDone()) {
                    }
                } else {
                    continue;
                }
            } else {
                if (container == null) {
                    break;
                }
                if (container.isDone()) {
                    container = getNextJsonElement(i9, c9, container, charArray);
                } else if (container instanceof CLObject) {
                    if (c9 == '}') {
                        container.setEnd(i9 - 1);
                    } else {
                        container = getNextJsonElement(i9, c9, container, charArray);
                    }
                } else if (container instanceof CLArray) {
                    z6 = container instanceof CLString;
                    if (z6) {
                        j9 = container.start;
                        if (charArray[(int) j9] == c9) {
                            container.setStart(j9 + 1);
                            container.setEnd(i9 - 1);
                        }
                    } else {
                        if (container instanceof CLToken) {
                            cLToken = (CLToken) container;
                            if (!cLToken.validate(c9, i9)) {
                                throw new CLParsingException("parsing incorrect token " + cLToken.content() + " at line " + this.lineNumber, cLToken);
                            }
                        }
                        if ((container instanceof CLKey) || z6) {
                            j7 = container.start;
                            c7 = charArray[(int) j7];
                            if ((c7 != '\'' || c7 == '\"') && c7 == c9) {
                                container.setStart(j7 + 1);
                                container.setEnd(i9 - 1);
                            }
                        }
                        if (!container.isDone() && (c9 == '}' || c9 == ']' || c9 == ',' || c9 == ' ' || c9 == '\t' || c9 == '\r' || c9 == '\n' || c9 == ':')) {
                            j8 = i9 - 1;
                            container.setEnd(j8);
                            if (c9 != '}' || c9 == ']') {
                                container = container.getContainer();
                                container.setEnd(j8);
                                if (container instanceof CLKey) {
                                    container = container.getContainer();
                                    container.setEnd(j8);
                                }
                            }
                        }
                    }
                } else if (c9 == ']') {
                    container.setEnd(i9 - 1);
                } else {
                    container = getNextJsonElement(i9, c9, container, charArray);
                }
                if (!container.isDone() && (!(container instanceof CLKey) || ((CLKey) container).mElements.size() > 0)) {
                    container = container.getContainer();
                }
            }
            i9++;
            i7 = 1;
            z7 = false;
        }
        while (container != null && !container.isDone()) {
            if (container instanceof CLString) {
                container.setStart(((int) container.start) + 1);
            }
            container.setEnd(length - 1);
            container = container.getContainer();
        }
        if (DEBUG) {
            System.out.println("Root: " + cLObjectAllocate.toJSON());
        }
        return cLObjectAllocate;
    }
}
