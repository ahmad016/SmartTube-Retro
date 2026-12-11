package com.liskovsoft.smartyoutubetv2.tv.presenter;

import android.util.TypedValue;
import androidx.leanback.widget.ListRowPresenter;
import androidx.leanback.widget.RowHeaderPresenter;
import com.liskovsoft.smartyoutubetv2.tv.R;
import com.liskovsoft.smartyoutubetv2.tv.util.ViewUtil;

public class CustomListRowPresenter extends ListRowPresenter {
    public CustomListRowPresenter() {
        super(ViewUtil.FOCUS_ZOOM_FACTOR, ViewUtil.FOCUS_DIMMER_ENABLED);
        setSelectEffectEnabled(ViewUtil.ROW_SELECT_EFFECT_ENABLED);
        RowHeaderPresenter headerPresenter = new RowHeaderPresenter() {
            @Override
            protected void onSelectLevelChanged(ViewHolder holder) {
                TypedValue themeValue = new TypedValue();
                if (holder.view.getContext().getTheme().resolveAttribute(
                        R.attr.midnightCardTypography, themeValue, true) && themeValue.data != 0) {
                    // Midnight row labels stay legible even when a card has focus.
                    holder.view.setAlpha(1f);
                } else {
                    super.onSelectLevelChanged(holder);
                }
            }
        };
        headerPresenter.setNullItemVisibilityGone(true);
        setHeaderPresenter(headerPresenter);
    }
}
