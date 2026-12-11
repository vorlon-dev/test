package p000;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class p23 extends AbstractC0004a2 {

    /* JADX INFO: renamed from: a */
    public final C2714qs f13092a;

    public p23(C2714qs c2714qs) {
        this.f13092a = c2714qs;
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: L */
    public final void mo110L(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: Q */
    public final void mo111Q(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            int i3 = this.f13092a.read(bArr, i, i2);
            if (i3 == -1) {
                C0522cg.m1949i(vc4.m10662o(i2, "EOF trying to read ", " bytes"));
                return;
            } else {
                i2 -= i3;
                i += i3;
            }
        }
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: S */
    public final int mo112S() {
        try {
            return this.f13092a.readByte() & 255;
        } catch (EOFException e) {
            C0522cg.m1949i(e.getMessage());
            return 0;
        }
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: T */
    public final int mo113T() {
        return (int) this.f13092a.f14365b;
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: V */
    public final void mo115V(int i) {
        try {
            this.f13092a.skip(i);
        } catch (EOFException e) {
            C0522cg.m1949i(e.getMessage());
        }
    }

    @Override // p000.AbstractC0004a2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f13092a.m9343i();
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: p */
    public final AbstractC0004a2 mo119p(int i) {
        C2714qs c2714qs = new C2714qs();
        c2714qs.mo3071v(i, this.f13092a);
        return new p23(c2714qs);
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: z */
    public final void mo120z(OutputStream outputStream, int i) throws IOException {
        long j = i;
        outputStream.getClass();
        C2714qs c2714qs = this.f13092a;
        AbstractC2606oe.m8082f(c2714qs.f14365b, 0L, j);
        yv3 yv3Var = c2714qs.f14364a;
        while (j > 0) {
            yv3Var.getClass();
            int iMin = (int) Math.min(j, yv3Var.f20043c - yv3Var.f20042b);
            outputStream.write(yv3Var.f20041a, yv3Var.f20042b, iMin);
            int i2 = yv3Var.f20042b + iMin;
            yv3Var.f20042b = i2;
            long j2 = iMin;
            c2714qs.f14365b -= j2;
            j -= j2;
            if (i2 == yv3Var.f20043c) {
                yv3 yv3VarM11762a = yv3Var.m11762a();
                c2714qs.f14364a = yv3VarM11762a;
                bw3.m1665a(yv3Var);
                yv3Var = yv3VarM11762a;
            }
        }
    }
}
