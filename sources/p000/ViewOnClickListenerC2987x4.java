package p000;

import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* JADX INFO: renamed from: x4 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC2987x4 implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18703a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18704b;

    public /* synthetic */ ViewOnClickListenerC2987x4(Object obj, int i) {
        this.f18703a = i;
        this.f18704b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        int i = this.f18703a;
        Message messageObtain = null;
        messageObtain = null;
        Object obj = this.f18704b;
        switch (i) {
            case 0:
                ((AbstractC2861u5) obj).mo3951a();
                break;
            case 1:
                C2948w7 c2948w7 = (C2948w7) obj;
                if (view == c2948w7.f18108i && (message3 = c2948w7.f18110k) != null) {
                    messageObtain = Message.obtain(message3);
                } else if (view == c2948w7.f18111l && (message2 = c2948w7.f18113n) != null) {
                    messageObtain = Message.obtain(message2);
                } else if (view == c2948w7.f18114o && (message = c2948w7.f18116q) != null) {
                    messageObtain = Message.obtain(message);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                c2948w7.f18098E.obtainMessage(1, c2948w7.f18101b).sendToTarget();
                break;
            default:
                bj4 bj4Var = ((Toolbar) obj).f603e0;
                rj2 rj2Var = bj4Var != null ? bj4Var.f1575b : null;
                if (rj2Var != null) {
                    rj2Var.collapseActionView();
                }
                break;
        }
    }
}
