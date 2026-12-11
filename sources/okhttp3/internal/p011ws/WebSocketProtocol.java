package okhttp3.internal.p011ws;

import p000.C0522cg;
import p000.C2626os;
import p000.C2714qs;
import p000.n32;
import p000.vc4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WebSocketProtocol {
    /* JADX INFO: renamed from: a */
    public static String m8538a(int i) {
        if (i < 1000 || i >= 5000) {
            return n32.m7629e(i, "Code must be in range [1000,5000): ");
        }
        if ((1004 > i || i >= 1007) && (1015 > i || i >= 3000)) {
            return null;
        }
        return vc4.m10662o(i, "Code ", " is reserved and may not be used.");
    }

    /* JADX INFO: renamed from: b */
    public static void m8539b(C2626os c2626os, byte[] bArr) {
        long j;
        c2626os.getClass();
        bArr.getClass();
        int length = bArr.length;
        int i = 0;
        do {
            byte[] bArr2 = c2626os.f12880e;
            int i2 = c2626os.f12881f;
            int i3 = c2626os.f12882v;
            if (bArr2 != null) {
                while (i2 < i3) {
                    int i4 = i % length;
                    bArr2[i2] = (byte) (bArr2[i2] ^ bArr[i4]);
                    i2++;
                    i = i4 + 1;
                }
            }
            long j2 = c2626os.f12879d;
            C2714qs c2714qs = c2626os.f12876a;
            c2714qs.getClass();
            if (j2 == c2714qs.f14365b) {
                C0522cg.m1953m("no more bytes");
                return;
            }
            j = c2626os.f12879d;
        } while (c2626os.m8649i(j == -1 ? 0L : j + ((long) (c2626os.f12882v - c2626os.f12881f))) != -1);
    }
}
