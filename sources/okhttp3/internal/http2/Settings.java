package okhttp3.internal.http2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class Settings {
    public static final Companion Companion = new Companion();

    /* JADX INFO: renamed from: a */
    public int f12612a;

    /* JADX INFO: renamed from: b */
    public final int[] f12613b = new int[10];

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
    }

    /* JADX INFO: renamed from: a */
    public final int m8480a() {
        if ((this.f12612a & 16) != 0) {
            return this.f12613b[4];
        }
        return 65535;
    }

    /* JADX INFO: renamed from: b */
    public final void m8481b(int i, int i2) {
        if (i >= 0) {
            int[] iArr = this.f12613b;
            if (i >= iArr.length) {
                return;
            }
            this.f12612a = (1 << i) | this.f12612a;
            iArr[i] = i2;
        }
    }
}
