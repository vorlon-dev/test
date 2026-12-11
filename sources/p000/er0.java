package p000;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class er0 extends oq0 {

    /* JADX INFO: renamed from: a */
    public final WeakReference f4538a;

    public er0(EditText editText) {
        this.f4538a = new WeakReference(editText);
    }

    @Override // p000.oq0
    /* JADX INFO: renamed from: a */
    public final void mo3437a() {
        fr0.m3852a((EditText) this.f4538a.get(), 1);
    }
}
