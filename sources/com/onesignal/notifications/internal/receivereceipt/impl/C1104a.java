package com.onesignal.notifications.internal.receivereceipt.impl;

import kotlin.coroutines.Continuation;
import p000.z80;

/* JADX INFO: renamed from: com.onesignal.notifications.internal.receivereceipt.impl.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1104a extends z80 {

    /* JADX INFO: renamed from: a */
    public ReceiveReceiptWorkManager.ReceiveReceiptWorker f3086a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f3087b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ReceiveReceiptWorkManager.ReceiveReceiptWorker f3088c;

    /* JADX INFO: renamed from: d */
    public int f3089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1104a(ReceiveReceiptWorkManager.ReceiveReceiptWorker receiveReceiptWorker, Continuation<? super C1104a> continuation) {
        super(continuation);
        this.f3088c = receiveReceiptWorker;
    }

    @Override // p000.AbstractC2620on
    public final Object invokeSuspend(Object obj) {
        this.f3087b = obj;
        this.f3089d |= Integer.MIN_VALUE;
        return this.f3088c.mo1170g(this);
    }
}
