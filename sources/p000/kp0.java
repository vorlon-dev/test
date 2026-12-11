package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class kp0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f9386a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f9387b;

    static {
        int[] iArr = new int[gl4.EnumC1486a.values().length];
        try {
            iArr[gl4.EnumC1486a.SESSION_TIME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[gl4.EnumC1486a.TIME_SINCE_LAST_IN_APP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f9386a = iArr;
        int[] iArr2 = new int[gl4.EnumC1487b.values().length];
        try {
            iArr2[gl4.EnumC1487b.LESS_THAN.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[gl4.EnumC1487b.LESS_THAN_OR_EQUAL_TO.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[gl4.EnumC1487b.GREATER_THAN.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[gl4.EnumC1487b.GREATER_THAN_OR_EQUAL_TO.ordinal()] = 4;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[gl4.EnumC1487b.EQUAL_TO.ordinal()] = 5;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[gl4.EnumC1487b.NOT_EQUAL_TO.ordinal()] = 6;
        } catch (NoSuchFieldError unused8) {
        }
        f9387b = iArr2;
    }
}
