package p000;

import java.security.Provider;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class qb3 extends ub3 {

    /* JADX INFO: renamed from: e */
    public final lx4 f14037e;

    /* JADX INFO: renamed from: f */
    public final lx4 f14038f;

    /* JADX INFO: renamed from: g */
    public final lx4 f14039g;

    /* JADX INFO: renamed from: h */
    public final lx4 f14040h;

    /* JADX INFO: renamed from: i */
    public final int f14041i;

    public qb3(lx4 lx4Var, lx4 lx4Var2, lx4 lx4Var3, lx4 lx4Var4, Provider provider, int i) {
        super(provider);
        this.f14037e = lx4Var;
        this.f14038f = lx4Var2;
        this.f14039g = lx4Var3;
        this.f14040h = lx4Var4;
        this.f14041i = i;
    }

    @Override // p000.ub3
    /* JADX INFO: renamed from: c */
    public final void mo9183c(SSLSocket sSLSocket, String str, List list) {
        if (str != null) {
            this.f14037e.m7330H(sSLSocket, Boolean.TRUE);
            this.f14038f.m7330H(sSLSocket, str);
        }
        Class<?> cls = sSLSocket.getClass();
        lx4 lx4Var = this.f14040h;
        if (lx4Var.m7324A(cls) != null) {
            lx4Var.m7331I(sSLSocket, ub3.m10357b(list));
        }
    }

    @Override // p000.ub3
    /* JADX INFO: renamed from: d */
    public final String mo9184d(SSLSocket sSLSocket) {
        byte[] bArr;
        Class<?> cls = sSLSocket.getClass();
        lx4 lx4Var = this.f14039g;
        if (lx4Var.m7324A(cls) == null || (bArr = (byte[]) lx4Var.m7331I(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, eq4.f4537b);
    }

    @Override // p000.ub3
    /* JADX INFO: renamed from: e */
    public final int mo9185e() {
        return this.f14041i;
    }
}
