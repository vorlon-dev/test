package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class d43 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f3434a;

    static {
        int[] iArr = new int[tw1.values().length];
        try {
            iArr[tw1.NOT_STARTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[tw1.IN_PROGRESS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[tw1.FAILED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        f3434a = iArr;
    }
}
