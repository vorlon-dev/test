package p000;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.C0618a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class i95 extends m21 {
    public static final Parcelable.Creator<i95> CREATOR = new p55(20);

    /* JADX INFO: renamed from: A */
    public uk5 f7076A;

    /* JADX INFO: renamed from: B */
    public List f7077B;

    /* JADX INFO: renamed from: a */
    public ue5 f7078a;

    /* JADX INFO: renamed from: b */
    public jg6 f7079b;

    /* JADX INFO: renamed from: c */
    public String f7080c;

    /* JADX INFO: renamed from: d */
    public String f7081d;

    /* JADX INFO: renamed from: e */
    public ArrayList f7082e;

    /* JADX INFO: renamed from: f */
    public ArrayList f7083f;

    /* JADX INFO: renamed from: v */
    public String f7084v;

    /* JADX INFO: renamed from: w */
    public Boolean f7085w;

    /* JADX INFO: renamed from: x */
    public hb5 f7086x;

    /* JADX INFO: renamed from: y */
    public boolean f7087y;

    /* JADX INFO: renamed from: z */
    public wl5 f7088z;

    public i95(C0618a c0618a, ArrayList arrayList) {
        lh0.m7228k(c0618a);
        this.f7080c = c0618a.getName();
        this.f7081d = "com.google.firebase.auth.internal.DefaultFirebaseUser";
        this.f7084v = "2";
        mo4877l(arrayList);
    }

    @Override // p000.rp4
    /* JADX INFO: renamed from: a */
    public final String mo4869a() {
        return this.f7079b.f8450v;
    }

    @Override // p000.rp4
    /* JADX INFO: renamed from: c */
    public final String mo4870c() {
        return this.f7079b.f8446c;
    }

    @Override // p000.rp4
    /* JADX INFO: renamed from: e */
    public final Uri mo4871e() {
        return this.f7079b.mo4871e();
    }

    @Override // p000.rp4
    /* JADX INFO: renamed from: f */
    public final boolean mo4872f() {
        return this.f7079b.f8451w;
    }

    @Override // p000.rp4
    /* JADX INFO: renamed from: g */
    public final String mo4873g() {
        return this.f7079b.f8445b;
    }

    @Override // p000.rp4
    public final String getUid() {
        return this.f7079b.f8444a;
    }

    @Override // p000.rp4
    /* JADX INFO: renamed from: h */
    public final String mo4874h() {
        return this.f7079b.f8449f;
    }

    @Override // p000.m21
    /* JADX INFO: renamed from: i */
    public final String mo4875i() {
        String str;
        Map map;
        ue5 ue5Var = this.f7078a;
        if (ue5Var == null || (str = ue5Var.f16940b) == null || (map = (Map) qk5.m9291a(str).f6498b.get("firebase")) == null) {
            return null;
        }
        return (String) map.get("tenant");
    }

    @Override // p000.m21
    /* JADX INFO: renamed from: j */
    public final boolean mo4876j() {
        String str;
        Boolean bool = this.f7085w;
        if (bool == null || bool.booleanValue()) {
            ue5 ue5Var = this.f7078a;
            if (ue5Var != null) {
                Map map = (Map) qk5.m9291a(ue5Var.f16940b).f6498b.get("firebase");
                str = map != null ? (String) map.get("sign_in_provider") : null;
            } else {
                str = "";
            }
            boolean z = true;
            if (this.f7082e.size() > 1 || (str != null && str.equals("custom"))) {
                z = false;
            }
            this.f7085w = Boolean.valueOf(z);
        }
        return this.f7085w.booleanValue();
    }

    @Override // p000.m21
    /* JADX INFO: renamed from: l */
    public final synchronized i95 mo4877l(List list) {
        try {
            lh0.m7228k(list);
            this.f7082e = new ArrayList(list.size());
            this.f7083f = new ArrayList(list.size());
            for (int i = 0; i < list.size(); i++) {
                rp4 rp4Var = (rp4) list.get(i);
                if (rp4Var.mo4873g().equals("firebase")) {
                    this.f7079b = (jg6) rp4Var;
                } else {
                    this.f7083f.add(rp4Var.mo4873g());
                }
                this.f7082e.add((jg6) rp4Var);
            }
            if (this.f7079b == null) {
                this.f7079b = (jg6) this.f7082e.get(0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // p000.m21
    /* JADX INFO: renamed from: m */
    public final void mo4878m(ArrayList arrayList) {
        uk5 uk5Var;
        if (arrayList.isEmpty()) {
            uk5Var = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                an2 an2Var = (an2) it.next();
                if (an2Var instanceof bb3) {
                    arrayList2.add((bb3) an2Var);
                } else if (an2Var instanceof sj4) {
                    arrayList3.add((sj4) an2Var);
                }
            }
            uk5Var = new uk5(arrayList2, arrayList3);
        }
        this.f7076A = uk5Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10275e0(parcel, 1, this.f7078a, i);
        u30.m10275e0(parcel, 2, this.f7079b, i);
        u30.m10277f0(parcel, 3, this.f7080c);
        u30.m10277f0(parcel, 4, this.f7081d);
        u30.m10283i0(parcel, this.f7082e, 5);
        u30.m10279g0(parcel, this.f7083f, 6);
        u30.m10277f0(parcel, 7, this.f7084v);
        u30.m10262W(parcel, 8, Boolean.valueOf(mo4876j()));
        u30.m10275e0(parcel, 9, this.f7086x, i);
        boolean z = this.f7087y;
        u30.m10303u0(parcel, 10, 4);
        parcel.writeInt(z ? 1 : 0);
        u30.m10275e0(parcel, 11, this.f7088z, i);
        u30.m10275e0(parcel, 12, this.f7076A, i);
        u30.m10283i0(parcel, this.f7077B, 13);
        u30.m10313z0(parcel, iM10305v0);
    }
}
