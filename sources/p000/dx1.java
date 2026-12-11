package p000;

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class dx1 extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ eh1 f3944a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx1(InputConnection inputConnection, eh1 eh1Var) {
        super(inputConnection, false);
        this.f3944a = eh1Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        gr3 gr3Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            gr3Var = new gr3(new fx1(inputContentInfo), 13);
        }
        if (this.f3944a.m3406b(gr3Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
