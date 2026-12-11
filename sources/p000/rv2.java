package p000;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import androidx.media3.exoplayer.rtsp.SessionDescription;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class rv2 extends sv2 {

    /* JADX INFO: renamed from: d */
    public boolean f15033d;

    /* JADX INFO: renamed from: f */
    public IconCompat f15035f;

    /* JADX INFO: renamed from: g */
    public IconCompat f15036g;

    /* JADX INFO: renamed from: h */
    public IconCompat f15037h;

    /* JADX INFO: renamed from: a */
    public ArrayList f15030a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public ArrayList f15031b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public int f15032c = 0;

    /* JADX INFO: renamed from: e */
    public boolean f15034e = true;

    /* JADX INFO: renamed from: c */
    public static IconCompat m9669c(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        if (parcelable instanceof Icon) {
            return IconCompat.m500b((Icon) parcelable);
        }
        if (!(parcelable instanceof Bitmap)) {
            return null;
        }
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f631b = (Bitmap) parcelable;
        return iconCompat;
    }

    @Override // p000.sv2
    public final void addCompatExtras(Bundle bundle) {
        super.addCompatExtras(bundle);
        if (Build.VERSION.SDK_INT < 36) {
            ArrayList arrayList = this.f15030a;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            if (arrayList != null && !arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    qv2 qv2Var = (qv2) arrayList.get(i);
                    if (qv2Var.f14415a > 0) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt(SessionDescription.ATTR_LENGTH, qv2Var.f14415a);
                        bundle2.putInt(TtmlNode.ATTR_ID, qv2Var.f14416b);
                        bundle2.putInt("colorInt", qv2Var.f14417c);
                        arrayList2.add(bundle2);
                    }
                }
            }
            bundle.putParcelableArrayList("android.progressSegments", arrayList2);
            ArrayList arrayList3 = this.f15031b;
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                    pv2 pv2Var = (pv2) arrayList3.get(i2);
                    if (pv2Var.f13706a >= 0) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putInt("position", pv2Var.f13706a);
                        bundle3.putInt(TtmlNode.ATTR_ID, pv2Var.f13707b);
                        bundle3.putInt("colorInt", pv2Var.f13708c);
                        arrayList4.add(bundle3);
                    }
                }
            }
            bundle.putParcelableArrayList("android.progressPoints", arrayList4);
            bundle.putInt("android.progress", this.f15032c);
            bundle.putBoolean("android.progressIndeterminate", this.f15033d);
            bundle.putInt("android.progressMax", m9670d());
            bundle.putBoolean("android.styledByProgress", this.f15034e);
            bv2 bv2Var = this.mBuilder;
            Context context = bv2Var != null ? bv2Var.f1767a : null;
            if (context == null) {
                return;
            }
            IconCompat iconCompat = this.f15035f;
            if (iconCompat != null) {
                bundle.putParcelable("android.progressTrackerIcon", iconCompat.m506h(context));
            } else {
                bundle.remove("android.progressTrackerIcon");
            }
            IconCompat iconCompat2 = this.f15036g;
            if (iconCompat2 != null) {
                bundle.putParcelable("android.progressStartIcon", iconCompat2.m506h(context));
            } else {
                bundle.remove("android.progressStartIcon");
            }
            IconCompat iconCompat3 = this.f15037h;
            if (iconCompat3 != null) {
                bundle.putParcelable("android.progressEndIcon", iconCompat3.m506h(context));
            } else {
                bundle.remove("android.progressEndIcon");
            }
        }
    }

    @Override // p000.sv2
    public final void apply(su2 su2Var) {
        Notification.Builder builder = ((tv2) su2Var).f16519b;
        if (Build.VERSION.SDK_INT < 36) {
            int iM9670d = m9670d();
            builder.setProgress(iM9670d, Math.min(this.f15032c, iM9670d), this.f15033d);
            return;
        }
        Context context = ((tv2) su2Var).f16518a;
        Notification.ProgressStyle progressStyleM1637b = AbstractC0492bt.m1637b();
        ov2.m8705h(progressStyleM1637b, this.f15034e);
        ov2.m8698a(progressStyleM1637b, this.f15032c);
        ov2.m8700c(progressStyleM1637b, this.f15033d);
        IconCompat iconCompat = this.f15036g;
        ov2.m8703f(progressStyleM1637b, iconCompat != null ? iconCompat.m506h(context) : null);
        IconCompat iconCompat2 = this.f15037h;
        ov2.m8699b(progressStyleM1637b, iconCompat2 != null ? iconCompat2.m506h(context) : null);
        IconCompat iconCompat3 = this.f15035f;
        ov2.m8704g(progressStyleM1637b, iconCompat3 != null ? iconCompat3.m506h(context) : null);
        ov2.m8701d(progressStyleM1637b, this.f15031b);
        ov2.m8702e(progressStyleM1637b, this.f15030a);
        builder.setStyle(progressStyleM1637b);
    }

    @Override // p000.sv2
    public final void clearCompatExtraKeys(Bundle bundle) {
        super.clearCompatExtraKeys(bundle);
        bundle.remove("android.progressSegments");
        bundle.remove("android.progress");
        bundle.remove("android.styledByProgress");
        bundle.remove("android.progressTrackerIcon");
        bundle.remove("android.progressStartIcon");
        bundle.remove("android.progressEndIcon");
        bundle.remove("android.progressPoints");
        bundle.remove("android.progressIndeterminate");
    }

    /* JADX INFO: renamed from: d */
    public final int m9670d() {
        ArrayList arrayList = this.f15030a;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i = 0;
            int iAddExact = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                int i3 = ((qv2) arrayList.get(i2)).f14415a;
                if (i3 > 0) {
                    try {
                        iAddExact = Math.addExact(iAddExact, i3);
                        i++;
                    } catch (ArithmeticException unused) {
                        return 100;
                    }
                }
            }
            if (i != 0) {
                return iAddExact;
            }
        }
        return 100;
    }

    @Override // p000.sv2
    public final boolean displayCustomViewInline() {
        return true;
    }

    @Override // p000.sv2
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$ProgressStyle";
    }

    @Override // p000.sv2
    public final void restoreFromCompatExtras(Bundle bundle) {
        super.restoreFromCompatExtras(bundle);
        ArrayList arrayListM11162i = Build.VERSION.SDK_INT >= 34 ? AbstractC2985x2.m11162i(bundle, "android.progressSegments") : bundle.getParcelableArrayList("android.progressSegments");
        ArrayList arrayList = new ArrayList();
        if (arrayListM11162i != null && !arrayListM11162i.isEmpty()) {
            for (int i = 0; i < arrayListM11162i.size(); i++) {
                Bundle bundle2 = (Bundle) arrayListM11162i.get(i);
                int i2 = bundle2.getInt(SessionDescription.ATTR_LENGTH);
                if (i2 > 0) {
                    int i3 = bundle2.getInt(TtmlNode.ATTR_ID);
                    int i4 = bundle2.getInt("colorInt", 0);
                    qv2 qv2Var = new qv2();
                    qv2Var.f14415a = i2;
                    qv2Var.f14416b = i3;
                    qv2Var.f14417c = i4;
                    arrayList.add(qv2Var);
                }
            }
        }
        this.f15030a = arrayList;
        this.f15032c = bundle.getInt("android.progress", 0);
        this.f15033d = bundle.getBoolean("android.progressIndeterminate", false);
        this.f15034e = bundle.getBoolean("android.styledByProgress", true);
        ArrayList arrayListM11162i2 = Build.VERSION.SDK_INT >= 34 ? AbstractC2985x2.m11162i(bundle, "android.progressPoints") : bundle.getParcelableArrayList("android.progressPoints");
        ArrayList arrayList2 = new ArrayList();
        if (arrayListM11162i2 != null && !arrayListM11162i2.isEmpty()) {
            for (int i5 = 0; i5 < arrayListM11162i2.size(); i5++) {
                Bundle bundle3 = (Bundle) arrayListM11162i2.get(i5);
                int i6 = bundle3.getInt("position");
                if (i6 >= 0) {
                    int i7 = bundle3.getInt(TtmlNode.ATTR_ID);
                    int i8 = bundle3.getInt("colorInt", 0);
                    pv2 pv2Var = new pv2();
                    pv2Var.f13706a = i6;
                    pv2Var.f13707b = i7;
                    pv2Var.f13708c = i8;
                    arrayList2.add(pv2Var);
                }
            }
        }
        this.f15031b = arrayList2;
        this.f15035f = m9669c((Parcelable) oq4.m8607q(bundle, "android.progressTrackerIcon", Icon.class));
        this.f15036g = m9669c((Parcelable) oq4.m8607q(bundle, "android.progressStartIcon", Icon.class));
        this.f15037h = m9669c((Parcelable) oq4.m8607q(bundle, "android.progressEndIcon", Icon.class));
    }
}
