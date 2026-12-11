package p000;

import android.content.DialogInterface;

/* JADX INFO: renamed from: z7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class DialogInterfaceOnClickListenerC3081z7 implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20370a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20371b;

    public /* synthetic */ DialogInterfaceOnClickListenerC3081z7(Object obj, int i) {
        this.f20370a = i;
        this.f20371b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f20370a;
        Object obj = this.f20371b;
        switch (i2) {
            case 0:
                C1304d8 c1304d8 = C1304d8.f3501a;
                ((InterfaceC0512c8) obj).mo1862a();
                break;
            case 1:
                C1304d8 c1304d9 = C1304d8.f3501a;
                ((InterfaceC0512c8) obj).mo1863b();
                break;
            default:
                fm2.m3685v((e60) ((le1) obj).f9849c.m10556a(), "userRejectedGMSUpdate", true, 12);
                break;
        }
    }
}
