package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.ar */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class ResultReceiverC0559ar extends ResultReceiver {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ BinderC0560as f2543a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResultReceiverC0559ar(BinderC0560as binderC0560as, Handler handler) {
        super(handler);
        this.f2543a = binderC0560as;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        if (i == 1) {
            this.f2543a.f2544a.trySetResult(3);
        } else if (i == 2) {
            this.f2543a.f2544a.trySetResult(2);
        } else {
            if (i != 3) {
                return;
            }
            this.f2543a.f2544a.trySetResult(1);
        }
    }
}
