package p000;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gl3 extends AbstractC0004a2 {

    /* JADX INFO: renamed from: a */
    public int f6010a;

    /* JADX INFO: renamed from: b */
    public final int f6011b;

    /* JADX INFO: renamed from: c */
    public final byte[] f6012c;

    /* JADX INFO: renamed from: d */
    public int f6013d = -1;

    public gl3(byte[] bArr, int i, int i2) {
        jd1.m6443o(i >= 0, "offset must be >= 0");
        jd1.m6443o(i2 >= 0, "length must be >= 0");
        int i3 = i2 + i;
        jd1.m6443o(i3 <= bArr.length, "offset + length exceeds array boundary");
        this.f6012c = bArr;
        this.f6010a = i;
        this.f6011b = i3;
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: L */
    public final void mo110L(ByteBuffer byteBuffer) {
        jd1.m6448t(byteBuffer, "dest");
        int iRemaining = byteBuffer.remaining();
        m116b(iRemaining);
        byteBuffer.put(this.f6012c, this.f6010a, iRemaining);
        this.f6010a += iRemaining;
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: Q */
    public final void mo111Q(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f6012c, this.f6010a, bArr, i, i2);
        this.f6010a += i2;
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: S */
    public final int mo112S() {
        m116b(1);
        int i = this.f6010a;
        this.f6010a = i + 1;
        return this.f6012c[i] & 255;
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: T */
    public final int mo113T() {
        return this.f6011b - this.f6010a;
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: U */
    public final void mo114U() {
        int i = this.f6013d;
        if (i == -1) {
            throw new InvalidMarkException();
        }
        this.f6010a = i;
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: V */
    public final void mo115V(int i) {
        m116b(i);
        this.f6010a += i;
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: i */
    public final void mo117i() {
        this.f6013d = this.f6010a;
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: p */
    public final AbstractC0004a2 mo119p(int i) {
        m116b(i);
        int i2 = this.f6010a;
        this.f6010a = i2 + i;
        return new gl3(this.f6012c, i2, i);
    }

    @Override // p000.AbstractC0004a2
    /* JADX INFO: renamed from: z */
    public final void mo120z(OutputStream outputStream, int i) throws IOException {
        m116b(i);
        outputStream.write(this.f6012c, this.f6010a, i);
        this.f6010a += i;
    }
}
