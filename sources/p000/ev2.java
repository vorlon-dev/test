package p000;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.zen.music.zenmusic.C1261R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ev2 extends sv2 {

    /* JADX INFO: renamed from: a */
    public int f4604a;

    /* JADX INFO: renamed from: b */
    public va3 f4605b;

    /* JADX INFO: renamed from: c */
    public PendingIntent f4606c;

    /* JADX INFO: renamed from: d */
    public PendingIntent f4607d;

    /* JADX INFO: renamed from: e */
    public PendingIntent f4608e;

    /* JADX INFO: renamed from: f */
    public boolean f4609f;

    /* JADX INFO: renamed from: g */
    public Integer f4610g;

    /* JADX INFO: renamed from: h */
    public Integer f4611h;

    /* JADX INFO: renamed from: i */
    public IconCompat f4612i;

    /* JADX INFO: renamed from: j */
    public CharSequence f4613j;

    @Override // p000.sv2
    public final void addCompatExtras(Bundle bundle) {
        super.addCompatExtras(bundle);
        bundle.putInt("android.callType", this.f4604a);
        bundle.putBoolean("android.callIsVideo", this.f4609f);
        va3 va3Var = this.f4605b;
        if (va3Var != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                va3Var.getClass();
                bundle.putParcelable("android.callPerson", cv2.m2797b(p80.m8786v(va3Var)));
            } else {
                bundle.putParcelable("android.callPersonCompat", va3Var.m10631b());
            }
        }
        IconCompat iconCompat = this.f4612i;
        if (iconCompat != null) {
            bundle.putParcelable("android.verificationIcon", iconCompat.m506h(this.mBuilder.f1767a));
        }
        bundle.putCharSequence("android.verificationText", this.f4613j);
        bundle.putParcelable("android.answerIntent", this.f4606c);
        bundle.putParcelable("android.declineIntent", this.f4607d);
        bundle.putParcelable("android.hangUpIntent", this.f4608e);
        Integer num = this.f4610g;
        if (num != null) {
            bundle.putInt("android.answerColor", num.intValue());
        }
        Integer num2 = this.f4611h;
        if (num2 != null) {
            bundle.putInt("android.declineColor", num2.intValue());
        }
    }

    @Override // p000.sv2
    public final void apply(su2 su2Var) {
        int i = Build.VERSION.SDK_INT;
        String string = null;
        callStyleM3198a = null;
        Notification.CallStyle callStyleM3198a = null;
        if (i < 31) {
            Notification.Builder builder = ((tv2) su2Var).f16519b;
            va3 va3Var = this.f4605b;
            builder.setContentTitle(va3Var != null ? va3Var.f17559a : null);
            Bundle bundle = this.mBuilder.f1786t;
            CharSequence charSequence = (bundle == null || !bundle.containsKey("android.text")) ? null : this.mBuilder.f1786t.getCharSequence("android.text");
            if (charSequence == null) {
                int i2 = this.f4604a;
                if (i2 == 1) {
                    string = this.mBuilder.f1767a.getResources().getString(C1261R.string.call_notification_incoming_text);
                } else if (i2 == 2) {
                    string = this.mBuilder.f1767a.getResources().getString(C1261R.string.call_notification_ongoing_text);
                } else if (i2 == 3) {
                    string = this.mBuilder.f1767a.getResources().getString(C1261R.string.call_notification_screening_text);
                }
                charSequence = string;
            }
            builder.setContentText(charSequence);
            va3 va3Var2 = this.f4605b;
            if (va3Var2 != null) {
                IconCompat iconCompat = va3Var2.f17560b;
                if (iconCompat != null) {
                    builder.setLargeIcon(iconCompat.m506h(this.mBuilder.f1767a));
                }
                va3 va3Var3 = this.f4605b;
                if (i >= 28) {
                    va3Var3.getClass();
                    cv2.m2796a(builder, p80.m8786v(va3Var3));
                } else {
                    builder.addPerson(va3Var3.f17561c);
                }
            }
            builder.setCategory("call");
            return;
        }
        int i3 = this.f4604a;
        if (i3 == 1) {
            va3 va3Var4 = this.f4605b;
            va3Var4.getClass();
            callStyleM3198a = dv2.m3198a(p80.m8786v(va3Var4), this.f4607d, this.f4606c);
        } else if (i3 == 2) {
            va3 va3Var5 = this.f4605b;
            va3Var5.getClass();
            callStyleM3198a = dv2.m3199b(p80.m8786v(va3Var5), this.f4608e);
        } else if (i3 == 3) {
            va3 va3Var6 = this.f4605b;
            va3Var6.getClass();
            callStyleM3198a = dv2.m3200c(p80.m8786v(va3Var6), this.f4608e, this.f4606c);
        } else if (Log.isLoggable("NotifCompat", 3)) {
            Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + String.valueOf(this.f4604a));
        }
        if (callStyleM3198a != null) {
            callStyleM3198a.setBuilder(((tv2) su2Var).f16519b);
            Integer num = this.f4610g;
            if (num != null) {
                dv2.m3201d(callStyleM3198a, num.intValue());
            }
            Integer num2 = this.f4611h;
            if (num2 != null) {
                dv2.m3202e(callStyleM3198a, num2.intValue());
            }
            dv2.m3205h(callStyleM3198a, this.f4613j);
            IconCompat iconCompat2 = this.f4612i;
            if (iconCompat2 != null) {
                dv2.m3204g(callStyleM3198a, iconCompat2.m506h(this.mBuilder.f1767a));
            }
            dv2.m3203f(callStyleM3198a, this.f4609f);
        }
    }

    /* JADX INFO: renamed from: c */
    public final xu2 m3467c(int i, int i2, Integer num, int i3, PendingIntent pendingIntent) {
        if (num == null) {
            num = Integer.valueOf(this.mBuilder.f1767a.getColor(i3));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.mBuilder.f1767a.getResources().getString(i2));
        spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
        Context context = this.mBuilder.f1767a;
        PorterDuff.Mode mode = IconCompat.f629k;
        context.getClass();
        IconCompat iconCompatM502d = IconCompat.m502d(context.getResources(), context.getPackageName(), i);
        Bundle bundle = new Bundle();
        CharSequence charSequenceM1652b = bv2.m1652b(spannableStringBuilder);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!arrayList.isEmpty()) {
        }
        xu2 xu2Var = new xu2(iconCompatM502d, charSequenceM1652b, pendingIntent, bundle, arrayList2.isEmpty() ? null : (kn3[]) arrayList2.toArray(new kn3[arrayList2.size()]));
        xu2Var.f19189a.putBoolean("key_action_priority", true);
        return xu2Var;
    }

    @Override // p000.sv2
    public final boolean displayCustomViewInline() {
        return true;
    }

    @Override // p000.sv2
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$CallStyle";
    }

    @Override // p000.sv2
    public final void restoreFromCompatExtras(Bundle bundle) {
        super.restoreFromCompatExtras(bundle);
        this.f4604a = bundle.getInt("android.callType");
        this.f4609f = bundle.getBoolean("android.callIsVideo");
        if (Build.VERSION.SDK_INT >= 28 && bundle.containsKey("android.callPerson")) {
            this.f4605b = p80.m8769e((Person) bundle.getParcelable("android.callPerson"));
        } else if (bundle.containsKey("android.callPersonCompat")) {
            this.f4605b = va3.m10630a(bundle.getBundle("android.callPersonCompat"));
        }
        if (bundle.containsKey("android.verificationIcon")) {
            this.f4612i = IconCompat.m500b((Icon) bundle.getParcelable("android.verificationIcon"));
        } else if (bundle.containsKey("android.verificationIconCompat")) {
            this.f4612i = IconCompat.m499a(bundle.getBundle("android.verificationIconCompat"));
        }
        this.f4613j = bundle.getCharSequence("android.verificationText");
        this.f4606c = (PendingIntent) bundle.getParcelable("android.answerIntent");
        this.f4607d = (PendingIntent) bundle.getParcelable("android.declineIntent");
        this.f4608e = (PendingIntent) bundle.getParcelable("android.hangUpIntent");
        this.f4610g = bundle.containsKey("android.answerColor") ? Integer.valueOf(bundle.getInt("android.answerColor")) : null;
        this.f4611h = bundle.containsKey("android.declineColor") ? Integer.valueOf(bundle.getInt("android.declineColor")) : null;
    }
}
