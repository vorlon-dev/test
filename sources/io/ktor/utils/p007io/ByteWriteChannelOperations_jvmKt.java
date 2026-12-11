package io.ktor.utils.p007io;

import io.ktor.utils.p007io.core.OutputArraysJVMKt;
import java.nio.ByteBuffer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2757rs;
import p000.a34;
import p000.lh0;
import p000.n32;
import p000.n91;
import p000.vc4;
import p000.vz1;
import p000.w95;
import p000.xv3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteWriteChannelOperations_jvmKt {
    public static final Object write(ByteWriteChannel byteWriteChannel, int i, n91 n91Var, Continuation<? super Unit> continuation) {
        C2757rs c2757rsMo7528a = byteWriteChannel.getWriteBuffer().mo7528a();
        xv3 xv3VarM9637L = c2757rsMo7528a.m9637L(i);
        byte[] bArr = xv3VarM9637L.f19216a;
        int i2 = xv3VarM9637L.f19218c;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i2, bArr.length - i2);
        byteBufferWrap.getClass();
        n91Var.invoke(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - i2;
        if (iPosition == i) {
            xv3VarM9637L.f19218c += iPosition;
            c2757rsMo7528a.f14975c += (long) iPosition;
        } else {
            if (iPosition < 0 || iPosition > xv3VarM9637L.m11418a()) {
                a34.m134g(xv3VarM9637L.m11418a(), n32.m7639o(iPosition, "Invalid number of bytes written: ", ". Should be in 0.."));
                return null;
            }
            if (iPosition != 0) {
                xv3VarM9637L.f19218c += iPosition;
                c2757rsMo7528a.f14975c += (long) iPosition;
            } else if (lh0.m7206E(xv3VarM9637L)) {
                c2757rsMo7528a.m9641p();
            }
        }
        Object objFlush = byteWriteChannel.flush(continuation);
        return objFlush == vz1.getCOROUTINE_SUSPENDED() ? objFlush : Unit.INSTANCE;
    }

    public static /* synthetic */ Object write$default(ByteWriteChannel byteWriteChannel, int i, n91 n91Var, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return write(byteWriteChannel, i, n91Var, continuation);
    }

    public static final int writeAvailable(ByteWriteChannel byteWriteChannel, int i, n91 n91Var) {
        byteWriteChannel.getClass();
        n91Var.getClass();
        if (i <= 0) {
            C0522cg.m1952l("min should be positive");
            return 0;
        }
        if (i > 1048576) {
            C0522cg.m1951k(vc4.m10662o(i, "Min(", ") shouldn't be greater than 1048576"));
            return 0;
        }
        if (byteWriteChannel.isClosedForWrite()) {
            return -1;
        }
        C2757rs c2757rsMo7528a = byteWriteChannel.getWriteBuffer().mo7528a();
        xv3 xv3VarM9637L = c2757rsMo7528a.m9637L(i);
        byte[] bArr = xv3VarM9637L.f19216a;
        int i2 = xv3VarM9637L.f19218c;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i2, bArr.length - i2);
        byteBufferWrap.getClass();
        n91Var.invoke(byteBufferWrap);
        int iPosition = byteBufferWrap.position() - i2;
        int iPosition2 = byteBufferWrap.position() - i2;
        if (iPosition2 == i) {
            xv3VarM9637L.f19218c += iPosition2;
            c2757rsMo7528a.f14975c += (long) iPosition2;
            return iPosition;
        }
        if (iPosition2 < 0 || iPosition2 > xv3VarM9637L.m11418a()) {
            a34.m134g(xv3VarM9637L.m11418a(), n32.m7639o(iPosition2, "Invalid number of bytes written: ", ". Should be in 0.."));
            return 0;
        }
        if (iPosition2 != 0) {
            xv3VarM9637L.f19218c += iPosition2;
            c2757rsMo7528a.f14975c += (long) iPosition2;
            return iPosition;
        }
        if (lh0.m7206E(xv3VarM9637L)) {
            c2757rsMo7528a.m9641p();
        }
        return iPosition;
    }

    public static /* synthetic */ int writeAvailable$default(ByteWriteChannel byteWriteChannel, int i, n91 n91Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return writeAvailable(byteWriteChannel, i, n91Var);
    }

    public static final Object writeByteBuffer(ByteWriteChannel byteWriteChannel, ByteBuffer byteBuffer, Continuation<? super Unit> continuation) {
        OutputArraysJVMKt.writeByteBuffer(byteWriteChannel.getWriteBuffer(), byteBuffer);
        Object objFlush = byteWriteChannel.flush(continuation);
        return objFlush == vz1.getCOROUTINE_SUSPENDED() ? objFlush : Unit.INSTANCE;
    }

    public static final Object writeFully(ByteWriteChannel byteWriteChannel, ByteBuffer byteBuffer, Continuation<? super Unit> continuation) {
        OutputArraysJVMKt.writeByteBuffer(byteWriteChannel.getWriteBuffer(), byteBuffer);
        Object objFlush = byteWriteChannel.flush(continuation);
        return objFlush == vz1.getCOROUTINE_SUSPENDED() ? objFlush : Unit.INSTANCE;
    }

    public static final void writeAvailable(ByteWriteChannel byteWriteChannel, ByteBuffer byteBuffer) {
        byteWriteChannel.getClass();
        byteBuffer.getClass();
        w95.m10906A(byteWriteChannel.getWriteBuffer(), byteBuffer);
    }
}
