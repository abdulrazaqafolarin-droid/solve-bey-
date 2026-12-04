package com.mathsolvenow.panda.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.mathsolvenow.panda.R;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
public final class ActivityCxbidDebugBinding implements ViewBinding {

    @NonNull
    public final ConstraintLayout a;

    @NonNull
    public final LinearLayout admobContainer;

    @NonNull
    public final LinearLayout btnFooterContainer;

    @NonNull
    public final Button btnReset;

    @NonNull
    public final Button btnSave;

    @NonNull
    public final EditText etCloudx;

    @NonNull
    public final EditText etFallback;

    @NonNull
    public final ConstraintLayout main;

    @NonNull
    public final SwitchCompat swCloudx;

    @NonNull
    public final SwitchCompat swFallback;

    @NonNull
    public final SwitchCompat swMaster;

    public ActivityCxbidDebugBinding(@NonNull ConstraintLayout constraintLayout, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull Button button, @NonNull Button button2, @NonNull EditText editText, @NonNull EditText editText2, @NonNull ConstraintLayout constraintLayout2, @NonNull SwitchCompat switchCompat, @NonNull SwitchCompat switchCompat2, @NonNull SwitchCompat switchCompat3) {
        this.a = constraintLayout;
        this.admobContainer = linearLayout;
        this.btnFooterContainer = linearLayout2;
        this.btnReset = button;
        this.btnSave = button2;
        this.etCloudx = editText;
        this.etFallback = editText2;
        this.main = constraintLayout2;
        this.swCloudx = switchCompat;
        this.swFallback = switchCompat2;
        this.swMaster = switchCompat3;
    }

    @NonNull
    public static ActivityCxbidDebugBinding bind(@NonNull View view) {
        int i = R.id.admobContainer;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, R.id.admobContainer);
        if (linearLayout != null) {
            i = R.id.btnFooterContainer;
            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, R.id.btnFooterContainer);
            if (linearLayout2 != null) {
                i = R.id.btnReset;
                Button button = (Button) ViewBindings.findChildViewById(view, R.id.btnReset);
                if (button != null) {
                    i = R.id.btnSave;
                    Button button2 = (Button) ViewBindings.findChildViewById(view, R.id.btnSave);
                    if (button2 != null) {
                        i = R.id.etCloudx;
                        EditText editText = (EditText) ViewBindings.findChildViewById(view, R.id.etCloudx);
                        if (editText != null) {
                            i = R.id.etFallback;
                            EditText editText2 = (EditText) ViewBindings.findChildViewById(view, R.id.etFallback);
                            if (editText2 != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                i = R.id.swCloudx;
                                SwitchCompat switchCompatFindChildViewById = ViewBindings.findChildViewById(view, R.id.swCloudx);
                                if (switchCompatFindChildViewById != null) {
                                    i = R.id.swFallback;
                                    SwitchCompat switchCompatFindChildViewById2 = ViewBindings.findChildViewById(view, R.id.swFallback);
                                    if (switchCompatFindChildViewById2 != null) {
                                        i = R.id.swMaster;
                                        SwitchCompat switchCompatFindChildViewById3 = ViewBindings.findChildViewById(view, R.id.swMaster);
                                        if (switchCompatFindChildViewById3 != null) {
                                            return new ActivityCxbidDebugBinding(constraintLayout, linearLayout, linearLayout2, button, button2, editText, editText2, constraintLayout, switchCompatFindChildViewById, switchCompatFindChildViewById2, switchCompatFindChildViewById3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @NonNull
    public static ActivityCxbidDebugBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityCxbidDebugBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_cxbid_debug, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @NonNull
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
