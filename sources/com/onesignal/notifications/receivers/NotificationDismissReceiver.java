package com.onesignal.notifications.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.onesignal.notifications.internal.ingress.C1101a;
import com.onesignal.notifications.internal.ingress.C1102b;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import p000.C0522cg;
import p000.C2434kt;
import p000.n91;
import p000.pa4;
import p000.rw1;
import p000.sw1;
import p000.tx3;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class NotificationDismissReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: com.onesignal.notifications.receivers.NotificationDismissReceiver$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1110a extends pa4 implements n91 {

        /* JADX INFO: renamed from: a */
        public int f3106a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f3107b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Intent f3108c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1110a(Context context, Intent intent, Continuation<? super C1110a> continuation) {
            super(1, continuation);
            this.f3107b = context;
            this.f3108c = intent;
        }

        @Override // p000.AbstractC2620on
        public final Continuation create(Continuation continuation) {
            return new C1110a(this.f3107b, this.f3108c, continuation);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            return ((C1110a) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) throws JSONException {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.f3106a;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                C1102b c1102b = C1102b.f3081a;
                this.f3106a = 1;
                c1102b.getClass();
                Intent intent = this.f3108c;
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = new Bundle();
                }
                int i2 = extras.getInt("androidNotificationId", 0);
                String string = extras.getString("summary");
                if (string == null) {
                    string = "";
                }
                C2434kt.f9439a.getClass();
                String strM6918b = C2434kt.m6918b(extras);
                sw1 sw1Var = new sw1("dismiss:" + i2 + ':' + string + ':' + strM6918b.hashCode(), rw1.DISMISS, intent.getAction(), strM6918b, System.currentTimeMillis(), 0, 32, null);
                C1101a.a aVar = C1101a.Companion;
                Context context = this.f3107b;
                aVar.m2625a(context).m2624i(sw1Var);
                Object objM2629d = c1102b.m2629d(context, this);
                if (objM2629d != vz1.getCOROUTINE_SUSPENDED()) {
                    objM2629d = Unit.INSTANCE;
                }
                if (objM2629d == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        tx3.m10195y(this, context, "NotificationDismissReceiver", new C1110a(context, intent, null));
    }
}
