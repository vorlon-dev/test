package p000;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class cz0 implements q00 {

    /* JADX INFO: renamed from: a */
    public final File f3328a;

    /* JADX INFO: renamed from: b */
    public final hx3 f3329b;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f3330c;

    public cz0(File file, hx3 hx3Var) {
        hx3Var.getClass();
        this.f3328a = file;
        this.f3329b = hx3Var;
        this.f3330c = new AtomicBoolean(false);
    }

    @Override // p000.q00
    public final void close() {
        this.f3330c.set(true);
    }
}
