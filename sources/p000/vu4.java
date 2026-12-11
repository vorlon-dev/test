package p000;

import android.app.Activity;
import java.util.Arrays;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vu4 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ju4 f17873a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu4(ju4 ju4Var, Continuation<? super vu4> continuation) {
        super(2, continuation);
        this.f17873a = ju4Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new vu4(this.f17873a, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((vu4) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        i13 i13Var = this.f17873a.f8723h;
        if (i13Var == null) {
            return Unit.INSTANCE;
        }
        ct4 ct4Var = ct4.f3260a;
        Activity activity = this.f17873a.f8717b;
        ct4Var.getClass();
        int[] iArrM2791b = ct4.m2791b(activity);
        i13Var.evaluateJavascript(String.format("if (typeof setSafeAreaInsets === 'function') { setSafeAreaInsets(%s); }", Arrays.copyOf(new Object[]{String.format("{\n   top: %d,\n   bottom: %d,\n   right: %d,\n   left: %d,\n}", Arrays.copyOf(new Object[]{new Integer(iArrM2791b[0]), new Integer(iArrM2791b[1]), new Integer(iArrM2791b[2]), new Integer(iArrM2791b[3])}, 4))}, 1)), null);
        return Unit.INSTANCE;
    }
}
