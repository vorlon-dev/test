package p000;

import io.flutter.embedding.android.KeyboardMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class nk3 {

    /* JADX INFO: renamed from: a */
    public static final mk3 f11211a = new mk3();

    /* JADX INFO: renamed from: b */
    public static final AbstractC3024y1 f11212b;

    static {
        Integer num = u02.f16652a;
        f11212b = (num == null || num.intValue() >= 34) ? new xb3() : new nw0();
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo4351a(int i);

    /* JADX INFO: renamed from: b */
    public void mo7514b(byte[] bArr) {
        bArr.getClass();
        mo7515c(bArr.length, bArr);
    }

    /* JADX INFO: renamed from: c */
    public byte[] mo7515c(int i, byte[] bArr) {
        bArr.getClass();
        if (bArr.length < 0 || i < 0 || i > bArr.length) {
            C0522cg.m1951k(ba0.m1378q(n32.m7639o(i, "fromIndex (0) or toIndex (", ") are out of range: 0.."), bArr.length, '.'));
            return null;
        }
        if (i < 0) {
            C0522cg.m1951k(vc4.m10662o(i, "fromIndex (0) must be not greater than toIndex (", ")."));
            return null;
        }
        int i2 = i / 4;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int iMo4352d = mo4352d();
            bArr[i3] = (byte) iMo4352d;
            bArr[i3 + 1] = (byte) (iMo4352d >>> 8);
            bArr[i3 + 2] = (byte) (iMo4352d >>> 16);
            bArr[i3 + 3] = (byte) (iMo4352d >>> 24);
            i3 += 4;
        }
        int i5 = i - i3;
        int iMo4351a = mo4351a(i5 * 8);
        for (int i6 = 0; i6 < i5; i6++) {
            bArr[i3 + i6] = (byte) (iMo4351a >>> (i6 * 8));
        }
        return bArr;
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo4352d();

    /* JADX INFO: renamed from: e */
    public long mo7516e() {
        return (((long) mo4352d()) << 32) + ((long) mo4352d());
    }

    /* JADX INFO: renamed from: f */
    public long mo7517f(long j) {
        return mo7518g(j);
    }

    /* JADX INFO: renamed from: g */
    public long mo7518g(long j) {
        long jMo7516e;
        long j2;
        int iMo4352d;
        if (j <= 0) {
            C0522cg.m1951k(q65.m9079g(0L, Long.valueOf(j)));
            return 0L;
        }
        if (j > 0) {
            if (((-j) & j) != j) {
                do {
                    jMo7516e = mo7516e() >>> 1;
                    j2 = jMo7516e % j;
                } while ((j - 1) + (jMo7516e - j2) < 0);
                return j2;
            }
            int i = (int) j;
            int i2 = (int) (j >>> 32);
            if (i != 0) {
                iMo4352d = mo4351a(31 - Integer.numberOfLeadingZeros(i));
            } else {
                if (i2 != 1) {
                    return (((long) mo4351a(31 - Integer.numberOfLeadingZeros(i2))) << 32) + (((long) mo4352d()) & KeyboardMap.kValueMask);
                }
                iMo4352d = mo4352d();
            }
            return ((long) iMo4352d) & KeyboardMap.kValueMask;
        }
        while (true) {
            long jMo7516e2 = mo7516e();
            if (0 <= jMo7516e2 && jMo7516e2 < j) {
                return jMo7516e2;
            }
        }
    }
}
