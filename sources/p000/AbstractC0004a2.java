package p000;

import java.io.Closeable;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: a2 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0004a2 implements Closeable {
    /* JADX INFO: renamed from: L */
    public abstract void mo110L(ByteBuffer byteBuffer);

    /* JADX INFO: renamed from: Q */
    public abstract void mo111Q(byte[] bArr, int i, int i2);

    /* JADX INFO: renamed from: S */
    public abstract int mo112S();

    /* JADX INFO: renamed from: T */
    public abstract int mo113T();

    /* JADX INFO: renamed from: U */
    public void mo114U() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: V */
    public abstract void mo115V(int i);

    /* JADX INFO: renamed from: b */
    public final void m116b(int i) {
        if (mo113T() < i) {
            throw new IndexOutOfBoundsException();
        }
    }

    /* JADX INFO: renamed from: o */
    public boolean mo118o() {
        return this instanceof gl3;
    }

    /* JADX INFO: renamed from: p */
    public abstract AbstractC0004a2 mo119p(int i);

    /* JADX INFO: renamed from: z */
    public abstract void mo120z(OutputStream outputStream, int i);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* JADX INFO: renamed from: i */
    public void mo117i() {
    }
}
