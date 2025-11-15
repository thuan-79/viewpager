package com.example.viewpager;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import java.util.ArrayList;
import java.util.List;

public class PageFragment extends Fragment {

    private static final String ARG_LAYOUT_TYPE = "layout_type";
    private int layoutType;

    public static PageFragment newInstance(int layoutType) {
        PageFragment fragment = new PageFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_LAYOUT_TYPE, layoutType);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if(getArguments() != null)
            layoutType = getArguments().getInt(ARG_LAYOUT_TYPE);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_page, container, false);

        TextView txtPage = view.findViewById(R.id.txtPage);
        TextView txtDescription = view.findViewById(R.id.txtDescription);
        ImageView imgPage = view.findViewById(R.id.imgPage);

        switch(layoutType){
            case 0: // Linear
                txtPage.setText("Linear Layout");
                txtDescription.setText("Danh sách dọc, scroll từng item một.");
                imgPage.setImageResource(R.drawable.image_linear);
                break;
            case 1: // Grid
                txtPage.setText("Grid Layout");
                txtDescription.setText("Các item được xếp thành cột, nhìn gọn gàng.");
                imgPage.setImageResource(R.drawable.image_grid);
                break;
            case 2: // Staggered
                txtPage.setText("Staggered Layout");
                txtDescription.setText("Item có chiều cao khác nhau, kiểu Pinterest.");
                imgPage.setImageResource(R.drawable.image_staggered);
                break;
        }

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        List<Item> items = getSampleItems();

        ItemAdapter adapter = new ItemAdapter(items, layoutType);
        recyclerView.setAdapter(adapter);
        recyclerView.setHasFixedSize(true);

        if(layoutType == 0){
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        } else if(layoutType == 1){
            recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        } else {
            StaggeredGridLayoutManager layoutManager =
                    new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
            layoutManager.setGapStrategy(StaggeredGridLayoutManager.GAP_HANDLING_MOVE_ITEMS_BETWEEN_SPANS);
            recyclerView.setLayoutManager(layoutManager);
        }

        int spacing = 16;
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect,
                                       @NonNull View view,
                                       @NonNull RecyclerView parent,
                                       @NonNull RecyclerView.State state) {
                outRect.set(spacing, spacing, spacing, spacing);
            }
        });

        return view;
    }

    private List<Item> getSampleItems() {
        int[] images = {
                R.drawable.image1, R.drawable.image2, R.drawable.image3, R.drawable.image4,
                R.drawable.image5, R.drawable.image6, R.drawable.image7, R.drawable.image8,
                R.drawable.image9, R.drawable.image10, R.drawable.image11, R.drawable.image12
        };

        int[] colors = {
                0xFFE57373, 0xFFBA68C8, 0xFF64B5F6, 0xFF81C784,
                0xFFFFB74D, 0xFFA1887F, 0xFF90A4AE, 0xFFFF8A65,
                0xFF4DB6AC, 0xFFDCE775, 0xFFF06292, 0xFF7986CB
        };

        List<Item> list = new ArrayList<>();
        for(int i=0; i<images.length; i++){
            int height = 200;
            if(layoutType == 2){ // Staggered
                height = 150 + (int)(Math.random()*200);
            }
            list.add(new Item("Item " + (i+1), images[i], colors[i], height));
        }
        return list;
    }
}
