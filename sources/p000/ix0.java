package p000;

import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ix0 extends pa4 implements n91 {

    /* JADX INFO: renamed from: a */
    public int f7582a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ex0 f7583b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix0(ex0 ex0Var, Continuation<? super ix0> continuation) {
        super(1, continuation);
        this.f7583b = ex0Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Continuation continuation) {
        return new ix0(this.f7583b, continuation);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        return ((ix0) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0069 -> B:14:0x0021). Please report as a decompilation issue!!! */
    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i = this.f7582a;
        ex0 ex0Var = this.f7583b;
        if (i != 0) {
            if (i == 1) {
                try {
                    AbstractC2425a.m6890b(obj);
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e2) {
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.WARN, "FeatureFlagsRefreshService: fetch failed", e2);
                }
                ex0Var.getClass();
                this.f7582a = 2;
                if (t93.m9976k(480000L, this) != coroutine_suspended) {
                    if (g36.m4027m(getContext()) || !((ViewTreeObserverOnGlobalLayoutListenerC1093a) ex0Var.f4637a).m2608e()) {
                        return Unit.INSTANCE;
                    }
                    String appId = ((e60) ex0Var.f4638b.m10556a()).getAppId();
                    if (appId.length() > 0) {
                        this.f7582a = 1;
                        if (ex0.m3476a(ex0Var, appId, this) != coroutine_suspended) {
                            ex0Var.getClass();
                            this.f7582a = 2;
                            if (t93.m9976k(480000L, this) != coroutine_suspended) {
                                if (g36.m4027m(getContext())) {
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    } else {
                        ex0Var.getClass();
                        this.f7582a = 2;
                        if (t93.m9976k(480000L, this) != coroutine_suspended) {
                            if (g36.m4027m(getContext())) {
                            }
                            return Unit.INSTANCE;
                        }
                    }
                }
                return coroutine_suspended;
            }
            if (i != 2) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }
        AbstractC2425a.m6890b(obj);
        if (g36.m4027m(getContext())) {
        }
        return Unit.INSTANCE;
    }
}
