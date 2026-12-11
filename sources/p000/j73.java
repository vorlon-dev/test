package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class j73 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f8245a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f8246b;

    static {
        int[] iArr = new int[qw1.values().length];
        try {
            iArr[qw1.DIRECT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[qw1.INDIRECT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[qw1.UNATTRIBUTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[qw1.DISABLED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        f8245a = iArr;
        int[] iArr2 = new int[kw1.values().length];
        try {
            iArr2[kw1.IAM.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[kw1.NOTIFICATION.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
        f8246b = iArr2;
    }
}
