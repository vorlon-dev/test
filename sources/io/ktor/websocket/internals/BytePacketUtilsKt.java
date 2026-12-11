package io.ktor.websocket.internals;

import io.ktor.utils.p007io.core.ByteReadPacketKt;
import java.util.Arrays;
import p000.C2757rs;
import p000.g36;
import p000.i44;
import p000.xv3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class BytePacketUtilsKt {
    public static final boolean endsWith(i44 i44Var, byte[] bArr) {
        i44Var.getClass();
        bArr.getClass();
        C2757rs c2757rsMo4808a = i44Var.mo4808a();
        C2757rs c2757rs = new C2757rs();
        if (c2757rsMo4808a.f14975c != 0) {
            xv3 xv3Var = c2757rsMo4808a.f14973a;
            xv3Var.getClass();
            xv3 xv3VarM11423f = xv3Var.m11423f();
            c2757rs.f14973a = xv3VarM11423f;
            c2757rs.f14974b = xv3VarM11423f;
            for (xv3 xv3Var2 = xv3Var.f19221f; xv3Var2 != null; xv3Var2 = xv3Var2.f19221f) {
                xv3 xv3Var3 = c2757rs.f14974b;
                xv3Var3.getClass();
                xv3 xv3VarM11423f2 = xv3Var2.m11423f();
                xv3Var3.m11422e(xv3VarM11423f2);
                c2757rs.f14974b = xv3VarM11423f2;
            }
            c2757rs.f14975c = c2757rsMo4808a.f14975c;
        }
        ByteReadPacketKt.discard(c2757rs, ByteReadPacketKt.getRemaining(c2757rs) - ((long) bArr.length));
        return Arrays.equals(g36.m4030p(c2757rs, -1), bArr);
    }
}
