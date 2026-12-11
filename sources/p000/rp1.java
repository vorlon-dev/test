package p000;

import android.app.Notification;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.browser.trusted.BinderC0075a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rp1 extends Binder implements sp1 {
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        qp1 qp1Var;
        qp1 qp1Var2;
        String str = sp1.f15626o;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        rl4 rl4Var = null;
        switch (i) {
            case 2:
                Bundle bundle = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
                BinderC0075a binderC0075a = (BinderC0075a) this;
                binderC0075a.m498b();
                g36.m4020f(bundle, "android.support.customtabs.trusted.PLATFORM_TAG");
                g36.m4020f(bundle, "android.support.customtabs.trusted.PLATFORM_ID");
                g36.m4020f(bundle, "android.support.customtabs.trusted.NOTIFICATION");
                g36.m4020f(bundle, "android.support.customtabs.trusted.CHANNEL_NAME");
                boolean zOnNotifyNotificationWithChannel = binderC0075a.f622a.onNotifyNotificationWithChannel(bundle.getString("android.support.customtabs.trusted.PLATFORM_TAG"), bundle.getInt("android.support.customtabs.trusted.PLATFORM_ID"), (Notification) bundle.getParcelable("android.support.customtabs.trusted.NOTIFICATION"), bundle.getString("android.support.customtabs.trusted.CHANNEL_NAME"));
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("android.support.customtabs.trusted.NOTIFICATION_SUCCESS", zOnNotifyNotificationWithChannel);
                parcel2.writeNoException();
                nz1.m7902a(parcel2, bundle2);
                return true;
            case 3:
                Bundle bundle3 = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
                BinderC0075a binderC0075a2 = (BinderC0075a) this;
                binderC0075a2.m498b();
                g36.m4020f(bundle3, "android.support.customtabs.trusted.PLATFORM_TAG");
                g36.m4020f(bundle3, "android.support.customtabs.trusted.PLATFORM_ID");
                binderC0075a2.f622a.onCancelNotification(bundle3.getString("android.support.customtabs.trusted.PLATFORM_TAG"), bundle3.getInt("android.support.customtabs.trusted.PLATFORM_ID"));
                parcel2.writeNoException();
                return true;
            case 4:
                BinderC0075a binderC0075a3 = (BinderC0075a) this;
                binderC0075a3.m498b();
                int iOnGetSmallIconId = binderC0075a3.f622a.onGetSmallIconId();
                parcel2.writeNoException();
                parcel2.writeInt(iOnGetSmallIconId);
                return true;
            case 5:
                BinderC0075a binderC0075a4 = (BinderC0075a) this;
                binderC0075a4.m498b();
                Parcelable[] parcelableArrOnGetActiveNotifications = binderC0075a4.f622a.onGetActiveNotifications();
                Bundle bundle4 = new Bundle();
                bundle4.putParcelableArray("android.support.customtabs.trusted.ACTIVE_NOTIFICATIONS", parcelableArrOnGetActiveNotifications);
                parcel2.writeNoException();
                nz1.m7902a(parcel2, bundle4);
                return true;
            case 6:
                Bundle bundle5 = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
                BinderC0075a binderC0075a5 = (BinderC0075a) this;
                binderC0075a5.m498b();
                g36.m4020f(bundle5, "android.support.customtabs.trusted.CHANNEL_NAME");
                boolean zOnAreNotificationsEnabled = binderC0075a5.f622a.onAreNotificationsEnabled(bundle5.getString("android.support.customtabs.trusted.CHANNEL_NAME"));
                Bundle bundle6 = new Bundle();
                bundle6.putBoolean("android.support.customtabs.trusted.NOTIFICATION_SUCCESS", zOnAreNotificationsEnabled);
                parcel2.writeNoException();
                nz1.m7902a(parcel2, bundle6);
                return true;
            case 7:
                BinderC0075a binderC0075a6 = (BinderC0075a) this;
                binderC0075a6.m498b();
                Bundle bundleOnGetSmallIconBitmap = binderC0075a6.f622a.onGetSmallIconBitmap();
                parcel2.writeNoException();
                nz1.m7902a(parcel2, bundleOnGetSmallIconBitmap);
                return true;
            case 8:
            default:
                return super.onTransact(i, parcel, parcel2, i2);
            case 9:
                String string = parcel.readString();
                Bundle bundle7 = (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null);
                IBinder strongBinder = parcel.readStrongBinder();
                BinderC0075a binderC0075a7 = (BinderC0075a) this;
                binderC0075a7.m498b();
                if (strongBinder == null) {
                    qp1Var2 = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(qp1.f14302n);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof qp1)) {
                        pp1 pp1Var = new pp1();
                        pp1Var.f13582a = strongBinder;
                        qp1Var2 = pp1Var;
                    } else {
                        qp1Var = (qp1) iInterfaceQueryLocalInterface;
                    }
                }
                if (qp1Var2 != null) {
                    qp1Var2 = qp1Var;
                    rl4Var = new rl4();
                }
                qp1Var2 = qp1Var;
                Bundle bundleOnExtraCommand = binderC0075a7.f622a.onExtraCommand(string, bundle7, rl4Var);
                parcel2.writeNoException();
                nz1.m7902a(parcel2, bundleOnExtraCommand);
                return true;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
