package p000;

import android.app.NotificationManager;
import android.content.ContentValues;
import android.content.Context;
import androidx.media3.extractor.p003ts.PsExtractor;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import java.io.IOException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class a03 extends pa4 implements ba1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ yy2 f12a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f13b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a03(yy2 yy2Var, String str, Continuation<? super a03> continuation) {
        super(2, continuation);
        this.f12a = yy2Var;
        this.f13b = str;
    }

    @Override // p000.AbstractC2620on
    public final Continuation create(Object obj, Continuation continuation) {
        return new a03(this.f12a, this.f13b, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(Object obj, Object obj2) {
        return ((a03) create((qa0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) throws IOException {
        vz1.getCOROUTINE_SUSPENDED();
        AbstractC2425a.m6890b(obj);
        yy2 yy2Var = this.f12a;
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) yy2Var.f20149a).f3046e;
        context.getClass();
        mw2.f10847a.getClass();
        NotificationManager notificationManagerM7592e = mw2.m7592e(context);
        String[] strArr = {this.f13b};
        uk1 uk1Var = yy2Var.f20151c;
        AbstractC2606oe.m8066U(((ch0) uk1Var).m1955a(), "notification", new String[]{"android_notification_id"}, "group_id = ? AND dismissed = 0 AND opened = 0", strArr, null, null, new zz2(notificationManagerM7592e), PsExtractor.VIDEO_STREAM_MASK);
        ContentValues contentValues = new ContentValues();
        contentValues.put("dismissed", new Integer(1));
        ((ch0) uk1Var).m1955a().m2846S("notification", contentValues, "group_id = ? AND opened = 0 AND dismissed = 0", strArr);
        ((C1536hn) yy2Var.f20153e).m4530b();
        return Unit.INSTANCE;
    }
}
