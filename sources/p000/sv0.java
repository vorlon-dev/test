package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class sv0 {

    /* JADX INFO: renamed from: a */
    public final String f15708a;

    /* JADX INFO: renamed from: b */
    public final zv0.C3111b f15709b;

    /* JADX INFO: renamed from: c */
    public final boolean f15710c;

    public sv0(String str, zv0.C3111b c3111b, boolean z) {
        str.getClass();
        this.f15708a = str;
        this.f15709b = c3111b;
        this.f15710c = z;
    }

    /* JADX INFO: renamed from: a */
    public final String m9914a() {
        StringBuilder sb = new StringBuilder("firebase_messaging_installation_id_enabled=");
        sb.append(this.f15708a);
        sb.append(", defaultFirebaseApp=");
        sb.append(this.f15709b != null);
        sb.append(", registerApi=");
        sb.append(this.f15710c);
        return sb.toString();
    }
}
