package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class vd2 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f17604a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f17605b;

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
        f17604a = iArr;
        int[] iArr2 = new int[p94.values().length];
        try {
            iArr2[p94.EMAIL.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr2[p94.SMS.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
        f17605b = iArr2;
    }
}
