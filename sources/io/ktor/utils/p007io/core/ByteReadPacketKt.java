package io.ktor.utils.p007io.core;

import io.ktor.utils.p007io.pool.ObjectPool;
import java.io.EOFException;
import p000.C2757rs;
import p000.dc0;
import p000.g36;
import p000.i44;
import p000.n91;
import p000.nl3;
import p000.y34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ByteReadPacketKt {
    private static final i44 ByteReadPacketEmpty = new C2757rs();

    public static final i44 ByteReadPacket(byte[] bArr, int i, int i2) {
        bArr.getClass();
        C2757rs c2757rs = new C2757rs();
        c2757rs.write(bArr, i, i2 + i);
        return c2757rs;
    }

    public static /* synthetic */ i44 ByteReadPacket$default(byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return ByteReadPacket(bArr, i, i2);
    }

    public static final C2757rs Sink(ObjectPool<?> objectPool) {
        objectPool.getClass();
        return new C2757rs();
    }

    public static final i44 copy(i44 i44Var) {
        i44Var.getClass();
        return i44Var.peek();
    }

    public static final long discard(i44 i44Var, long j) {
        i44Var.getClass();
        i44Var.request(j);
        long jMin = Math.min(j, getRemaining(i44Var));
        i44Var.mo4808a().skip(jMin);
        return jMin;
    }

    public static /* synthetic */ long discard$default(i44 i44Var, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = Long.MAX_VALUE;
        }
        return discard(i44Var, j);
    }

    public static final i44 getByteReadPacketEmpty() {
        return ByteReadPacketEmpty;
    }

    public static final long getRemaining(i44 i44Var) {
        i44Var.getClass();
        return i44Var.mo4808a().f14975c;
    }

    public static final <T> T preview(i44 i44Var, n91 n91Var) throws Exception {
        i44Var.getClass();
        n91Var.getClass();
        nl3 nl3VarPeek = i44Var.mo4808a().peek();
        try {
            T t = (T) n91Var.invoke(nl3VarPeek);
            dc0.m2972M(nl3VarPeek, null);
            return t;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                dc0.m2972M(nl3VarPeek, th);
                throw th2;
            }
        }
    }

    public static final int readAvailable(i44 i44Var, C2757rs c2757rs) {
        i44Var.getClass();
        c2757rs.getClass();
        long j = i44Var.mo4808a().f14975c;
        c2757rs.mo7530r(i44Var);
        return (int) j;
    }

    public static final void readFully(i44 i44Var, byte[] bArr, int i, int i2) throws EOFException {
        i44Var.getClass();
        bArr.getClass();
        g36.m4031q(i44Var, bArr, i, i2 + i);
    }

    public static /* synthetic */ void readFully$default(i44 i44Var, byte[] bArr, int i, int i2, int i3, Object obj) throws EOFException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        readFully(i44Var, bArr, i, i2);
    }

    public static final short readShortLittleEndian(i44 i44Var) {
        i44Var.getClass();
        C2757rs c2757rsMo4808a = i44Var.mo4808a();
        c2757rsMo4808a.getClass();
        return Short.reverseBytes(c2757rsMo4808a.readShort());
    }

    public static final void release(i44 i44Var) throws Exception {
        i44Var.getClass();
        i44Var.close();
    }

    public static final void takeWhile(i44 i44Var, n91 n91Var) {
        i44Var.getClass();
        n91Var.getClass();
        while (!i44Var.mo4810e() && ((Boolean) n91Var.invoke(i44Var.mo4808a())).booleanValue()) {
        }
    }

    public static final C2757rs Sink() {
        return new C2757rs();
    }

    public static /* synthetic */ void ByteReadPacket$annotations() {
    }

    public static /* synthetic */ void getRemaining$annotations(i44 i44Var) {
    }

    public static final <T> T preview(y34 y34Var, n91 n91Var) throws Exception {
        y34Var.getClass();
        n91Var.getClass();
        nl3 nl3VarPeek = y34Var.mo7528a().peek();
        try {
            T t = (T) n91Var.invoke(nl3VarPeek);
            dc0.m2972M(nl3VarPeek, null);
            return t;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                dc0.m2972M(nl3VarPeek, th);
                throw th2;
            }
        }
    }
}
