package p000;

import android.app.Activity;
import android.content.Intent;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class px2 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Activity f13745a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Intent f13746b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px2(Activity activity, Intent intent, Continuation<? super px2> continuation) {
        super(2, continuation);
        this.f13745a = activity;
        this.f13746b = intent;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new px2(this.f13745a, this.f13746b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((px2) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        this.f13745a.startActivity(this.f13746b);
        return Unit.INSTANCE;
    }
}
