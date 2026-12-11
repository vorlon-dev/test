package p000;

import android.content.Context;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class s54 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ l91 f15204a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s54(l91 l91Var) {
        super(0);
        this.f15204a = l91Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        t54 t54Var = t54.f15872a;
        Context context = (Context) this.f15204a.invoke();
        if (context == null) {
            C2829tc.f16030a.getClass();
            context = C2829tc.f16031b;
        }
        t54Var.getClass();
        if (context == null) {
            Log.e("OneSignal", "startup flags: no application context, all off for this process");
        }
        if (context != null) {
            return new mf3(context);
        }
        return null;
    }
}
