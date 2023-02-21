package be.ehb.goodsfinder.fragments.goods;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import be.ehb.goodsfinder.model.GoodsVm;
import be.ehb.goodsfinder.util.GoodsAdapter;

import be.ehb.goodsfinder.R;

public class GoodsFragment extends Fragment {

    private GoodsAdapter goodsAdapter;
    private FragmentActivity fragmentActivity;

    @NonNull
    public static GoodsFragment newInstance() {
        return new GoodsFragment();
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        setHasOptionsMenu(true);
        super.onCreate(savedInstanceState);
    }

    @Override
    public void onCreateOptionsMenu(@NonNull Menu menu, @NonNull MenuInflater inflater) {
        inflater.inflate(R.menu.search_menu, menu);
        MenuItem menuItem = menu.findItem(R.id.search_recipe);
        SearchView searchView = (SearchView) menuItem.getActionView();
        searchView.setQueryHint("Type in the goods name...");
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                goodsAdapter.getFilter().filter(query);
                Log.i("WARNING", "This is the search result: " + query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                goodsAdapter.getFilter().filter(newText);
                Log.i("WARNING", "This is the search result: " + newText);
                return false;
            }
        });
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        fragmentActivity = (FragmentActivity) context;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View RecipeView =  inflater.inflate(R.layout.fragment_goods, container, false);
        FloatingActionButton addRecipe = RecipeView.findViewById(R.id.fab_add_recipe);
        addRecipe.setOnClickListener(v -> Navigation.findNavController(v).navigate(R.id.action_to_new_recipe_fragment));

        goodsAdapter = new GoodsAdapter(getActivity());
        RecyclerView recyclerView = RecipeView.findViewById(R.id.rv_recipes);
        recyclerView.setAdapter(goodsAdapter);

        LinearLayoutManager layoutManager = new LinearLayoutManager(getActivity());
        recyclerView.setLayoutManager(layoutManager);

        GoodsVm model = new ViewModelProvider(fragmentActivity).get(GoodsVm.class);
        model.getGoodsList().observe(getViewLifecycleOwner(), recipes -> {
            goodsAdapter.addGoods(recipes);
            goodsAdapter.notifyDataSetChanged();
        });
        return RecipeView;
    }

}