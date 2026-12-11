package p000;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.zen.music.zenmusic.C1261R;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: w7 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2948w7 {

    /* JADX INFO: renamed from: A */
    public final int f18094A;

    /* JADX INFO: renamed from: B */
    public final int f18095B;

    /* JADX INFO: renamed from: C */
    public final int f18096C;

    /* JADX INFO: renamed from: D */
    public final boolean f18097D;

    /* JADX INFO: renamed from: E */
    public final HandlerC2863u7 f18098E;

    /* JADX INFO: renamed from: a */
    public final Context f18100a;

    /* JADX INFO: renamed from: b */
    public final DialogInterfaceC3036y7 f18101b;

    /* JADX INFO: renamed from: c */
    public final Window f18102c;

    /* JADX INFO: renamed from: d */
    public CharSequence f18103d;

    /* JADX INFO: renamed from: e */
    public String f18104e;

    /* JADX INFO: renamed from: f */
    public AlertController$RecycleListView f18105f;

    /* JADX INFO: renamed from: g */
    public FrameLayout f18106g;

    /* JADX INFO: renamed from: i */
    public Button f18108i;

    /* JADX INFO: renamed from: j */
    public CharSequence f18109j;

    /* JADX INFO: renamed from: k */
    public Message f18110k;

    /* JADX INFO: renamed from: l */
    public Button f18111l;

    /* JADX INFO: renamed from: m */
    public CharSequence f18112m;

    /* JADX INFO: renamed from: n */
    public Message f18113n;

    /* JADX INFO: renamed from: o */
    public Button f18114o;

    /* JADX INFO: renamed from: p */
    public CharSequence f18115p;

    /* JADX INFO: renamed from: q */
    public Message f18116q;

    /* JADX INFO: renamed from: r */
    public NestedScrollView f18117r;

    /* JADX INFO: renamed from: s */
    public Drawable f18118s;

    /* JADX INFO: renamed from: t */
    public ImageView f18119t;

    /* JADX INFO: renamed from: u */
    public TextView f18120u;

    /* JADX INFO: renamed from: v */
    public TextView f18121v;

    /* JADX INFO: renamed from: w */
    public View f18122w;

    /* JADX INFO: renamed from: x */
    public ListAdapter f18123x;

    /* JADX INFO: renamed from: z */
    public final int f18125z;

    /* JADX INFO: renamed from: h */
    public boolean f18107h = false;

    /* JADX INFO: renamed from: y */
    public int f18124y = -1;

    /* JADX INFO: renamed from: F */
    public final ViewOnClickListenerC2987x4 f18099F = new ViewOnClickListenerC2987x4(this, 1);

    public C2948w7(Context context, DialogInterfaceC3036y7 dialogInterfaceC3036y7, Window window) {
        this.f18100a = context;
        this.f18101b = dialogInterfaceC3036y7;
        this.f18102c = window;
        HandlerC2863u7 handlerC2863u7 = new HandlerC2863u7();
        handlerC2863u7.f16800b = new WeakReference(dialogInterfaceC3036y7);
        this.f18098E = handlerC2863u7;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, hk3.f6662e, C1261R.attr.alertDialogStyle, 0);
        this.f18125z = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.f18094A = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f18095B = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.f18096C = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.f18097D = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        dialogInterfaceC3036y7.m11504c().mo7693h(1);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m10849a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (m10849a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static ViewGroup m10850b(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    /* JADX INFO: renamed from: c */
    public final void m10851c(int i, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message messageObtainMessage = onClickListener != null ? this.f18098E.obtainMessage(i, onClickListener) : null;
        if (i == -3) {
            this.f18115p = charSequence;
            this.f18116q = messageObtainMessage;
        } else if (i == -2) {
            this.f18112m = charSequence;
            this.f18113n = messageObtainMessage;
        } else if (i != -1) {
            C0522cg.m1952l("Button does not exist");
        } else {
            this.f18109j = charSequence;
            this.f18110k = messageObtainMessage;
        }
    }
}
