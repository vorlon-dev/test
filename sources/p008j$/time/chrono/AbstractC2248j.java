package p008j$.time.chrono;

import p008j$.time.temporal.EnumC2307a;

/* JADX INFO: renamed from: j$.time.chrono.j */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC2248j {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f7848a;

    static {
        int[] iArr = new int[EnumC2307a.values().length];
        f7848a = iArr;
        try {
            iArr[EnumC2307a.INSTANT_SECONDS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7848a[EnumC2307a.OFFSET_SECONDS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
