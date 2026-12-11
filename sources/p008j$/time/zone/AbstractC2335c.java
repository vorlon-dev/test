package p008j$.time.zone;

/* JADX INFO: renamed from: j$.time.zone.c */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC2335c {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f8050a;

    static {
        int[] iArr = new int[EnumC2336d.values().length];
        f8050a = iArr;
        try {
            iArr[EnumC2336d.UTC.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f8050a[EnumC2336d.STANDARD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
