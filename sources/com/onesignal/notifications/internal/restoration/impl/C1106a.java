package com.onesignal.notifications.internal.restoration.impl;

import android.content.Context;
import kotlin.coroutines.Continuation;
import p000.z80;

/* JADX INFO: renamed from: com.onesignal.notifications.internal.restoration.impl.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1106a extends z80 {

    /* JADX INFO: renamed from: a */
    public NotificationRestoreWorkManager.NotificationRestoreWorker f3092a;

    /* JADX INFO: renamed from: b */
    public Context f3093b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f3094c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ NotificationRestoreWorkManager.NotificationRestoreWorker f3095d;

    /* JADX INFO: renamed from: e */
    public int f3096e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1106a(NotificationRestoreWorkManager.NotificationRestoreWorker notificationRestoreWorker, Continuation<? super C1106a> continuation) {
        super(continuation);
        this.f3095d = notificationRestoreWorker;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f3094c = obj;
        this.f3096e |= Integer.MIN_VALUE;
        return this.f3095d.mo1170g(this);
    }
}
