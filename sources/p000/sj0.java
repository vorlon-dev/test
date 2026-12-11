package p000;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.zen.music.zenmusic.C1261R;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class sj0 extends xj0 {

    /* JADX INFO: renamed from: b */
    public final boolean f15478b;

    /* JADX INFO: renamed from: c */
    public boolean f15479c;

    /* JADX INFO: renamed from: d */
    public kx4 f15480d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj0(t44 t44Var, boolean z) {
        super(t44Var);
        t44Var.getClass();
        this.f15478b = z;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x00f6 A[Catch: RuntimeException -> 0x00fc, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x00fc, blocks: (B:72:0x00f0, B:74:0x00f6), top: B:85:0x00f0 }] */
    /* JADX INFO: renamed from: P */
    public final kx4 m9850P(Context context) {
        int enterAnim;
        kx4 kx4Var;
        Animator animatorLoadAnimator;
        int iM4191E;
        if (this.f15479c) {
            return this.f15480d;
        }
        t44 t44Var = (t44) this.f19021a;
        t61 t61Var = t44Var.f15853c;
        boolean z = t44Var.f15851a == 2;
        int nextTransition = t61Var.getNextTransition();
        if (this.f15478b) {
            enterAnim = z ? t61Var.getPopEnterAnim() : t61Var.getPopExitAnim();
        } else {
            enterAnim = z ? t61Var.getEnterAnim() : t61Var.getExitAnim();
        }
        t61Var.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = t61Var.mContainer;
        kx4 kx4Var2 = null;
        if (viewGroup != null && viewGroup.getTag(C1261R.id.visible_removing_fragment_view_tag) != null) {
            t61Var.mContainer.setTag(C1261R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = t61Var.mContainer;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            Animation animationOnCreateAnimation = t61Var.onCreateAnimation(nextTransition, z, enterAnim);
            if (animationOnCreateAnimation != null) {
                kx4Var2 = new kx4(animationOnCreateAnimation);
            } else {
                Animator animatorOnCreateAnimator = t61Var.onCreateAnimator(nextTransition, z, enterAnim);
                if (animatorOnCreateAnimator != null) {
                    kx4Var2 = new kx4(animatorOnCreateAnimator);
                } else {
                    if (enterAnim == 0 && nextTransition != 0) {
                        if (nextTransition == 4097) {
                            iM4191E = z ? C1261R.animator.fragment_open_enter : C1261R.animator.fragment_open_exit;
                        } else if (nextTransition == 8194) {
                            iM4191E = z ? C1261R.animator.fragment_close_enter : C1261R.animator.fragment_close_exit;
                        } else if (nextTransition == 8197) {
                            iM4191E = z ? gk5.m4191E(context, R.attr.activityCloseEnterAnimation) : gk5.m4191E(context, R.attr.activityCloseExitAnimation);
                        } else if (nextTransition == 4099) {
                            iM4191E = z ? C1261R.animator.fragment_fade_enter : C1261R.animator.fragment_fade_exit;
                        } else if (nextTransition != 4100) {
                            iM4191E = -1;
                        } else {
                            iM4191E = z ? gk5.m4191E(context, R.attr.activityOpenEnterAnimation) : gk5.m4191E(context, R.attr.activityOpenExitAnimation);
                        }
                        enterAnim = iM4191E;
                    }
                    if (enterAnim != 0) {
                        boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(enterAnim));
                        if (zEquals) {
                            try {
                                Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, enterAnim);
                                if (animationLoadAnimation != null) {
                                    kx4Var = new kx4(animationLoadAnimation);
                                    kx4Var2 = kx4Var;
                                }
                            } catch (Resources.NotFoundException e) {
                                throw e;
                            } catch (RuntimeException unused) {
                                try {
                                    animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                                    if (animatorLoadAnimator != null) {
                                        kx4Var = new kx4(animatorLoadAnimator);
                                        kx4Var2 = kx4Var;
                                    }
                                } catch (RuntimeException e2) {
                                    if (zEquals) {
                                        throw e2;
                                    }
                                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, enterAnim);
                                    if (animationLoadAnimation2 != null) {
                                        kx4Var2 = new kx4(animationLoadAnimation2);
                                    }
                                }
                            }
                        } else {
                            animatorLoadAnimator = AnimatorInflater.loadAnimator(context, enterAnim);
                            if (animatorLoadAnimator != null) {
                                kx4Var = new kx4(animatorLoadAnimator);
                                kx4Var2 = kx4Var;
                            }
                        }
                    }
                }
            }
        }
        this.f15480d = kx4Var2;
        this.f15479c = true;
        return kx4Var2;
    }
}
