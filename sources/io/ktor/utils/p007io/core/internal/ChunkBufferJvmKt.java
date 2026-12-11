package io.ktor.utils.p007io.core.internal;

import java.nio.ByteBuffer;
import p000.C0522cg;
import p000.C2757rs;
import p000.a34;
import p000.lh0;
import p000.n32;
import p000.n91;
import p000.xv3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ChunkBufferJvmKt {
    public static final void readDirect(C2757rs c2757rs, n91 n91Var) {
        c2757rs.getClass();
        n91Var.getClass();
        if (c2757rs.mo4810e()) {
            C0522cg.m1952l("Buffer is empty");
            return;
        }
        xv3 xv3Var = c2757rs.f14973a;
        xv3Var.getClass();
        byte[] bArr = xv3Var.f19216a;
        int i = xv3Var.f19217b;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, xv3Var.f19218c - i);
        byteBufferWrap.getClass();
        n91Var.invoke(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - i;
        if (iPosition != 0) {
            if (iPosition < 0) {
                C0522cg.m1953m("Returned negative read bytes count");
            } else if (iPosition <= xv3Var.m11419b()) {
                c2757rs.skip(iPosition);
            } else {
                C0522cg.m1953m("Returned too many bytes");
            }
        }
    }

    public static final void writeDirect(C2757rs c2757rs, int i, n91 n91Var) {
        c2757rs.getClass();
        n91Var.getClass();
        xv3 xv3VarM9637L = c2757rs.m9637L(i);
        byte[] bArr = xv3VarM9637L.f19216a;
        int i2 = xv3VarM9637L.f19218c;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i2, bArr.length - i2);
        byteBufferWrap.getClass();
        n91Var.invoke(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - i2;
        if (iPosition == i) {
            xv3VarM9637L.f19218c += iPosition;
            c2757rs.f14975c += (long) iPosition;
            return;
        }
        if (iPosition < 0 || iPosition > xv3VarM9637L.m11418a()) {
            a34.m134g(xv3VarM9637L.m11418a(), n32.m7639o(iPosition, "Invalid number of bytes written: ", ". Should be in 0.."));
        } else if (iPosition != 0) {
            xv3VarM9637L.f19218c += iPosition;
            c2757rs.f14975c += (long) iPosition;
        } else if (lh0.m7206E(xv3VarM9637L)) {
            c2757rs.m9641p();
        }
    }
}
