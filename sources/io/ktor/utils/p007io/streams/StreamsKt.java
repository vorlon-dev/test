package io.ktor.utils.p007io.streams;

import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.SinkByteWriteChannelKt;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p000.C0522cg;
import p000.C2757rs;
import p000.a34;
import p000.ep3;
import p000.i44;
import p000.ix1;
import p000.j44;
import p000.k44;
import p000.l91;
import p000.lh0;
import p000.n32;
import p000.n91;
import p000.nl3;
import p000.s83;
import p000.xv3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class StreamsKt {
    public static final ByteWriteChannel asByteWriteChannel(OutputStream outputStream) {
        outputStream.getClass();
        return SinkByteWriteChannelKt.asByteWriteChannel(new s83(outputStream));
    }

    public static final i44 asInput(InputStream inputStream) {
        inputStream.getClass();
        return new nl3(new ix1(inputStream));
    }

    public static final InputStream inputStream(i44 i44Var) {
        i44 i44Var2;
        l91 ep3Var;
        i44Var.getClass();
        if (i44Var instanceof nl3) {
            i44Var2 = i44Var;
            ep3Var = new k44(i44Var2, nl3.class, "closed", "getClosed()Z", 0);
        } else {
            i44Var2 = i44Var;
            if (!(i44Var2 instanceof C2757rs)) {
                C0522cg.m1945e();
                return null;
            }
            ep3Var = new ep3(12);
        }
        return new j44(ep3Var, i44Var2);
    }

    public static final i44 readPacketAtLeast(InputStream inputStream, int i) throws IOException {
        inputStream.getClass();
        C2757rs c2757rs = new C2757rs();
        xv3 xv3VarM9637L = c2757rs.m9637L(i);
        byte[] bArr = xv3VarM9637L.f19216a;
        int i2 = xv3VarM9637L.f19218c;
        int i3 = inputStream.read(bArr, i2, bArr.length - i2);
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 == i) {
            xv3VarM9637L.f19218c += i3;
            c2757rs.f14975c += (long) i3;
            return c2757rs;
        }
        if (i3 < 0 || i3 > xv3VarM9637L.m11418a()) {
            a34.m134g(xv3VarM9637L.m11418a(), n32.m7639o(i3, "Invalid number of bytes written: ", ". Should be in 0.."));
            return null;
        }
        if (i3 != 0) {
            xv3VarM9637L.f19218c += i3;
            c2757rs.f14975c += (long) i3;
            return c2757rs;
        }
        if (lh0.m7206E(xv3VarM9637L)) {
            c2757rs.m9641p();
        }
        return c2757rs;
    }

    public static /* synthetic */ i44 readPacketAtLeast$default(InputStream inputStream, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return readPacketAtLeast(inputStream, i);
    }

    public static final void writePacket(OutputStream outputStream, n91 n91Var) {
        outputStream.getClass();
        n91Var.getClass();
        C2757rs c2757rs = new C2757rs();
        n91Var.invoke(c2757rs);
        writePacket(outputStream, c2757rs);
    }

    public static final void writePacket(OutputStream outputStream, i44 i44Var) {
        outputStream.getClass();
        i44Var.getClass();
        i44Var.mo4811k(new s83(outputStream));
    }
}
