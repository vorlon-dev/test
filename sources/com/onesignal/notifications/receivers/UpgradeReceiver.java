package com.onesignal.notifications.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.onesignal.notifications.internal.ingress.C1102b;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.n91;
import p000.pa4;
import p000.tx3;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class UpgradeReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: com.onesignal.notifications.receivers.UpgradeReceiver$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1111a extends pa4 implements n91 {

        /* JADX INFO: renamed from: a */
        public int f3109a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f3110b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1111a(Context context, Continuation<? super C1111a> continuation) {
            super(1, continuation);
            this.f3110b = context;
        }

        @Override // p000.AbstractC2620on
        public final Continuation create(Continuation continuation) {
            return new C1111a(this.f3110b, continuation);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            return ((C1111a) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.f3109a;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                C1102b c1102b = C1102b.f3081a;
                this.f3109a = 1;
                if (c1102b.m2627b(this.f3110b, this) == coroutine_suspended) {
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
        if (Build.VERSION.SDK_INT == 24) {
            return;
        }
        tx3.m10195y(this, context, "UpgradeReceiver", new C1111a(context, null));
    }
}
