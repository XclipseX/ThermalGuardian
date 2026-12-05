package com.samsung.android.utilityapp.common.ui;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.util.AttributeSet;
import androidx.core.widget.NestedScrollView;
import com.samsung.android.thermalguardian.R;
import t5.d;

/* compiled from: r8-map-id-8300ef66b8af224e8c0e4c66aae3822b933fb54195df4192a59f6928b603736d */
/* loaded from: classes.dex */
public class GGNestedScrollView extends NestedScrollView {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f2179e = 0;
    public Insets d;

    public GGNestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.d = Insets.of(0, 0, 0, 0);
        f(context);
    }

    private void setHorizontalPadding(int i) {
        setPadding(i, 0, i, 0);
        setScrollBarStyle(33554432);
    }

    public final void f(Context context) {
        setHorizontalPadding(d.a(context, this.d));
        seslSetFadingEdgeEnabled(true);
        seslSetFadingEdgeColor(getResources().getColor(R.color.sec_round_and_bg_color));
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        f(getContext());
    }
}
