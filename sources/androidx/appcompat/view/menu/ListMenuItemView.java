package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import com.zen.music.zenmusic.C1261R;
import p000.gk2;
import p000.hk3;
import p000.jf4;
import p000.kj2;
import p000.rj2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements gk2, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: A */
    public final Context f468A;

    /* JADX INFO: renamed from: B */
    public boolean f469B;

    /* JADX INFO: renamed from: C */
    public final Drawable f470C;

    /* JADX INFO: renamed from: D */
    public final boolean f471D;

    /* JADX INFO: renamed from: E */
    public LayoutInflater f472E;

    /* JADX INFO: renamed from: F */
    public boolean f473F;

    /* JADX INFO: renamed from: a */
    public rj2 f474a;

    /* JADX INFO: renamed from: b */
    public ImageView f475b;

    /* JADX INFO: renamed from: c */
    public RadioButton f476c;

    /* JADX INFO: renamed from: d */
    public TextView f477d;

    /* JADX INFO: renamed from: e */
    public CheckBox f478e;

    /* JADX INFO: renamed from: f */
    public TextView f479f;

    /* JADX INFO: renamed from: v */
    public ImageView f480v;

    /* JADX INFO: renamed from: w */
    public ImageView f481w;

    /* JADX INFO: renamed from: x */
    public LinearLayout f482x;

    /* JADX INFO: renamed from: y */
    public final Drawable f483y;

    /* JADX INFO: renamed from: z */
    public final int f484z;

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        jf4 jf4VarM6474i = jf4.m6474i(getContext(), attributeSet, hk3.f6675r, i);
        this.f483y = jf4VarM6474i.m6479f(5);
        TypedArray typedArray = (TypedArray) jf4VarM6474i.f8404c;
        this.f484z = typedArray.getResourceId(1, -1);
        this.f469B = typedArray.getBoolean(7, false);
        this.f468A = context;
        this.f470C = jf4VarM6474i.m6479f(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, C1261R.attr.dropDownListViewStyle, 0);
        this.f471D = typedArrayObtainStyledAttributes.hasValue(0);
        jf4VarM6474i.m6483k();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f472E == null) {
            this.f472E = LayoutInflater.from(getContext());
        }
        return this.f472E;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.f480v;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    @Override // p000.gk2
    /* JADX INFO: renamed from: a */
    public final void mo433a(rj2 rj2Var) {
        boolean z;
        int i;
        String string;
        boolean z2;
        this.f474a = rj2Var;
        boolean zIsVisible = rj2Var.isVisible();
        kj2 kj2Var = rj2Var.f14812n;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(rj2Var.f14803e);
        setCheckable(rj2Var.isCheckable());
        if (kj2Var.mo3343o()) {
            if ((kj2Var.mo3342n() ? rj2Var.f14808j : rj2Var.f14806h) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        kj2Var.mo3342n();
        if (z) {
            rj2 rj2Var2 = this.f474a;
            kj2 kj2Var2 = rj2Var2.f14812n;
            if (kj2Var2.mo3343o()) {
                if ((kj2Var2.mo3342n() ? rj2Var2.f14808j : rj2Var2.f14806h) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            i = z2 ? 0 : 8;
        }
        if (i == 0) {
            TextView textView = this.f479f;
            rj2 rj2Var3 = this.f474a;
            kj2 kj2Var3 = rj2Var3.f14812n;
            Context context = kj2Var3.f9269a;
            char c = kj2Var3.mo3342n() ? rj2Var3.f14808j : rj2Var3.f14806h;
            if (c == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb.append(resources.getString(C1261R.string.abc_prepend_shortcut_label));
                }
                int i2 = kj2Var3.mo3342n() ? rj2Var3.f14809k : rj2Var3.f14807i;
                rj2.m9524c(i2, 65536, resources.getString(C1261R.string.abc_menu_meta_shortcut_label), sb);
                rj2.m9524c(i2, 4096, resources.getString(C1261R.string.abc_menu_ctrl_shortcut_label), sb);
                rj2.m9524c(i2, 2, resources.getString(C1261R.string.abc_menu_alt_shortcut_label), sb);
                rj2.m9524c(i2, 1, resources.getString(C1261R.string.abc_menu_shift_shortcut_label), sb);
                rj2.m9524c(i2, 4, resources.getString(C1261R.string.abc_menu_sym_shortcut_label), sb);
                rj2.m9524c(i2, 8, resources.getString(C1261R.string.abc_menu_function_shortcut_label), sb);
                if (c == '\b') {
                    sb.append(resources.getString(C1261R.string.abc_menu_delete_shortcut_label));
                } else if (c == '\n') {
                    sb.append(resources.getString(C1261R.string.abc_menu_enter_shortcut_label));
                } else if (c != ' ') {
                    sb.append(c);
                } else {
                    sb.append(resources.getString(C1261R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.f479f.getVisibility() != i) {
            this.f479f.setVisibility(i);
        }
        setIcon(rj2Var.getIcon());
        setEnabled(rj2Var.isEnabled());
        setSubMenuArrowVisible(rj2Var.hasSubMenu());
        setContentDescription(rj2Var.f14815q);
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f481w;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f481w.getLayoutParams();
        rect.top = this.f481w.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // p000.gk2
    public rj2 getItemData() {
        return this.f474a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f483y);
        TextView textView = (TextView) findViewById(C1261R.id.title);
        this.f477d = textView;
        int i = this.f484z;
        if (i != -1) {
            textView.setTextAppearance(this.f468A, i);
        }
        this.f479f = (TextView) findViewById(C1261R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(C1261R.id.submenuarrow);
        this.f480v = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f470C);
        }
        this.f481w = (ImageView) findViewById(C1261R.id.group_divider);
        this.f482x = (LinearLayout) findViewById(C1261R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.f475b != null && this.f469B) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f475b.getLayoutParams();
            int i3 = layoutParams.height;
            if (i3 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i3;
            }
        }
        super.onMeasure(i, i2);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        View view;
        if (!z && this.f476c == null && this.f478e == null) {
            return;
        }
        if ((this.f474a.f14822x & 4) != 0) {
            if (this.f476c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(C1261R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f476c = radioButton;
                LinearLayout linearLayout = this.f482x;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f476c;
            view = this.f478e;
        } else {
            if (this.f478e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(C1261R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f478e = checkBox;
                LinearLayout linearLayout2 = this.f482x;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f478e;
            view = this.f476c;
        }
        if (z) {
            compoundButton.setChecked(this.f474a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f478e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f476c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.f474a.f14822x & 4) != 0) {
            if (this.f476c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(C1261R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f476c = radioButton;
                LinearLayout linearLayout = this.f482x;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f476c;
        } else {
            if (this.f478e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(C1261R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f478e = checkBox;
                LinearLayout linearLayout2 = this.f482x;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f478e;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.f473F = z;
        this.f469B = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.f481w;
        if (imageView != null) {
            imageView.setVisibility((this.f471D || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z = this.f474a.f14812n.f9287s || this.f473F;
        if (z || this.f469B) {
            ImageView imageView = this.f475b;
            if (imageView == null && drawable == null && !this.f469B) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(C1261R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f475b = imageView2;
                LinearLayout linearLayout = this.f482x;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f469B) {
                this.f475b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f475b;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f475b.getVisibility() != 0) {
                this.f475b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.f477d;
        if (charSequence == null) {
            if (textView.getVisibility() != 8) {
                this.f477d.setVisibility(8);
            }
        } else {
            textView.setText(charSequence);
            if (this.f477d.getVisibility() != 0) {
                this.f477d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1261R.attr.listMenuViewStyle);
    }
}
