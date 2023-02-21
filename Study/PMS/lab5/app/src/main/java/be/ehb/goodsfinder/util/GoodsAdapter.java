package be.ehb.goodsfinder.util;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

import be.ehb.goodsfinder.R;
import be.ehb.goodsfinder.model.Goods;
import be.ehb.goodsfinder.model.GoodsVm;


public class GoodsAdapter extends RecyclerView.Adapter<GoodsAdapter.GoodsViewHolder> implements Filterable {

    private final List<Goods> goodsList;
    private final List<Goods> selectedRecipes;
    private final FragmentActivity fragmentActivity;

    class GoodsViewHolder extends RecyclerView.ViewHolder{
        final TextView r_name;
        final ImageView imageView;
        final CardView card;
        final Button btnDetails;
        final ImageButton btnDelete;

            GoodsViewHolder(@NonNull View itemView) {
            super(itemView);
            r_name = itemView.findViewById(R.id.tv_recipe_name);
            card = itemView.findViewById(R.id.recipe_card);
            btnDetails = itemView.findViewById(R.id.btn_recipe_detail);
                View.OnClickListener getDetailListener = v -> {
                    int position = getAdapterPosition();
                    Goods toGet = selectedRecipes.get(position);
                    Bundle data = new Bundle();
                    data.putSerializable("InsertedGoods", toGet);
                    Navigation.findNavController(itemView).navigate(R.id.action_to_new_recipe_fragment, data);
                };
                btnDetails.setOnClickListener(getDetailListener);
            btnDelete = itemView.findViewById(R.id.btn_delete);
                View.OnClickListener deleteListener = new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        int position = getAdapterPosition();
                        Goods delete = selectedRecipes.get(position);
                        GoodsVm model = new ViewModelProvider(fragmentActivity).get(GoodsVm.class);
                        model.deleteGoods(delete);
                        notifyDataSetChanged();
                        Toast.makeText(fragmentActivity, "Goods deleted successfully !", Toast.LENGTH_SHORT).show();
                    }
                };
                btnDelete.setOnClickListener(deleteListener);
            imageView = itemView.findViewById(R.id.iv_card_recipe);
        }

    }

    public GoodsAdapter(FragmentActivity fragmentActivity){
        this.goodsList = new ArrayList<>();
        this.selectedRecipes = new ArrayList<>();
        this.fragmentActivity = fragmentActivity;
    }

    @NonNull
    @Override
    public GoodsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        View view = LayoutInflater.from(context).inflate(R.layout.goods_row, parent, false);
        return new GoodsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GoodsViewHolder holder, int position) {
        Goods recipe = selectedRecipes.get(position);
        holder.r_name.setText(recipe.getTitle());
        Picasso.get()
                .load(recipe.getImage())
                .resize(600, 500)
                .into(holder.imageView);
    }

    @Override
    public Filter getFilter() {
        return filter;
    }

    Filter filter = new Filter() {
        @Override
        protected FilterResults performFiltering(CharSequence charSequence) {
            ArrayList<Goods> searchList = new ArrayList<>();

            if(charSequence == null || charSequence.length() == 0){
                searchList.addAll(goodsList);
            }else{
                for(Goods item : goodsList){
                    if(item.getTitle().toLowerCase().contains(charSequence.toString().toLowerCase())){
                         searchList.add(item);
                    }
                }
            }

            FilterResults filterResults = new FilterResults();
            filterResults.values = searchList;
            return filterResults;
        }

        @Override
        protected void publishResults(CharSequence charSequence, FilterResults filterResults) {
           selectedRecipes.clear();
           selectedRecipes.addAll((ArrayList)filterResults.values);
           notifyDataSetChanged();

        }
    };

    @Override
    public int getItemCount() {
        return selectedRecipes.size();
    }

    public void addGoods(List<Goods> goods){
        selectedRecipes.clear();
        goodsList.clear();
        selectedRecipes.addAll(goods);
        goodsList.addAll(goods);

    }








}
