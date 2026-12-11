package p000;

import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ot3 {
    private static final nt3 Companion = new nt3();

    /* JADX INFO: renamed from: a */
    public final pt3 f12903a;

    /* JADX INFO: renamed from: b */
    public final C2465le f12904b;

    /* JADX INFO: renamed from: e */
    public boolean f12907e;

    /* JADX INFO: renamed from: f */
    public Bundle f12908f;

    /* JADX INFO: renamed from: g */
    public boolean f12909g;

    /* JADX INFO: renamed from: c */
    public final xp0 f12905c = new xp0(29);

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f12906d = new LinkedHashMap();

    /* JADX INFO: renamed from: h */
    public boolean f12910h = true;

    public ot3(pt3 pt3Var, C2465le c2465le) {
        this.f12903a = pt3Var;
        this.f12904b = c2465le;
    }

    /* JADX INFO: renamed from: a */
    public final void m8650a() {
        pt3 pt3Var = this.f12903a;
        if (((i72) pt3Var.getLifecycle()).f7024d != v62.f17490b) {
            C0522cg.m1953m("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.f12907e) {
                C0522cg.m1953m("SavedStateRegistry was already attached.");
                return;
            }
            this.f12904b.invoke();
            pt3Var.getLifecycle().mo4828a(new r40(this, 2));
            this.f12907e = true;
        }
    }
}
