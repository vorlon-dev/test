package p000;

import java.util.Locale;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class u73 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f16823a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f16824b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ e83 f16825c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u73(String str, String str2, e83 e83Var, Continuation<? super u73> continuation) {
        super(2, continuation);
        this.f16823a = str;
        this.f16824b = str2;
        this.f16825c = e83Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new u73(this.f16823a, this.f16824b, this.f16825c, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((u73) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        StringBuilder sb = new StringBuilder("NOT EXISTS(SELECT NULL FROM ");
        sb.append(this.f16823a);
        sb.append(" n WHERE n.");
        sb.append(this.f16824b);
        sb.append(" = channel_influence_id AND channel_type = \"");
        String string = kw1.NOTIFICATION.toString();
        Locale locale = Locale.ROOT;
        locale.getClass();
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        sb.append(lowerCase);
        sb.append("\")");
        ((ch0) this.f16825c.f4147a).m1955a().m2848b("cached_unique_outcome", sb.toString(), null);
        return Unit.INSTANCE;
    }
}
