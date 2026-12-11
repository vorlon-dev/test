package p000;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zx2 extends Activity implements w43 {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        b43.f1297a.getClass();
        b43.m1329f(this);
        xd4.m11264f(false, new yx2(this, null));
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        b43.f1297a.getClass();
        b43.m1329f(this);
        xd4.m11264f(false, new yx2(this, null));
    }
}
