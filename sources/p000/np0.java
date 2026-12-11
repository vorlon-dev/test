package p000;

import java.util.ArrayList;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class np0 extends TimerTask {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ jp0 f11292a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f11293b;

    public np0(jp0 jp0Var, String str) {
        this.f11292a = jp0Var;
        this.f11293b = str;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        jp0 jp0Var = this.f11292a;
        ArrayList arrayList = jp0Var.f8602d;
        String str = this.f11293b;
        arrayList.remove(str);
        jp0Var.f8601c.m9398a(new mp0(str));
    }
}
