package p000;

import android.app.NotificationManager;
import android.content.ContentValues;
import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.io.IOException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class c03 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yy2 f1929a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c03(yy2 yy2Var, Continuation<? super c03> continuation) {
        super(2, continuation);
        this.f1929a = yy2Var;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new c03(this.f1929a, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((c03) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws IOException {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        yy2 yy2Var = this.f1929a;
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) yy2Var.f20149a).f3046e;
        context.getClass();
        mw2.f10847a.getClass();
        NotificationManager notificationManagerM7592e = mw2.m7592e(context);
        uk1 uk1Var = yy2Var.f20151c;
        AbstractC2606oe.m8066U(((ch0) uk1Var).m1955a(), "notification", new String[]{"android_notification_id"}, "dismissed = 0 AND opened = 0", null, null, null, new b03(notificationManagerM7592e), 248);
        ContentValues contentValues = new ContentValues();
        contentValues.put("dismissed", new Integer(1));
        ((ch0) uk1Var).m1955a().m2846S("notification", contentValues, "opened = 0", null);
        ((C1536hn) yy2Var.f20153e).m4531c(0);
        return Unit.INSTANCE;
    }
}
