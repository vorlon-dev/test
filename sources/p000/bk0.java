package p000;

import android.content.Context;
import android.view.View;
import java.util.Collection;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class bk0 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1593a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1594b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bk0(Object obj, int i) {
        super(1);
        this.f1593a = i;
        this.f1594b = obj;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        int i = this.f1593a;
        Object obj2 = this.f1594b;
        switch (i) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                View view = (View) entry.getValue();
                WeakHashMap weakHashMap = cs4.f3237a;
                return Boolean.valueOf(h10.m4394x0((Collection) obj2, view.getTransitionName()));
            case 1:
                Throwable th = (Throwable) obj;
                b04 b04Var = ((s12) obj2).f15121a;
                if (th == null) {
                    if (!b04Var.isDone()) {
                        C0522cg.m1952l("Failed requirement.");
                        return null;
                    }
                } else if (th instanceof CancellationException) {
                    b04Var.cancel(true);
                } else {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        th = cause;
                    }
                    b04Var.m1305j(th);
                }
                return Unit.INSTANCE;
            default:
                ((Context) obj).getClass();
                return new hi2((Context) obj2, 0);
        }
    }
}
