package p000;

import android.app.Activity;
import android.app.AlertDialog;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class pd2 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ gc2 f13357a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f13358b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd2(gc2 gc2Var, String str, Continuation<? super pd2> continuation) {
        super(1, continuation);
        this.f13357a = gc2Var;
        this.f13358b = str;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new pd2(this.f13357a, this.f13358b, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((pd2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        qd2.f14085a.getClass();
        ck1 ck1Var = qd2.f14086b;
        Activity activity = ck1Var != null ? ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3047f : null;
        if (activity != null) {
            new AlertDialog.Builder(activity).setTitle(this.f13357a.toString()).setMessage(this.f13358b).show();
        }
        return Unit.INSTANCE;
    }
}
