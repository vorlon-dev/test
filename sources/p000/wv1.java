package p000;

import java.io.IOException;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wv1 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ rv1 f18562a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f18563b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv1(rv1 rv1Var, List<at1> list, Continuation<? super wv1> continuation) {
        super(2, continuation);
        this.f18562a = rv1Var;
        this.f18563b = list;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new wv1(this.f18562a, this.f18563b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((wv1) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws IOException {
        rv1 rv1Var = this.f18562a;
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        try {
            AbstractC2606oe.m8066U(((ch0) rv1Var.f15027a).m1955a(), "in_app_message", null, null, null, null, null, new vv1(rv1Var, this.f18563b), 254);
        } catch (JSONException e) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "Generating JSONArray from iam click ids:JSON Failed.", e);
        }
        return Unit.INSTANCE;
    }
}
