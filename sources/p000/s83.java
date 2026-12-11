package p000;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class s83 implements uk3 {

    /* JADX INFO: renamed from: a */
    public final OutputStream f15243a;

    public s83(OutputStream outputStream) {
        this.f15243a = outputStream;
    }

    @Override // p000.uk3, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f15243a.close();
    }

    @Override // p000.uk3, java.io.Flushable
    public final void flush() throws IOException {
        this.f15243a.flush();
    }

    public final String toString() {
        return "RawSink(" + this.f15243a + ')';
    }

    @Override // p000.uk3
    public final void write(C2757rs c2757rs, long j) throws IOException {
        nz1.m7908g(c2757rs.f14975c, 0L, j);
        while (j > 0) {
            if (c2757rs.mo4810e()) {
                C0522cg.m1952l("Buffer is empty");
                return;
            }
            xv3 xv3Var = c2757rs.f14973a;
            xv3Var.getClass();
            byte[] bArr = xv3Var.f19216a;
            int i = xv3Var.f19217b;
            int iMin = (int) Math.min(j, xv3Var.f19218c - i);
            this.f15243a.write(bArr, i, iMin);
            long j2 = iMin;
            j -= j2;
            if (iMin != 0) {
                if (iMin < 0) {
                    C0522cg.m1953m("Returned negative read bytes count");
                    return;
                } else {
                    if (iMin > xv3Var.m11419b()) {
                        C0522cg.m1953m("Returned too many bytes");
                        return;
                    }
                    c2757rs.skip(j2);
                }
            }
        }
    }
}
