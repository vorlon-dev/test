package com.ryanheise.audioservice;

import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: renamed from: com.ryanheise.audioservice.c */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1252c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3156a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MethodChannel.Result f3157b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Exception f3158c;

    public /* synthetic */ RunnableC1252c(MethodChannel.Result result, Exception exc, int i) {
        this.f3156a = i;
        this.f3157b = result;
        this.f3158c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3156a;
        Exception exc = this.f3158c;
        MethodChannel.Result result = this.f3157b;
        switch (i) {
            case 0:
                AudioServicePlugin.AudioHandlerInterface.lambda$onMethodCall$4(result, exc);
                break;
            default:
                AudioServicePlugin.AudioHandlerInterface.lambda$onMethodCall$1(result, exc);
                break;
        }
    }
}
