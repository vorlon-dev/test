package p000;

import android.app.Notification;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class av2 extends sv2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1125a;

    /* JADX INFO: renamed from: b */
    public Object f1126b;

    public av2(int i) {
        this.f1125a = i;
        switch (i) {
            case 1:
                this.f1126b = new ArrayList();
                break;
        }
    }

    @Override // p000.sv2
    public final void apply(su2 su2Var) {
        switch (this.f1125a) {
            case 0:
                Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(((tv2) su2Var).f16519b).setBigContentTitle(this.mBigContentTitle).bigText((CharSequence) this.f1126b);
                if (this.mSummaryTextSet) {
                    bigTextStyleBigText.setSummaryText(this.mSummaryText);
                }
                break;
            default:
                Notification.InboxStyle bigContentTitle = new Notification.InboxStyle(((tv2) su2Var).f16519b).setBigContentTitle(this.mBigContentTitle);
                if (this.mSummaryTextSet) {
                    bigContentTitle.setSummaryText(this.mSummaryText);
                }
                Iterator it = ((ArrayList) this.f1126b).iterator();
                while (it.hasNext()) {
                    bigContentTitle.addLine((CharSequence) it.next());
                }
                break;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m1260c(String str) {
        this.mBigContentTitle = bv2.m1652b(str);
    }

    @Override // p000.sv2
    public final void clearCompatExtraKeys(Bundle bundle) {
        switch (this.f1125a) {
            case 0:
                super.clearCompatExtraKeys(bundle);
                bundle.remove("android.bigText");
                break;
            default:
                super.clearCompatExtraKeys(bundle);
                bundle.remove("android.textLines");
                break;
        }
    }

    @Override // p000.sv2
    public final String getClassName() {
        switch (this.f1125a) {
            case 0:
                return "androidx.core.app.NotificationCompat$BigTextStyle";
            default:
                return "androidx.core.app.NotificationCompat$InboxStyle";
        }
    }

    @Override // p000.sv2
    public final void restoreFromCompatExtras(Bundle bundle) {
        switch (this.f1125a) {
            case 0:
                super.restoreFromCompatExtras(bundle);
                this.f1126b = bundle.getCharSequence("android.bigText");
                break;
            default:
                super.restoreFromCompatExtras(bundle);
                ArrayList arrayList = (ArrayList) this.f1126b;
                arrayList.clear();
                if (bundle.containsKey("android.textLines")) {
                    Collections.addAll(arrayList, bundle.getCharSequenceArray("android.textLines"));
                }
                break;
        }
    }
}
