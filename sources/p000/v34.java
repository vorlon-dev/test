package p000;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class v34 implements dp1, pm1 {

    /* JADX INFO: renamed from: a */
    public final lm2 f17447a;

    /* JADX INFO: renamed from: b */
    public final qt0 f17448b;

    /* JADX INFO: renamed from: c */
    public final String f17449c;

    /* JADX INFO: renamed from: d */
    public final Object f17450d;

    public v34(lm2 lm2Var) {
        lm2Var.getClass();
        this.f17447a = lm2Var;
        this.f17448b = new qt0();
        this.f17449c = "-singleton-";
        this.f17450d = new Object();
        lm2Var.f10081c.mo237d(this);
    }

    /* JADX INFO: renamed from: a */
    public final fm2 m10556a() {
        synchronized (this) {
            fm2 fm2VarM7276f = this.f17447a.m7276f(this.f17449c);
            if (fm2VarM7276f != null) {
                return fm2VarM7276f;
            }
            fm2 fm2VarMo7073g = this.f17447a.mo7073g(null);
            if (fm2VarMo7073g == null) {
                throw new Exception("Unable to initialize model from store " + this.f17447a);
            }
            String str = this.f17449c;
            str.getClass();
            fm2.m3679E(fm2VarMo7073g, TtmlNode.ATTR_ID, str, 12);
            this.f17447a.m7273a(fm2VarMo7073g, "NORMAL");
            return fm2VarMo7073g;
        }
    }

    @Override // p000.pm1
    /* JADX INFO: renamed from: b */
    public final void mo236b(gm2 gm2Var, String str) {
        gm2Var.getClass();
        str.getClass();
        this.f17448b.m9398a(new t34(gm2Var, str));
    }

    @Override // p000.al1
    /* JADX INFO: renamed from: d */
    public final /* bridge */ /* synthetic */ void mo237d(Object obj) {
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public final void m10557e(fm2 fm2Var, String str) {
        synchronized (this.f17450d) {
            fm2 fm2VarM10556a = m10556a();
            fm2VarM10556a.m3698r(fm2Var, this.f17449c);
            this.f17447a.m7279k();
            this.f17448b.m9398a(new u34(fm2VarM10556a, str));
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // p000.pm1
    /* JADX INFO: renamed from: o */
    public final void mo244o(fm2 fm2Var, String str) {
        fm2Var.getClass();
        str.getClass();
    }

    @Override // p000.pm1
    /* JADX INFO: renamed from: p */
    public final void mo245p(fm2 fm2Var, String str) {
        fm2Var.getClass();
        str.getClass();
    }
}
