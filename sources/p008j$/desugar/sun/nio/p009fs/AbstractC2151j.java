package p008j$.desugar.sun.nio.p009fs;

import p008j$.nio.file.EnumC2161a;

/* JADX INFO: renamed from: j$.desugar.sun.nio.fs.j */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC2151j {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f7704a;

    static {
        int[] iArr = new int[EnumC2161a.values().length];
        f7704a = iArr;
        try {
            iArr[EnumC2161a.READ.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7704a[EnumC2161a.WRITE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7704a[EnumC2161a.EXECUTE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
