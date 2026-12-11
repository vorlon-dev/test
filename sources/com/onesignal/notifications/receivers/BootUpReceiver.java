package com.onesignal.notifications.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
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
public final class BootUpReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: com.onesignal.notifications.receivers.BootUpReceiver$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1107a extends pa4 implements n91 {

        /* JADX INFO: renamed from: a */
        public int f3097a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Context f3098b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1107a(Context context, Continuation<? super C1107a> continuation) {
            super(1, continuation);
            this.f3098b = context;
        }

        @Override // p000.AbstractC2620on
        public final Continuation create(Continuation continuation) {
            return new C1107a(this.f3098b, continuation);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            return ((C1107a) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.f3097a;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                C1102b c1102b = C1102b.f3081a;
                this.f3097a = 1;
                if (c1102b.m2627b(this.f3098b, this) == coroutine_suspended) {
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
        tx3.m10195y(this, context, "BootUpReceiver", new C1107a(context, null));
    }
}
