package com.liskovsoft.smartyoutubetv2.tv.presenter;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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
        if (com.liskovsoft.smartyoutubetv2.common.prefs.MainUIData.instance(view.getContext()).isCinemaLayoutEnabled()) {
            float density = view.getResources().getDisplayMetrics().density;
            view.setPadding((int)(30 * density), (int)(8 * density), (int)(8 * density), (int)(8 * density));
            ImageView icon = view.findViewById(R.id.header_icon);
            icon.getLayoutParams().width = (int)(28 * density);
            icon.getLayoutParams().height = (int)(28 * density);
            label.setTextSize(18);
            label.setTypeface(androidx.core.content.res.ResourcesCompat.getFont(view.getContext(), R.font.manrope_medium));
            label.setPadding((int)(30 * density), 0, 0, 0);
            label.setMaxWidth((int)(155 * density));
        }
        view.setAlpha(mUnselectedAlpha); // Initialize icons to be at half-opacity.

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
                Drawable icon = mResId > 0 ? ContextCompat.getDrawable(rootView.getContext(), mResId) : mDefaultIcon;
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
        if (com.liskovsoft.smartyoutubetv2.common.prefs.MainUIData.instance(holder.view.getContext()).isCinemaLayoutEnabled()) {
            boolean selected = holder.getSelectLevel() > 0.5f;
            if (holder.view.getParent() instanceof androidx.leanback.widget.VerticalGridView) {
                androidx.leanback.widget.VerticalGridView grid = (androidx.leanback.widget.VerticalGridView) holder.view.getParent();
                selected |= grid.getChildAdapterPosition(holder.view) == grid.getSelectedPosition();
            }
            android.graphics.drawable.GradientDrawable pill = new android.graphics.drawable.GradientDrawable();
            pill.setColor(selected ? 0x26FFFFFF : android.graphics.Color.TRANSPARENT);
            pill.setCornerRadius(100 * holder.view.getResources().getDisplayMetrics().density);
            holder.view.setBackground(pill);
            ImageView icon = holder.view.findViewById(R.id.header_icon);
            if (selected && mIconUrl == null) icon.setColorFilter(0xFFFF6B4A);
            else icon.clearColorFilter();
            holder.view.setAlpha(selected ? 1 : mUnselectedAlpha);
            return;
        }
        holder.view.setAlpha(mUnselectedAlpha + holder.getSelectLevel() *
                (1.0f - mUnselectedAlpha));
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
