package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class de2 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f3610a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f3611b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int[] f3612c;

    static {
        int[] iArr = new int[wt0.values().length];
        try {
            iArr[wt0.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[wt0.FAIL_CONFLICT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[wt0.FAIL_NORETRY.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f3610a = iArr;
        int[] iArr2 = new int[p94.values().length];
        try {
            iArr2[p94.EMAIL.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[p94.SMS.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        f3611b = iArr2;
        int[] iArr3 = new int[ss2.EnumC2806a.values().length];
        try {
            iArr3[ss2.EnumC2806a.RETRYABLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr3[ss2.EnumC2806a.UNAUTHORIZED.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        f3612c = iArr3;
    }
}
