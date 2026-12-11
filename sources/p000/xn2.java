package p000;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xn2 {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f19077a = ByteBuffer.allocate(23).order(ByteOrder.LITTLE_ENDIAN);

    /* JADX INFO: renamed from: b */
    public final int f19078b = 16;

    /* JADX INFO: renamed from: c */
    public final int f19079c = 16;

    /* JADX INFO: renamed from: d */
    public long f19080d = 0;

    /* JADX INFO: renamed from: e */
    public long f19081e = 0;

    /* JADX INFO: renamed from: f */
    public int f19082f = 0;

    /* JADX INFO: renamed from: a */
    public final void m11351a() {
        ByteBuffer byteBuffer = this.f19077a;
        byteBuffer.flip();
        while (byteBuffer.remaining() >= this.f19079c) {
            m11352b(byteBuffer);
        }
        byteBuffer.compact();
    }

    /* JADX INFO: renamed from: b */
    public final void m11352b(ByteBuffer byteBuffer) {
        long j = byteBuffer.getLong();
        long j2 = byteBuffer.getLong();
        long jRotateLeft = (Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L) ^ this.f19080d;
        this.f19080d = jRotateLeft;
        long jRotateLeft2 = Long.rotateLeft(jRotateLeft, 27);
        long j3 = this.f19081e;
        this.f19080d = ((jRotateLeft2 + j3) * 5) + 1390208809;
        long jRotateLeft3 = (Long.rotateLeft(j2 * 5545529020109919103L, 33) * (-8663945395140668459L)) ^ j3;
        this.f19081e = jRotateLeft3;
        this.f19081e = ((Long.rotateLeft(jRotateLeft3, 31) + this.f19080d) * 5) + 944331445;
        this.f19082f += 16;
    }

    /* JADX INFO: renamed from: c */
    public final xn2 m11353c(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr, 0, bArr.length).order(ByteOrder.LITTLE_ENDIAN);
        int iRemaining = byteBufferOrder.remaining();
        ByteBuffer byteBuffer = this.f19077a;
        if (iRemaining <= byteBuffer.remaining()) {
            byteBuffer.put(byteBufferOrder);
            if (byteBuffer.remaining() < 8) {
                m11351a();
            }
            return this;
        }
        int iPosition = this.f19078b - byteBuffer.position();
        for (int i = 0; i < iPosition; i++) {
            byteBuffer.put(byteBufferOrder.get());
        }
        m11351a();
        while (byteBufferOrder.remaining() >= this.f19079c) {
            m11352b(byteBufferOrder);
        }
        byteBuffer.put(byteBufferOrder);
        return this;
    }
}
