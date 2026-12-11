package io.ktor.utils.p007io.jvm.nio;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import p000.C2757rs;
import p000.a34;
import p000.lh0;
import p000.n32;
import p000.vk3;
import p000.xv3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
class ReadableByteChannelSource implements vk3 {
    private final ReadableByteChannel channel;

    public ReadableByteChannelSource(ReadableByteChannel readableByteChannel) {
        readableByteChannel.getClass();
        this.channel = readableByteChannel;
    }

    @Override // java.lang.AutoCloseable
    public void close() throws IOException {
        this.channel.close();
    }

    @Override // p000.vk3
    public long readAtMostTo(C2757rs c2757rs, long j) throws IOException {
        c2757rs.getClass();
        if (j <= 0) {
            return 0L;
        }
        int iMin = (int) Math.min(j, 2147483647L);
        xv3 xv3VarM9637L = c2757rs.m9637L(1);
        byte[] bArr = xv3VarM9637L.f19216a;
        int i = xv3VarM9637L.f19218c;
        int i2 = this.channel.read(ByteBuffer.wrap(bArr, i, Math.min(iMin, bArr.length - i)));
        int iMax = Math.max(i2, 0);
        if (iMax == 1) {
            xv3VarM9637L.f19218c += iMax;
            c2757rs.f14975c += (long) iMax;
        } else {
            if (iMax < 0 || iMax > xv3VarM9637L.m11418a()) {
                a34.m134g(xv3VarM9637L.m11418a(), n32.m7639o(iMax, "Invalid number of bytes written: ", ". Should be in 0.."));
                return 0L;
            }
            if (iMax != 0) {
                xv3VarM9637L.f19218c += iMax;
                c2757rs.f14975c += (long) iMax;
            } else if (lh0.m7206E(xv3VarM9637L)) {
                c2757rs.m9641p();
            }
        }
        return i2;
    }

    public String toString() {
        return "ReadableByteChannelSource(" + this.channel + ')';
    }
}
