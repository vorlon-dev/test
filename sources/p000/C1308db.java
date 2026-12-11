package p000;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: renamed from: db */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C1308db extends EditText implements j33 {

    /* JADX INFO: renamed from: a */
    public final C1307da f3556a;

    /* JADX INFO: renamed from: b */
    public final C1475gc f3557b;

    /* JADX INFO: renamed from: c */
    public final bm0 f3558c;

    /* JADX INFO: renamed from: d */
    public final yc4 f3559d;

    /* JADX INFO: renamed from: e */
    public final wx4 f3560e;

    /* JADX INFO: renamed from: f */
    public C0516cb f3561f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1308db(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, C1261R.attr.editTextStyle);
        hf4.m4509a(context);
        zc4.m11955a(this, getContext());
        C1307da c1307da = new C1307da(this);
        this.f3556a = c1307da;
        c1307da.m2936d(attributeSet, C1261R.attr.editTextStyle);
        C1475gc c1475gc = new C1475gc(this);
        this.f3557b = c1475gc;
        c1475gc.m4132f(attributeSet, C1261R.attr.editTextStyle);
        c1475gc.m4129b();
        bm0 bm0Var = new bm0(3, false);
        bm0Var.f1636b = this;
        this.f3558c = bm0Var;
        this.f3559d = new yc4();
        wx4 wx4Var = new wx4(this);
        this.f3560e = wx4Var;
        wx4Var.m11133x(attributeSet, C1261R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = isFocusable();
        boolean zIsClickable = isClickable();
        boolean zIsLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener keyListenerM11131v = wx4Var.m11131v(keyListener);
        if (keyListenerM11131v == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerM11131v);
        setRawInputType(inputType);
        setFocusable(zIsFocusable);
        setClickable(zIsClickable);
        setLongClickable(zIsLongClickable);
    }

    private C0516cb getSuperCaller() {
        if (this.f3561f == null) {
            this.f3561f = new C0516cb(this);
        }
        return this.f3561f;
    }

    @Override // p000.j33
    /* JADX INFO: renamed from: a */
    public final z70 mo2948a(z70 z70Var) {
        this.f3559d.getClass();
        return yc4.m11587a(this, z70Var);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        C1307da c1307da = this.f3556a;
        if (c1307da != null) {
            c1307da.m2933a();
        }
        C1475gc c1475gc = this.f3557b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return i15.m4791w(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1307da c1307da = this.f3556a;
        if (c1307da != null) {
            return c1307da.m2934b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1307da c1307da = this.f3556a;
        if (c1307da != null) {
            return c1307da.m2935c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f3557b.m4130d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f3557b.m4131e();
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        bm0 bm0Var;
        if (Build.VERSION.SDK_INT >= 28 || (bm0Var = this.f3558c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) bm0Var.f1637c;
        return textClassifier == null ? AbstractC0018ac.m316a((TextView) bm0Var.f1636b) : textClassifier;
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i;
        String[] strArrM2772e;
        InputConnection ex1Var;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f3557b.getClass();
        C1475gc.m4127h(editorInfo, inputConnectionOnCreateInputConnection, this);
        rl5.m9599s(editorInfo, inputConnectionOnCreateInputConnection, this);
        if (inputConnectionOnCreateInputConnection != null && (i = Build.VERSION.SDK_INT) <= 30 && (strArrM2772e = cs4.m2772e(this)) != null) {
            dq0.m3152b(editorInfo, strArrM2772e);
            eh1 eh1Var = new eh1(this, 2);
            if (i >= 25) {
                ex1Var = new dx1(inputConnectionOnCreateInputConnection, eh1Var);
            } else if (dq0.m3151a(editorInfo).length != 0) {
                ex1Var = new ex1(inputConnectionOnCreateInputConnection, eh1Var);
            }
            inputConnectionOnCreateInputConnection = ex1Var;
        }
        return this.f3560e.m11134y(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = Build.VERSION.SDK_INT;
        if (i < 30 || i >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean zM7435a = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && cs4.m2772e(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                zM7435a = AbstractC2515mb.m7435a(dragEvent, this, activity);
            }
        }
        if (zM7435a) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        x70 x70Var;
        w70 w70Var;
        int i2;
        v70 v70Var;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 31 || cs4.m2772e(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i3 >= 31) {
                v70Var = new v70(primaryClip, 1);
            } else {
                x70Var = new x70();
                x70Var.f18757b = primaryClip;
                x70Var.f18758c = 1;
            }
            if (i == 16908322) {
                w70Var = x70Var;
                w70Var = v70Var;
                i2 = 0;
            } else {
                w70Var = x70Var;
                w70Var = v70Var;
                i2 = 1;
            }
            w70Var.setFlags(i2);
            cs4.m2774g(this, w70Var.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1307da c1307da = this.f3556a;
        if (c1307da != null) {
            c1307da.m2937e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        C1307da c1307da = this.f3556a;
        if (c1307da != null) {
            c1307da.m2938f(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C1475gc c1475gc = this.f3557b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C1475gc c1475gc = this.f3557b;
        if (c1475gc != null) {
            c1475gc.m4129b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(i15.m4793y(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.f3560e.m11135z(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f3560e.m11131v(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1307da c1307da = this.f3556a;
        if (c1307da != null) {
            c1307da.m2940h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1307da c1307da = this.f3556a;
        if (c1307da != null) {
            c1307da.m2941i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        C1475gc c1475gc = this.f3557b;
        c1475gc.m4137l(colorStateList);
        c1475gc.m4129b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        C1475gc c1475gc = this.f3557b;
        c1475gc.m4138m(mode);
        c1475gc.m4129b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        C1475gc c1475gc = this.f3557b;
        if (c1475gc != null) {
            c1475gc.m4133g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        bm0 bm0Var;
        if (Build.VERSION.SDK_INT >= 28 || (bm0Var = this.f3558c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            bm0Var.f1637c = textClassifier;
        }
    }
}
