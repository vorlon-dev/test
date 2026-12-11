package com.onesignal.notifications.internal.generation.impl;

import kotlin.coroutines.Continuation;
import p000.z80;

/* JADX INFO: renamed from: com.onesignal.notifications.internal.generation.impl.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1099a extends z80 {

    /* JADX INFO: renamed from: a */
    public Object f3076a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f3077b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ NotificationGenerationWorkManager.NotificationGenerationWorker f3078c;

    /* JADX INFO: renamed from: d */
    public int f3079d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1099a(NotificationGenerationWorkManager.NotificationGenerationWorker notificationGenerationWorker, Continuation<? super C1099a> continuation) {
        super(continuation);
        this.f3078c = notificationGenerationWorker;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f3077b = obj;
        this.f3079d |= Integer.MIN_VALUE;
        return this.f3078c.mo1170g(this);
    }
}
