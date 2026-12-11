package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class km3 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f9345a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f9346b;

    static {
        int[] iArr = new int[g94.values().length];
        try {
            iArr[g94.EMAIL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[g94.SMS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f9345a = iArr;
        int[] iArr2 = new int[ss2.EnumC2806a.values().length];
        try {
            iArr2[ss2.EnumC2806a.RETRYABLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[ss2.EnumC2806a.UNAUTHORIZED.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[ss2.EnumC2806a.MISSING.ordinal()] = 3;
        } catch (NoSuchFieldError unused5) {
        }
        f9346b = iArr2;
    }
}
