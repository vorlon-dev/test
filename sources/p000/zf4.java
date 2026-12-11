package p000;

import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zf4 extends yf4 {

    /* JADX INFO: renamed from: k */
    public boolean f20485k;

    @Override // p000.yf4
    /* JADX INFO: renamed from: m */
    public final /* bridge */ /* synthetic */ yf4 mo367f() {
        mo367f();
        return this;
    }

    @Override // p000.yf4, p000.ag4
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public final void mo367f() {
        super.mo367f();
        this.f20485k = true;
    }

    public final String toString() {
        boolean z = this.f20485k;
        String str = z ? "<!" : "<?";
        String str2 = z ? ">" : "?>";
        C2998xf c2998xf = this.f19647g;
        if (c2998xf == null || c2998xf.size() <= 0) {
            StringBuilder sbM1381t = ba0.m1381t(str);
            sbM1381t.append(m11601n());
            sbM1381t.append(str2);
            return sbM1381t.toString();
        }
        StringBuilder sbM1381t2 = ba0.m1381t(str);
        sbM1381t2.append(m11601n());
        sbM1381t2.append(ServerSentEventKt.SPACE);
        sbM1381t2.append(this.f19647g.toString());
        sbM1381t2.append(str2);
        return sbM1381t2.toString();
    }
}
