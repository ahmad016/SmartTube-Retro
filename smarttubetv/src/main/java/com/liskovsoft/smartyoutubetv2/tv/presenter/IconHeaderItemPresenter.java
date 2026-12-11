package com.liskovsoft.smartyoutubetv2.tv.presenter;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.view.LayoutInflater;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.leanback.widget.HeaderItem;
import androidx.leanback.widget.ListRow;
import androidx.leanback.widget.PageRow;
import androidx.leanback.widget.Presenter;
import androidx.leanback.widget.RowHeaderPresenter;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.liskovsoft.sharedutils.mylogger.Log;
import com.liskovsoft.smartyoutubetv2.tv.R;
import com.liskovsoft.smartyoutubetv2.tv.util.ViewUtil;

public class IconHeaderItemPresenter extends RowHeaderPresenter {
    private static final String TAG = IconHeaderItemPresenter.class.getSimpleName();
    private float mUnselectedAlpha;
    private final int mResId;
    private final String mIconUrl;
    private Drawable mDefaultIcon;

    public IconHeaderItemPresenter(int resId, String iconUrl) {
        mResId = resId;
        mIconUrl = iconUrl;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup) {
        mUnselectedAlpha = viewGroup.getResources()
                .getFraction(R.fraction.lb_browse_header_unselect_alpha, 1, 1);
        TypedValue alpha = new TypedValue();
        if (viewGroup.getContext().getTheme().resolveAttribute(R.attr.sidebarUnselectedAlpha, alpha, true)) {
            mUnselectedAlpha = alpha.getFloat();
        }
        LayoutInflater inflater = (LayoutInflater) viewGroup.getContext()
                .getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        mDefaultIcon = new ColorDrawable(ContextCompat.getColor(viewGroup.getContext(), R.color.lb_grey));

        View view = inflater.inflate(R.layout.icon_header_item, null);
        TextView label = view.findViewById(R.id.header_label);
        TypedValue color = new TypedValue();
        if (label != null && viewGroup.getContext().getTheme().resolveAttribute(R.attr.sidebarUnselectedAlpha, alpha, true)
                && viewGroup.getContext().getTheme().resolveAttribute(R.attr.cardDefaultTextColor, color, true)) {
            label.setTextColor(ContextCompat.getColor(viewGroup.getContext(), color.resourceId));
        }
        if (com.liskovsoft.smartyoutubetv2.common.prefs.MainUIData.instance(view.getContext()).isModernRailEnabled()) {
            float density = view.getResources().getDisplayMetrics().density;
            view.setLayoutParams(new FrameLayout.LayoutParams(Math.round(260 * density),
                    ViewGroup.LayoutParams.WRAP_CONTENT));
            view.setPadding(Math.round(30 * density), Math.round(8 * density),
                    Math.round(12 * density), Math.round(8 * density));
            ImageView icon = view.findViewById(R.id.header_icon);
            icon.getLayoutParams().width = (int)(28 * density);
            icon.getLayoutParams().height = (int)(28 * density);
            label.setTextSize(18);
            label.setTypeface(com.liskovsoft.smartyoutubetv2.common.prefs.MainUIData.instance(view.getContext()).isFamiliarLayoutEnabled()
                    ? android.graphics.Typeface.create("sans-serif-medium", 0)
                    : androidx.core.content.res.ResourcesCompat.getFont(view.getContext(), R.font.manrope_medium));
            ViewGroup.MarginLayoutParams labelParams = (ViewGroup.MarginLayoutParams) label.getLayoutParams();
            labelParams.setMarginStart(Math.round(30 * density));
            label.setLayoutParams(labelParams);
            label.setPadding(0, 0, 0, 0);
            label.setMaxWidth((int)(155 * density));
        }
        view.setAlpha(mUnselectedAlpha); // Initialize icons to be at half-opacity.

        if (com.liskovsoft.smartyoutubetv2.common.prefs.MainUIData.instance(view.getContext()).isFamiliarLayoutEnabled()) {
            view.setOnFocusChangeListener((v, focused) -> v.post(() -> {
                if (!(v.getParent() instanceof View)) return;
                View item = (View) v.getParent();
                if (!(item.getParent() instanceof androidx.leanback.widget.VerticalGridView)) return;
                androidx.leanback.widget.VerticalGridView grid = (androidx.leanback.widget.VerticalGridView) item.getParent();
                boolean collapsed = grid.getParent() instanceof View && ((View) grid.getParent()).getWidth() < grid.getWidth();
                applyCinemaSelection(v, grid.getChildAdapterPosition(item) == grid.getSelectedPosition(), mIconUrl == null, collapsed);
            }));
        }
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(Presenter.ViewHolder viewHolder, Object item) {
        HeaderItem headerItem;

        if (item instanceof PageRow) {
            headerItem = ((PageRow) item).getHeaderItem();
        } else {
            headerItem = ((ListRow) item).getHeaderItem();
        }

        View rootView = viewHolder.view;
        rootView.setFocusable(true);

        ImageView iconView = rootView.findViewById(R.id.header_icon);
        if (iconView != null) {
            if (mIconUrl != null) {
                Glide.with(rootView.getContext())
                        .load(mIconUrl)
                        .apply(ViewUtil.glideOptions().error(mDefaultIcon))
                        .listener(mErrorListener)
                        .into(iconView);

                //ViewUtil.makeMonochrome(iconView);
            } else {
                int iconRes = mResId;
                if (com.liskovsoft.smartyoutubetv2.common.prefs.MainUIData.instance(rootView.getContext()).isFamiliarLayoutEnabled()
                        && iconRes == R.drawable.icon_shorts) iconRes = R.drawable.familiar_vertical_video;
                Drawable icon = iconRes > 0 ? ContextCompat.getDrawable(rootView.getContext(), iconRes) : mDefaultIcon;
                iconView.setImageDrawable(icon);
            }
        }

        TextView label = rootView.findViewById(R.id.header_label);
        if (label != null) {
            label.setText(headerItem.getName());
        }
    }

    @Override
    public void onUnbindViewHolder(Presenter.ViewHolder viewHolder) {
        // NOP
    }

    // TODO: This is a temporary fix. Remove me when leanback onCreateViewHolder no longer sets the
    // mUnselectAlpha, and also assumes the xml inflation will return a RowHeaderView.
    @Override
    protected void onSelectLevelChanged(RowHeaderPresenter.ViewHolder holder) {
        if (com.liskovsoft.smartyoutubetv2.common.prefs.MainUIData.instance(holder.view.getContext()).isModernRailEnabled()) {
            boolean selected = holder.getSelectLevel() > 0.5f;
            View item = holder.view.getParent() instanceof View ? (View) holder.view.getParent() : holder.view;
            boolean collapsed = false;
            if (item.getParent() instanceof androidx.leanback.widget.VerticalGridView) {
                androidx.leanback.widget.VerticalGridView grid = (androidx.leanback.widget.VerticalGridView) item.getParent();
                selected |= grid.getChildAdapterPosition(item) == grid.getSelectedPosition();
                if (grid.getParent() instanceof View) {
                    collapsed = ((View) grid.getParent()).getWidth() < grid.getWidth();
                }
            }
            applyCinemaSelection(holder.view, selected, mIconUrl == null, collapsed);
            return;
        }
        holder.view.setAlpha(mUnselectedAlpha + holder.getSelectLevel() *
                (1.0f - mUnselectedAlpha));
    }

    public static void applyCinemaSelection(View header, boolean selected, boolean tintIcon, boolean collapsed) {
        float density = header.getResources().getDisplayMetrics().density;
        GradientDrawable pill = new GradientDrawable();
        boolean familiar = com.liskovsoft.smartyoutubetv2.common.prefs.MainUIData.instance(header.getContext()).isFamiliarLayoutEnabled();
        boolean focused = selected && header.hasFocus();
        pill.setColor(familiar ? (focused && !collapsed ? 0xFFF4F4F4 : 0x00000000) : selected ? 0x26FFFFFF : android.graphics.Color.TRANSPARENT);
        pill.setCornerRadius(100 * density);
        // The icon begins at 30dp, leaving 12dp between it and the inset pill.
        int left = header.getPaddingLeft();
        int top = header.getPaddingTop();
        int right = header.getPaddingRight();
        int bottom = header.getPaddingBottom();
        header.setBackground(new InsetDrawable(pill, Math.round(18 * density), 0,
                Math.round((collapsed ? 190 : 12) * density), 0));
        header.setPadding(left, top, right, bottom);
        ImageView icon = header.findViewById(R.id.header_icon);
        if (familiar) {
            TextView label = header.findViewById(R.id.header_label);
            label.setTextColor(focused && !collapsed ? 0xFF141414 : 0xFFF4F4F4);
            if (tintIcon) icon.setColorFilter(focused && !collapsed ? 0xFF141414 : selected ? 0xFFFFFFFF : 0xFFAAAAAA);
            header.setAlpha(1);
            return;
        }
        if (selected && tintIcon) icon.setColorFilter(0xFFFF6B4A);
        else icon.clearColorFilter();
        header.setAlpha(selected ? 1 : 0.55f);
    }

    private final RequestListener<Drawable> mErrorListener = new RequestListener<Drawable>() {
        @Override
        public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
            Log.e(TAG, "Glide load failed: " + e);
            return false;
        }

        @Override
        public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
            return false;
        }
    };
}
