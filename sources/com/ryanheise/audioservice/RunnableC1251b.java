package com.ryanheise.audioservice;

import io.flutter.plugin.common.MethodChannel;

/* JADX INFO: renamed from: com.ryanheise.audioservice.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1251b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3154a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MethodChannel.Result f3155b;

    public /* synthetic */ RunnableC1251b(int i, MethodChannel.Result result) {
        this.f3154a = i;
        this.f3155b = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f3154a;
        MethodChannel.Result result = this.f3155b;
        switch (i) {
            case 0:
                result.success(null);
                break;
            default:
                result.success(null);
                break;
        }
    }
}
