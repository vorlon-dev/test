package p000;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ix1 implements vk3 {

    /* JADX INFO: renamed from: a */
    public final InputStream f7584a;

    public ix1(InputStream inputStream) {
        this.f7584a = inputStream;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f7584a.close();
    }

    @Override // p000.vk3
    public final long readAtMostTo(C2757rs c2757rs, long j) throws IOException {
        c2757rs.getClass();
        if (j == 0) {
            return 0L;
        }
        if (j < 0) {
            C0522cg.m1951k(n32.m7631g(j, "byteCount (", ") < 0"));
            return 0L;
        }
        boolean z = false;
        try {
            xv3 xv3VarM9637L = c2757rs.m9637L(1);
            byte[] bArr = xv3VarM9637L.f19216a;
            int i = xv3VarM9637L.f19218c;
            long j2 = this.f7584a.read(bArr, i, (int) Math.min(j, bArr.length - i));
            int i2 = j2 == -1 ? 0 : (int) j2;
            if (i2 == 1) {
                xv3VarM9637L.f19218c += i2;
                c2757rs.f14975c += (long) i2;
                return j2;
            }
            if (i2 < 0 || i2 > xv3VarM9637L.m11418a()) {
                throw new IllegalStateException(("Invalid number of bytes written: " + i2 + ". Should be in 0.." + xv3VarM9637L.m11418a()).toString());
            }
            if (i2 != 0) {
                xv3VarM9637L.f19218c += i2;
                c2757rs.f14975c += (long) i2;
                return j2;
            }
            if (lh0.m7206E(xv3VarM9637L)) {
                c2757rs.m9641p();
            }
            return j2;
        } catch (AssertionError e) {
            if (e.getCause() != null) {
                String message = e.getMessage();
                if (message != null ? o74.m7975V0(message, "getsockname failed", false) : false) {
                    z = true;
                }
            }
            if (z) {
                throw new IOException(e);
            }
            throw e;
        }
    }

    public final String toString() {
        return "RawSource(" + this.f7584a + ')';
    }
}
