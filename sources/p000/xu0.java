package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class xu0 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f19185a;

    static {
        int[] iArr = new int[vu0.values().length];
        try {
            iArr[vu0.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[vu0.PERMANENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[vu0.RETRYABLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f19185a = iArr;
    }
}
