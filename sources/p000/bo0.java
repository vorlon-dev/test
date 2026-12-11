package p000;

import io.ktor.sse.ServerSentEventKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class bo0 extends j62 {

    /* JADX INFO: renamed from: e */
    public static final String f1650e = "/".concat("doctypeInternalSubset");

    /* JADX INFO: renamed from: F */
    public final boolean m1587F(String str) {
        return !j74.m6347f(mo6325c(str));
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: r */
    public final String mo1588r() {
        return "#doctype";
    }

    @Override // p000.yt2
    /* JADX INFO: renamed from: v */
    public final void mo1589v(i15 i15Var, tn0 tn0Var) {
        if (tn0Var.f16297f != 1 || m1587F("publicId") || m1587F("systemId")) {
            i15Var.mo4796b("<!DOCTYPE");
        } else {
            i15Var.mo4796b("<!doctype");
        }
        if (m1587F("name")) {
            i15Var.mo4796b(ServerSentEventKt.SPACE).mo4796b(mo6325c("name"));
        }
        if (m1587F("pubSysKey")) {
            i15Var.mo4796b(ServerSentEventKt.SPACE).mo4796b(mo6325c("pubSysKey"));
        }
        if (m1587F("publicId")) {
            i15Var.mo4796b(" \"").mo4796b(mo6325c("publicId")).mo4795a('\"');
        }
        if (m1587F("systemId")) {
            i15Var.mo4796b(" \"").mo4796b(mo6325c("systemId")).mo4795a('\"');
        }
        C2998xf c2998xfMo4254e = mo4254e();
        String str = f1650e;
        if (c2998xfMo4254e.m11281h(str)) {
            i15Var.mo4796b(" [").mo4796b(mo6325c(str)).mo4795a(']');
        }
        i15Var.mo4795a('>');
    }
}
