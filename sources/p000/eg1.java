package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class eg1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4308a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f4309b;

    public eg1(int i) {
        this.f4308a = i;
        switch (i) {
            case 1:
                this.f4309b = new ArrayList();
                break;
            default:
                this.f4309b = new ArrayList(20);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m3382a(Object obj, String str) {
        this.f4309b.add(str + "=" + obj);
    }

    public String toString() {
        switch (this.f4308a) {
            case 1:
                return this.f4309b.toString();
            default:
                return super.toString();
        }
    }
}
