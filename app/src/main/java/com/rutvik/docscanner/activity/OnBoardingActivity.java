package com.rutvik.docscanner.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.rutvik.docscanner.R;
import com.rutvik.docscanner.adapter.OnBoardingAdapter;
import com.rutvik.docscanner.databinding.ActivityOnBoardingBinding;
import com.rutvik.docscanner.model.OnBoardingItem;
import com.rutvik.docscanner.utils.PrefsManager;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class OnBoardingActivity extends AppCompatActivity {

    private ActivityOnBoardingBinding binding;
    @Inject
    PrefsManager prefsManager;
    private List<OnBoardingItem> items;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityOnBoardingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setupSlides();
        binding.layoutDots.post(() -> setupDots(0));
        setUpListeners();
    }
    private void setupSlides(){
        items = new ArrayList<>();
        items.add(new OnBoardingItem(
                R.drawable.img_onboard_scan,
                getString(R.string.onboard_title_1),
                getString(R.string.onboard_desc_1)
        ));
        items.add(new OnBoardingItem(
                R.drawable.img_onboard_edit,
                getString(R.string.onboard_title_2),
                getString(R.string.onboard_desc_2)
        ));
        items.add(new OnBoardingItem(
                R.drawable.img_onboard_vault,
                getString(R.string.onboard_title_3),
                getString(R.string.onboard_desc_3)
        ));

        OnBoardingAdapter adapter = new OnBoardingAdapter(items);
        binding.viewPager.setAdapter(adapter);

        // smooth scale + fade swipe animation
        binding.viewPager.setPageTransformer((page,position) ->{
            float absPos = Math.abs(position);
            page.setAlpha(1f - absPos * 0.35f);
            float scale = 1f - absPos * 0.08f;
            page.setScaleX(scale);
            page.setScaleY(scale);
        });
    }
    private void setupDots(int activePosition){
        binding.layoutDots.removeAllViews();
        float density = getResources().getDisplayMetrics().density;
        int marginPx = (int) (4 * density);
        int heightPx = (int) (7 * density);
        int activeWidthPx = (int) (24 * density);
        int inactiveWidthPx = (int) (7 * density);

        for (int i = 0; i < items.size(); i++){
            boolean isActive = (i == activePosition);
            ImageView dot = new ImageView(this);
            dot.setImageResource(isActive ? R.drawable.dot_active : R.drawable.dot_indicator);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    isActive ? activeWidthPx : inactiveWidthPx,
                    heightPx
            );
            params.setMargins(marginPx, 0, marginPx, 0);
            dot.setLayoutParams(params);
            binding.layoutDots.addView(dot);
        }
        binding.layoutDots.requestLayout();
    }
    private void setUpListeners(){
        binding.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                setupDots(position);
                boolean isLast = (position == items.size() - 1);
                binding.btnSkip.setVisibility(isLast ? View.GONE : View.VISIBLE);
                binding.btnNext.setText(isLast ? R.string.btn_get_started : R.string.btn_next);

            }
        });
        binding.btnSkip.setOnClickListener( view ->  finishOnBoarding());

        binding.btnNext.setOnClickListener(view -> {
            int current = binding.viewPager.getCurrentItem();
            if (current < items.size() - 1){
                binding.viewPager.setCurrentItem(current + 1, true);
            }
            else {
                finishOnBoarding();
            }
        });
    }

    private void finishOnBoarding(){
        prefsManager.setOnBoardingDone(true);
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        binding = null;
    }
}