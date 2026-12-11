package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class kh3 {
    public static final C2415a Companion = new C2415a(null);

    /* JADX INFO: renamed from: a */
    public byte[] f9240a = new byte[64];

    /* JADX INFO: renamed from: b */
    public int f9241b;

    /* JADX INFO: renamed from: a */
    public final void m6818a(int i) {
        int i2 = this.f9241b + i;
        byte[] bArr = this.f9240a;
        if (i2 <= bArr.length) {
            return;
        }
        int length = bArr.length;
        do {
            length *= 2;
        } while (length < this.f9241b + i);
        this.f9240a = Arrays.copyOf(this.f9240a, length);
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m6819b() {
        return Arrays.copyOf(this.f9240a, this.f9241b);
    }

    /* JADX INFO: renamed from: c */
    public final void m6820c(int i, long j) {
        m6822e((i << 3) | 1);
        m6818a(8);
        for (int i2 = 0; i2 < 8; i2++) {
            byte[] bArr = this.f9240a;
            int i3 = this.f9241b;
            this.f9241b = i3 + 1;
            bArr[i3] = (byte) (255 & j);
            j >>>= 8;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6821d(int i, byte[] bArr) {
        m6822e((i << 3) | 2);
        m6822e(bArr.length);
        m6818a(bArr.length);
        AbstractC2606oe.m8096m(bArr, this.f9240a, this.f9241b, 0, 0, 12);
        this.f9241b += bArr.length;
    }

    /* JADX INFO: renamed from: e */
    public final void m6822e(long j) {
        m6818a(10);
        while (true) {
            int i = (int) (127 & j);
            j >>>= 7;
            byte[] bArr = this.f9240a;
            int i2 = this.f9241b;
            if (j == 0) {
                this.f9241b = i2 + 1;
                bArr[i2] = (byte) i;
                return;
            } else {
                this.f9241b = i2 + 1;
                bArr[i2] = (byte) (i | 128);
            }
        }
    }

    /* JADX INFO: renamed from: kh3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2415a {
        public /* synthetic */ C2415a(si0 si0Var) {
            this();
        }

        private C2415a() {
        }
    }
}
