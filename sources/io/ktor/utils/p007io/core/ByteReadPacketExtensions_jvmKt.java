package io.ktor.utils.p007io.core;

import java.nio.ByteBuffer;
import p000.C0522cg;
import p000.C2757rs;
import p000.i44;
import p000.n91;
import p000.vx5;
import p000.w95;
import p000.xv3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteReadPacketExtensions_jvmKt {
    public static final i44 ByteReadPacket(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        C2757rs c2757rs = new C2757rs();
        w95.m10906A(c2757rs, byteBuffer);
        return c2757rs;
    }

    public static final void read(i44 i44Var, n91 n91Var) {
        i44Var.getClass();
        n91Var.getClass();
        C2757rs c2757rsMo4808a = i44Var.mo4808a();
        if (c2757rsMo4808a.mo4810e()) {
            C0522cg.m1952l("Buffer is empty");
            return;
        }
        xv3 xv3Var = c2757rsMo4808a.f14973a;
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
                c2757rsMo4808a.skip(iPosition);
            } else {
                C0522cg.m1953m("Returned too many bytes");
            }
        }
    }

    public static final int readAvailable(i44 i44Var, ByteBuffer byteBuffer) {
        i44Var.getClass();
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        vx5.m10771l(i44Var, byteBuffer);
        return iRemaining - byteBuffer.remaining();
    }

    public static final void readFully(i44 i44Var, ByteBuffer byteBuffer) {
        i44Var.getClass();
        byteBuffer.getClass();
        while (!i44Var.mo4810e() && byteBuffer.hasRemaining()) {
            vx5.m10771l(i44Var, byteBuffer);
        }
    }
}
