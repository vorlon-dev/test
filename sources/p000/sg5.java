package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sg5 {
    protected transient int zza;

    /* JADX INFO: renamed from: a */
    public final ah5 m9842a() {
        try {
            int iMo7490b = ((mh5) this).mo7490b(null);
            ah5 ah5Var = xg5.f18961b;
            byte[] bArr = new byte[iMo7490b];
            dh5 dh5Var = new dh5(bArr, iMo7490b);
            ((mh5) this).m7492k(dh5Var);
            if (dh5Var.m3093P() > 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            if (dh5Var.m3093P() >= 0) {
                return new ah5(bArr);
            }
            throw new IllegalStateException("Wrote more data than expected.");
        } catch (IOException e) {
            xh2.m11308n(n32.m7633i("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo7490b(gi5 gi5Var);

    /* JADX INFO: renamed from: c */
    public final byte[] m9843c() {
        try {
            int iMo7490b = ((mh5) this).mo7490b(null);
            byte[] bArr = new byte[iMo7490b];
            dh5 dh5Var = new dh5(bArr, iMo7490b);
            ((mh5) this).m7492k(dh5Var);
            if (dh5Var.m3093P() > 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            if (dh5Var.m3093P() >= 0) {
                return bArr;
            }
            throw new IllegalStateException("Wrote more data than expected.");
        } catch (IOException e) {
            xh2.m11308n(n32.m7633i("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
            return null;
        }
    }
}
