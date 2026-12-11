package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class i94 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f7074a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f7075b;

    static {
        int[] iArr = new int[ss2.EnumC2806a.values().length];
        try {
            iArr[ss2.EnumC2806a.RETRYABLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ss2.EnumC2806a.CONFLICT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ss2.EnumC2806a.INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ss2.EnumC2806a.UNAUTHORIZED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ss2.EnumC2806a.MISSING.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f7074a = iArr;
        int[] iArr2 = new int[p94.values().length];
        try {
            iArr2[p94.SMS.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[p94.EMAIL.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        f7075b = iArr2;
    }
}
