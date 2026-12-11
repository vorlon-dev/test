package p000;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class nv2 extends sv2 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f11415a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final ArrayList f11416b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public va3 f11417c;

    /* JADX INFO: renamed from: d */
    public CharSequence f11418d;

    /* JADX INFO: renamed from: e */
    public Boolean f11419e;

    @Override // p000.sv2
    public final void addCompatExtras(Bundle bundle) {
        super.addCompatExtras(bundle);
        bundle.putCharSequence("android.selfDisplayName", this.f11417c.f17559a);
        bundle.putBundle("android.messagingStyleUser", this.f11417c.m10631b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.f11418d);
        if (this.f11418d != null && this.f11419e.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.f11418d);
        }
        ArrayList arrayList = this.f11415a;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", mv2.m7579a(arrayList));
        }
        ArrayList arrayList2 = this.f11416b;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", mv2.m7579a(arrayList2));
        }
        Boolean bool = this.f11419e;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    @Override // p000.sv2
    public final void apply(su2 su2Var) {
        Notification.MessagingStyle messagingStyleM4724b;
        bv2 bv2Var = this.mBuilder;
        boolean zBooleanValue = false;
        if (bv2Var == null || bv2Var.f1767a.getApplicationInfo().targetSdkVersion >= 28 || this.f11419e != null) {
            Boolean bool = this.f11419e;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
        } else if (this.f11418d != null) {
            zBooleanValue = true;
        }
        this.f11419e = Boolean.valueOf(zBooleanValue);
        int i = Build.VERSION.SDK_INT;
        va3 va3Var = this.f11417c;
        if (i >= 28) {
            va3Var.getClass();
            messagingStyleM4724b = jv2.m6601a(p80.m8786v(va3Var));
        } else {
            messagingStyleM4724b = hv2.m4724b(va3Var.f17559a);
        }
        Iterator it = this.f11415a.iterator();
        while (it.hasNext()) {
            hv2.m4723a(messagingStyleM4724b, ((mv2) it.next()).m7581c());
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Iterator it2 = this.f11416b.iterator();
            while (it2.hasNext()) {
                iv2.m5753a(messagingStyleM4724b, ((mv2) it2.next()).m7581c());
            }
        }
        if (this.f11419e.booleanValue() || Build.VERSION.SDK_INT >= 28) {
            hv2.m4725c(messagingStyleM4724b, this.f11418d);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            jv2.m6602b(messagingStyleM4724b, this.f11419e.booleanValue());
        }
        messagingStyleM4724b.setBuilder(((tv2) su2Var).f16519b);
    }

    @Override // p000.sv2
    public final void clearCompatExtraKeys(Bundle bundle) {
        super.clearCompatExtraKeys(bundle);
        bundle.remove("android.messagingStyleUser");
        bundle.remove("android.selfDisplayName");
        bundle.remove("android.conversationTitle");
        bundle.remove("android.hiddenConversationTitle");
        bundle.remove("android.messages");
        bundle.remove("android.messages.historic");
        bundle.remove("android.isGroupConversation");
    }

    @Override // p000.sv2
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    @Override // p000.sv2
    public final void restoreFromCompatExtras(Bundle bundle) {
        super.restoreFromCompatExtras(bundle);
        ArrayList arrayList = this.f11415a;
        arrayList.clear();
        if (bundle.containsKey("android.messagingStyleUser")) {
            this.f11417c = va3.m10630a(bundle.getBundle("android.messagingStyleUser"));
        } else {
            String string = bundle.getString("android.selfDisplayName");
            va3 va3Var = new va3();
            va3Var.f17559a = string;
            va3Var.f17560b = null;
            va3Var.f17561c = null;
            va3Var.f17562d = null;
            va3Var.f17563e = false;
            va3Var.f17564f = false;
            this.f11417c = va3Var;
        }
        CharSequence charSequence = bundle.getCharSequence("android.conversationTitle");
        this.f11418d = charSequence;
        if (charSequence == null) {
            this.f11418d = bundle.getCharSequence("android.hiddenConversationTitle");
        }
        Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
        if (parcelableArray != null) {
            arrayList.addAll(mv2.m7580b(parcelableArray));
        }
        Parcelable[] parcelableArray2 = bundle.getParcelableArray("android.messages.historic");
        if (parcelableArray2 != null) {
            this.f11416b.addAll(mv2.m7580b(parcelableArray2));
        }
        if (bundle.containsKey("android.isGroupConversation")) {
            this.f11419e = Boolean.valueOf(bundle.getBoolean("android.isGroupConversation"));
        }
    }
}
