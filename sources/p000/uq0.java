package p000;

import android.text.Editable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class uq0 extends Editable.Factory {

    /* JADX INFO: renamed from: a */
    public static final Object f17117a = new Object();

    /* JADX INFO: renamed from: b */
    public static volatile uq0 f17118b;

    /* JADX INFO: renamed from: c */
    public static Class f17119c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f17119c;
        return cls != null ? new m44(cls, charSequence) : super.newEditable(charSequence);
    }
}
