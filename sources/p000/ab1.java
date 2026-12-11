package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class ab1 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f187a;

    static {
        int[] iArr = new int[r52.values().length];
        try {
            iArr[r52.COLD.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[r52.STARTING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[r52.DRAINING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[r52.READY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[r52.CLOSED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f187a = iArr;
    }
}
