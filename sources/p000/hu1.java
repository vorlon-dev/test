package p000;

import android.view.ViewGroup;
import android.webkit.WebView;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hu1 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ut1 f6805a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f6806b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hu1(ut1 ut1Var, int i, Continuation<? super hu1> continuation) {
        super(2, continuation);
        this.f6805a = ut1Var;
        this.f6806b = i;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new hu1(this.f6805a, this.f6806b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((hu1) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        ut1 ut1Var = this.f6805a;
        WebView webView = ut1Var.f17167a;
        if (webView == null) {
            qd2.m9189d("WebView height update skipped, new height will be used once it is displayed.");
            return Unit.INSTANCE;
        }
        ViewGroup.LayoutParams layoutParams = webView.getLayoutParams();
        if (layoutParams == null) {
            qd2.m9189d("WebView height update skipped because of null layoutParams, new height will be used once it is displayed.");
            return Unit.INSTANCE;
        }
        int i = this.f6806b;
        layoutParams.height = i;
        WebView webView2 = ut1Var.f17167a;
        webView2.getClass();
        webView2.setLayoutParams(layoutParams);
        lo0 lo0Var = ut1Var.f17184r;
        if (lo0Var != null) {
            lo0Var.setParams(ut1Var.m10431d(i, ut1Var.f17178l, ut1Var.f17169c));
        }
        return Unit.INSTANCE;
    }
}
