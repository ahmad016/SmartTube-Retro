package com.liskovsoft.smartyoutubetv2.tv.ui.search.tags;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.liskovsoft.smartyoutubetv2.common.prefs.MainUIData;
import com.liskovsoft.smartyoutubetv2.tv.R;
import com.liskovsoft.smartyoutubetv2.tv.ui.common.LeanbackActivity;

public class SearchTagsActivity extends LeanbackActivity {
    private SearchTagsFragment mFragment;
    private boolean mDownPressed;

    @Override
    protected void initTheme() {
        if (MainUIData.instance(this).isFamiliarLayoutEnabled()) {
            setTheme(R.style.App_Theme_Familiar_Browse);
        } else {
            super.initTheme();
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_search_tags);
        if (MainUIData.instance(this).isFamiliarLayoutEnabled()) {
            // Search is a separate activity. Keep its own surface opaque rather
            // than sharing the browse window's background during navigation.
            findViewById(android.R.id.content).setBackgroundColor(
                    ContextCompat.getColor(this, R.color.familiar_background));
        }
        mFragment = (SearchTagsFragment) getSupportFragmentManager()
                .findFragmentById(R.id.search_tags_fragment);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        // If there are no results found, press the left key to reselect the microphone
        if (keyCode == KeyEvent.KEYCODE_DPAD_LEFT && !mFragment.hasResults()) {
            mFragment.focusOnSearchField();
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override
    public void finishReally() {
        if (MainUIData.instance(this).isFamiliarLayoutEnabled()) {
            // LeanbackActivity starts the parent before finishing this window.
            // Hide the outgoing search controls before that handoff.
            View search = findViewById(R.id.search_tags_fragment);
            if (search != null) search.setVisibility(View.INVISIBLE);
        }
        super.finishReally();

        mFragment.onFinish();
    }
}
